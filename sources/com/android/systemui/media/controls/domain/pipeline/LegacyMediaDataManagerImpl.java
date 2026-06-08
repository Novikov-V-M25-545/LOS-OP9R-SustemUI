package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Icon;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$setManager$1;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.Assert;
import com.android.systemui.util.Utils;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyMediaDataManagerImpl implements Dumpable, MediaDataManager {
    public static final int MAX_NOTIFICATION_ACTIONS;
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ExecutorImpl backgroundExecutor;
    public final Context context;
    public final DelayableExecutor foregroundExecutor;
    public final Set internalListeners;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final MediaUiEventLogger logger;
    public final CoroutineDispatcher mainDispatcher;
    public final MediaControllerFactory mediaControllerFactory;
    public final LegacyMediaDataFilterImpl mediaDataFilter;
    public final Lazy mediaDataLoader;
    public final MediaDeviceManager mediaDeviceManager;
    public final Map mediaEntries;
    public final MediaFlags mediaFlags;
    public final MediaLogger mediaLogger;
    public final SystemClock systemClock;
    public final int themeText;
    public boolean useMediaResumption;
    public final boolean useQsMediaPlayer;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$addResumptionControls$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $action;
        final /* synthetic */ PendingIntent $appIntent;
        final /* synthetic */ String $appName;
        final /* synthetic */ MediaDescription $desc;
        final /* synthetic */ String $packageName;
        final /* synthetic */ MediaSession.Token $token;
        final /* synthetic */ int $userId;
        int label;
        final /* synthetic */ LegacyMediaDataManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, PendingIntent pendingIntent, MediaDescription mediaDescription, MediaSession.Token token, LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, Runnable runnable, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.this$0 = legacyMediaDataManagerImpl;
            this.$userId = i;
            this.$desc = mediaDescription;
            this.$action = runnable;
            this.$token = token;
            this.$appName = str;
            this.$appIntent = pendingIntent;
            this.$packageName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
            int i = this.$userId;
            MediaDescription mediaDescription = this.$desc;
            Runnable runnable = this.$action;
            return new AnonymousClass1(i, this.$appIntent, mediaDescription, this.$token, legacyMediaDataManagerImpl, runnable, this.$appName, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
                int i2 = this.$userId;
                MediaDescription mediaDescription = this.$desc;
                Runnable runnable = this.$action;
                MediaSession.Token token = this.$token;
                String str = this.$appName;
                PendingIntent pendingIntent = this.$appIntent;
                String str2 = this.$packageName;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(legacyMediaDataManagerImpl.backgroundDispatcher, new LegacyMediaDataManagerImpl$loadMediaDataForResumption$2(i2, pendingIntent, mediaDescription, token, legacyMediaDataManagerImpl, runnable, str2, str, null), this);
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                if (objWithContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$dismissMediaData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07061 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ LegacyMediaDataManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaSession.Token token;
            MediaData mediaData = (MediaData) this.this$0.mediaEntries.get(this.$key);
            if (mediaData != null) {
                LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
                if (mediaData.playbackLocation != 0 || (token = mediaData.token) == null) {
                    return;
                }
                legacyMediaDataManagerImpl.mediaControllerFactory.create(token).getTransportControls().stop();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$dismissMediaData$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ LegacyMediaDataManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            LegacyMediaDataManagerImpl.removeEntry$default(this.this$0, this.$key, this.$userInitiated, 2);
        }
    }

    static {
        Set set = MediaViewHolder.controlsIds;
        MAX_NOTIFICATION_ACTIONS = MediaViewHolder.genericButtonIds.size();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public LegacyMediaDataManagerImpl(Context context, ThreadFactoryImpl threadFactoryImpl, CoroutineDispatcher coroutineDispatcher, DelayableExecutor delayableExecutor, CoroutineDispatcher coroutineDispatcher2, CoroutineScope coroutineScope, MediaControllerFactory mediaControllerFactory, DumpManager dumpManager, BroadcastDispatcher broadcastDispatcher, MediaTimeoutListener mediaTimeoutListener, MediaResumeListener mediaResumeListener, MediaSessionBasedFilter mediaSessionBasedFilter, MediaDeviceManager mediaDeviceManager, MediaDataCombineLatest mediaDataCombineLatest, LegacyMediaDataFilterImpl legacyMediaDataFilterImpl, SystemClock systemClock, MediaFlags mediaFlags, MediaUiEventLogger mediaUiEventLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy, MediaLogger mediaLogger) {
        ExecutorImpl executorImplBuildExecutorOnNewThread = threadFactoryImpl.buildExecutorOnNewThread("MediaDataManager");
        boolean zUseMediaResumption = Utils.useMediaResumption(context);
        boolean zUseQsMediaPlayer = Utils.useQsMediaPlayer(context);
        this.context = context;
        this.backgroundExecutor = executorImplBuildExecutorOnNewThread;
        this.backgroundDispatcher = coroutineDispatcher;
        this.foregroundExecutor = delayableExecutor;
        this.mainDispatcher = coroutineDispatcher2;
        this.applicationScope = coroutineScope;
        this.mediaControllerFactory = mediaControllerFactory;
        this.mediaDeviceManager = mediaDeviceManager;
        this.mediaDataFilter = legacyMediaDataFilterImpl;
        this.useMediaResumption = zUseMediaResumption;
        this.useQsMediaPlayer = zUseQsMediaPlayer;
        this.systemClock = systemClock;
        this.mediaFlags = mediaFlags;
        this.logger = mediaUiEventLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mediaDataLoader = lazy;
        this.mediaLogger = mediaLogger;
        this.themeText = com.android.settingslib.Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.internalListeners = linkedHashSet;
        this.mediaEntries = Collections.synchronizedMap(new LinkedHashMap());
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl$appChangeReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String[] stringArrayExtra;
                String encodedSchemeSpecificPart;
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1001645458) {
                        if (iHashCode != -757780528) {
                            if (iHashCode != 525384130 || !action.equals("android.intent.action.PACKAGE_REMOVED")) {
                                return;
                            }
                        } else if (!action.equals("android.intent.action.PACKAGE_RESTARTED")) {
                            return;
                        }
                        Uri data = intent.getData();
                        if (data == null || (encodedSchemeSpecificPart = data.getEncodedSchemeSpecificPart()) == null) {
                            return;
                        }
                        LegacyMediaDataManagerImpl.access$removeAllForPackage(this.this$0, encodedSchemeSpecificPart);
                        return;
                    }
                    if (action.equals("android.intent.action.PACKAGES_SUSPENDED") && (stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_package_list")) != null) {
                        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
                        for (String str : stringArrayExtra) {
                            str.getClass();
                            LegacyMediaDataManagerImpl.access$removeAllForPackage(legacyMediaDataManagerImpl, str);
                        }
                    }
                }
            }
        };
        dumpManager.registerNormalDumpable("MediaDataManager", this);
        linkedHashSet.add(mediaTimeoutListener);
        linkedHashSet.add(mediaResumeListener);
        linkedHashSet.add(mediaSessionBasedFilter);
        mediaSessionBasedFilter.listeners.add(mediaDeviceManager);
        mediaSessionBasedFilter.listeners.add(mediaDataCombineLatest);
        mediaDeviceManager.listeners.add(mediaDataCombineLatest);
        mediaDataCombineLatest.listeners.add(legacyMediaDataFilterImpl);
        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 = new LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0(0);
        legacyMediaDataManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        mediaTimeoutListener.timeoutCallback = legacyMediaDataManagerImpl$$ExternalSyntheticLambda0;
        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda02 = new LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0(1);
        legacyMediaDataManagerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        mediaTimeoutListener.stateCallback = legacyMediaDataManagerImpl$$ExternalSyntheticLambda02;
        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda2 legacyMediaDataManagerImpl$$ExternalSyntheticLambda2 = new LegacyMediaDataManagerImpl$$ExternalSyntheticLambda2();
        legacyMediaDataManagerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        mediaTimeoutListener.sessionCallback = legacyMediaDataManagerImpl$$ExternalSyntheticLambda2;
        mediaResumeListener.mediaDataManager = this;
        TunerService tunerService = mediaResumeListener.tunerService;
        MediaResumeListener$setManager$1 mediaResumeListener$setManager$1 = new MediaResumeListener$setManager$1();
        mediaResumeListener$setManager$1.this$0 = mediaResumeListener;
        VarHandle.storeStoreFence();
        tunerService.addTunable(mediaResumeListener$setManager$1, "qs_media_resumption");
        legacyMediaDataFilterImpl.mediaDataManager = this;
        BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, broadcastReceiver, new IntentFilter("android.intent.action.PACKAGES_SUSPENDED"), null, UserHandle.ALL, 0, 48);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
        intentFilter.addDataScheme("package");
        context.registerReceiver(broadcastReceiver, intentFilter);
    }

    public static final void access$removeAllForPackage(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str) {
        Assert.isMainThread();
        Map map = legacyMediaDataManagerImpl.mediaEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(((MediaData) entry.getValue()).packageName, str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            removeEntry$default(legacyMediaDataManagerImpl, (String) ((Map.Entry) it.next()).getKey(), false, 6);
        }
    }

    public static void notifyMediaDataRemoved$default(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str) {
        Iterator it = legacyMediaDataManagerImpl.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, false);
        }
    }

    public static void removeEntry$default(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        MediaData mediaData = (MediaData) legacyMediaDataManagerImpl.mediaEntries.remove(str);
        if (mediaData != null) {
            legacyMediaDataManagerImpl.logger.logMediaRemoved(mediaData.appUid, mediaData.packageName, mediaData.instanceId);
        }
        Iterator it = legacyMediaDataManagerImpl.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, z);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void addListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter._listeners.add(listener);
    }

    public final void addResumptionControls(int i, MediaDescription mediaDescription, MediaResumeListener$getResumeAction$1 mediaResumeListener$getResumeAction$1, MediaSession.Token token, String str, PendingIntent pendingIntent, String str2) {
        int iIntValue;
        String str3 = str2;
        if (!this.mediaEntries.containsKey(str3)) {
            MediaUiEventLogger mediaUiEventLogger = this.logger;
            InstanceId instanceIdNewInstanceId = mediaUiEventLogger.instanceIdSequence.newInstanceId();
            try {
                ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(str3, 0);
                Integer numValueOf = applicationInfo != null ? Integer.valueOf(applicationInfo.uid) : null;
                numValueOf.getClass();
                iIntValue = numValueOf.intValue();
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("MediaDataManager", "Could not get app UID for " + str3, e);
                iIntValue = -1;
            }
            int i2 = iIntValue;
            MediaData mediaData = LegacyMediaDataManagerImplKt.LOADING;
            ((SystemClockImpl) this.systemClock).getClass();
            str3 = str2;
            this.mediaEntries.put(str3, MediaData.copy$default(mediaData, null, null, null, str2, null, null, null, mediaResumeListener$getResumeAction$1, null, 0L, System.currentTimeMillis(), instanceIdNewInstanceId, i2, 418315263));
            if (this.mediaEntries.size() == 1) {
                mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.MEDIA_CAROUSEL_SINGLE_PLAYER, i2, str3, instanceIdNewInstanceId);
            } else if (this.mediaEntries.size() == 2) {
                mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.MEDIA_CAROUSEL_MULTIPLE_PLAYERS, i2, str3, instanceIdNewInstanceId);
            }
            mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.RESUME_MEDIA_ADDED, i2, str3, instanceIdNewInstanceId);
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(i, pendingIntent, mediaDescription, token, this, mediaResumeListener$getResumeAction$1, str, str3, null), 7);
    }

    public final void convertToResumePlayer$1(MediaData mediaData, String str) {
        BluetoothUtils$$ExternalSyntheticOutline0.m("Converting ", str, " to resume", "MediaDataManager");
        CharSequence charSequence = mediaData.song;
        String str2 = mediaData.packageName;
        MediaUiEventLogger mediaUiEventLogger = this.logger;
        if (charSequence == null || StringsKt.isBlank(charSequence)) {
            Log.e("MediaDataManager", "Description incomplete");
            notifyMediaDataRemoved$default(this, str);
            mediaUiEventLogger.logMediaRemoved(mediaData.appUid, str2, mediaData.instanceId);
            return;
        }
        Runnable runnable = mediaData.resumeAction;
        MediaAction mediaAction = runnable != null ? new MediaAction(Icon.createWithResource(this.context, com.android.wm.shell.R.drawable.ic_media_play_button).setTint(this.themeText).loadDrawable(this.context), runnable, this.context.getString(com.android.wm.shell.R.string.controls_media_button_play), this.context.getDrawable(com.android.wm.shell.R.drawable.ic_media_play_button_container), null) : null;
        if (mediaAction == null || Collections.singletonList(mediaAction) == null) {
            EmptyList emptyList = EmptyList.INSTANCE;
        }
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(str2);
        MediaData mediaDataCopy$default = MediaData.copy$default(mediaData, EmptyList.INSTANCE, Collections.singletonList(0), new MediaButton(mediaAction), null, launchIntentForPackage != null ? PendingIntent.getActivity(this.context, 0, launchIntentForPackage, 67108864) : null, null, null, null, Boolean.FALSE, mediaData.active ? MediaProcessingHelperKt.getActiveTimestamp(this.systemClock) : mediaData.lastActive, 0L, null, 0, 521888895);
        boolean z = this.mediaEntries.put(str2, mediaDataCopy$default) == null;
        Log.d("MediaDataManager", "migrating? " + z + " from " + str + " -> " + str2);
        if (z) {
            notifyMediaDataLoaded$1(str2, str, mediaDataCopy$default);
        } else {
            notifyMediaDataRemoved$default(this, str);
            notifyMediaDataLoaded$1(str2, str2, mediaDataCopy$default);
        }
        mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.ACTIVE_TO_RESUME, mediaDataCopy$default.appUid, str2, mediaDataCopy$default.instanceId);
        Map map = this.mediaEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((MediaData) entry.getValue()).resumption) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        int size = linkedHashMap.size();
        if (size > 5) {
            for (Pair pair : CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap), new LegacyMediaDataManagerImpl$convertToResumePlayer$$inlined$sortedBy$1()).subList(0, size - 5)) {
                String str3 = (String) pair.component1();
                MediaData mediaData2 = (MediaData) pair.component2();
                FragmentManagerViewModel$$ExternalSyntheticOutline0.m("Removing excess control ", str3, "MediaDataManager");
                this.mediaEntries.remove(str3);
                notifyMediaDataRemoved$default(this, str3);
                mediaUiEventLogger.logMediaRemoved(mediaData2.appUid, mediaData2.packageName, mediaData2.instanceId);
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean dismissMediaData(String str, long j, boolean z) {
        boolean z2 = this.mediaEntries.get(str) != null;
        RunnableC07061 runnableC07061 = new RunnableC07061();
        runnableC07061.this$0 = this;
        runnableC07061.$key = str;
        VarHandle.storeStoreFence();
        this.backgroundExecutor.execute(runnableC07061);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$key = str;
        anonymousClass2.$userInitiated = z;
        VarHandle.storeStoreFence();
        this.foregroundExecutor.executeDelayed(anonymousClass2, j);
        return z2;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("internalListeners: " + this.internalListeners);
        printWriter.println("externalListeners: " + CollectionsKt.toSet(this.mediaDataFilter._listeners));
        printWriter.println("mediaEntries: " + this.mediaEntries);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "useMediaResumption: ", this.useMediaResumption);
        this.mediaDeviceManager.dump(printWriter);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasActiveMedia() {
        LinkedHashMap linkedHashMap = this.mediaDataFilter.userEntries;
        if (linkedHashMap.isEmpty()) {
            return false;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((MediaData) ((Map.Entry) it.next()).getValue()).active) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasAnyMedia() {
        return !this.mediaDataFilter.userEntries.isEmpty();
    }

    public final boolean isAbleToResume$1(MediaData mediaData) {
        return this.useMediaResumption && mediaData.resumeAction != null && (mediaData.playbackLocation == 0);
    }

    public final void notifyMediaDataLoaded$1(String str, String str2, MediaData mediaData) {
        Iterator it = this.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str, str2, mediaData);
        }
    }

    public final void onMediaDataLoaded$1(String str, String str2, MediaData mediaData) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaDataManager#onMediaDataLoaded");
        }
        try {
            Assert.isMainThread();
            if (this.mediaEntries.containsKey(str)) {
                this.mediaEntries.put(str, mediaData);
                notifyMediaDataLoaded$1(str, str2, mediaData);
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onNotificationAdded(StatusBarNotification statusBarNotification, String str) {
        String str2;
        boolean z;
        boolean z2;
        if (!this.useQsMediaPlayer || !statusBarNotification.getNotification().isMediaNotification()) {
            onNotificationRemoved(str);
            return;
        }
        Assert.isMainThread();
        String packageName = statusBarNotification.getPackageName();
        if (this.mediaEntries.containsKey(str)) {
            str2 = str;
        } else {
            if (!this.mediaEntries.containsKey(packageName)) {
                packageName = null;
            }
            str2 = packageName;
        }
        if (str2 == null) {
            InstanceId instanceIdNewInstanceId = this.logger.instanceIdSequence.newInstanceId();
            MediaData mediaData = LegacyMediaDataManagerImplKt.LOADING;
            String packageName2 = statusBarNotification.getPackageName();
            ((SystemClockImpl) this.systemClock).getClass();
            this.mediaEntries.put(str, MediaData.copy$default(mediaData, null, null, null, packageName2, null, null, null, null, null, 0L, System.currentTimeMillis(), instanceIdNewInstanceId, 0, 486538239));
            z2 = false;
            z = true;
        } else {
            if (str2.equals(str)) {
                z = false;
            } else {
                Object objRemove = this.mediaEntries.remove(str2);
                objRemove.getClass();
                this.mediaEntries.put(str, (MediaData) objRemove);
                z = true;
            }
            z2 = z;
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new LegacyMediaDataManagerImpl$loadMediaData$1(statusBarNotification, this, str, str2, null, z, z2), 7);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onNotificationRemoved(String str) {
        Assert.isMainThread();
        MediaData mediaData = (MediaData) this.mediaEntries.remove(str);
        if (mediaData == null) {
            return;
        }
        String str2 = mediaData.packageName;
        int i = mediaData.appUid;
        boolean zIsUserInLockdown = this.keyguardUpdateMonitor.isUserInLockdown(mediaData.userId);
        MediaUiEventLogger mediaUiEventLogger = this.logger;
        if (zIsUserInLockdown) {
            mediaUiEventLogger.logMediaRemoved(i, str2, mediaData.instanceId);
        } else if (isAbleToResume$1(mediaData)) {
            convertToResumePlayer$1(mediaData, str);
        } else {
            notifyMediaDataRemoved$default(this, str);
            mediaUiEventLogger.logMediaRemoved(i, str2, mediaData.instanceId);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onSwipeToDismiss() {
        LegacyMediaDataFilterImpl legacyMediaDataFilterImpl = this.mediaDataFilter;
        legacyMediaDataFilterImpl.getClass();
        Log.d("MediaDataFilter", "Media carousel swiped away");
        for (String str : CollectionsKt.toSet(legacyMediaDataFilterImpl.userEntries.keySet())) {
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = legacyMediaDataFilterImpl.mediaDataManager;
            if (legacyMediaDataManagerImpl == null) {
                legacyMediaDataManagerImpl = null;
            }
            str.getClass();
            legacyMediaDataManagerImpl.setInactive(true, str, true);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void removeListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter._listeners.remove(listener);
    }

    public final void setInactive(boolean z, String str, boolean z2) {
        MediaData mediaData = (MediaData) this.mediaEntries.get(str);
        if (mediaData != null) {
            if (z && !z2) {
                this.logger.logger.logWithInstanceId(MediaUiEvent.MEDIA_TIMEOUT, mediaData.appUid, mediaData.packageName, mediaData.instanceId);
            }
            boolean z3 = mediaData.active;
            boolean z4 = !z;
            if (z3 == z4 && !z2) {
                if (mediaData.resumption) {
                    FragmentManagerViewModel$$ExternalSyntheticOutline0.m("timing out resume player ", str, "MediaDataManager");
                    dismissMediaData(str, 0L, false);
                    return;
                }
                return;
            }
            if (z3) {
                mediaData.lastActive = MediaProcessingHelperKt.getActiveTimestamp(this.systemClock);
            }
            mediaData.active = z4;
            Log.d("MediaDataManager", "Updating " + str + " timedOut: " + z);
            onMediaDataLoaded$1(str, str, mediaData);
        }
    }

    public final void setResumeAction(Runnable runnable, String str) {
        MediaData mediaData = (MediaData) this.mediaEntries.get(str);
        if (mediaData != null) {
            mediaData.resumeAction = runnable;
            mediaData.hasCheckedForResume = true;
        }
    }
}
