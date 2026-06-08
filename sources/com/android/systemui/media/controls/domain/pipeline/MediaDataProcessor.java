package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.media.session.MediaSession;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.data.repository.MediaDataRepository;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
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
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDataProcessor implements CoreStartable {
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
    public final Lazy mediaDataLoader;
    public final MediaDataRepository mediaDataRepository;
    public final MediaFlags mediaFlags;
    public final MediaLogger mediaLogger;
    public final SystemClock systemClock;
    public final int themeText;
    public final boolean useMediaResumption;
    public final boolean useQsMediaPlayer;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$dismissMediaData$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ MediaDataProcessor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaSession.Token token;
            MediaData mediaData = (MediaData) ((Map) this.this$0.mediaDataRepository.mediaEntries.$$delegate_0.getValue()).get(this.$key);
            if (mediaData != null) {
                MediaDataProcessor mediaDataProcessor = this.this$0;
                if (mediaData.playbackLocation != 0 || (token = mediaData.token) == null) {
                    return;
                }
                mediaDataProcessor.mediaControllerFactory.create(token).getTransportControls().stop();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$dismissMediaData$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ MediaDataProcessor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaDataProcessor.removeEntry$default(this.this$0, this.$key, this.$userInitiated, 2);
        }
    }

    public MediaDataProcessor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ThreadFactoryImpl threadFactoryImpl, DelayableExecutor delayableExecutor, CoroutineDispatcher coroutineDispatcher2, MediaControllerFactory mediaControllerFactory, DumpManager dumpManager, BroadcastDispatcher broadcastDispatcher, SystemClock systemClock, MediaFlags mediaFlags, MediaUiEventLogger mediaUiEventLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, MediaDataRepository mediaDataRepository, Lazy lazy, MediaLogger mediaLogger) {
        ExecutorImpl executorImplBuildExecutorOnNewThread = threadFactoryImpl.buildExecutorOnNewThread("MediaDataProcessor");
        boolean zUseMediaResumption = Utils.useMediaResumption(context);
        boolean zUseQsMediaPlayer = Utils.useQsMediaPlayer(context);
        this.context = context;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.backgroundExecutor = executorImplBuildExecutorOnNewThread;
        this.foregroundExecutor = delayableExecutor;
        this.mainDispatcher = coroutineDispatcher2;
        this.mediaControllerFactory = mediaControllerFactory;
        this.useMediaResumption = zUseMediaResumption;
        this.useQsMediaPlayer = zUseQsMediaPlayer;
        this.systemClock = systemClock;
        this.mediaFlags = mediaFlags;
        this.logger = mediaUiEventLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mediaDataRepository = mediaDataRepository;
        this.mediaDataLoader = lazy;
        this.mediaLogger = mediaLogger;
        this.themeText = com.android.settingslib.Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
        this.internalListeners = new LinkedHashSet();
        new BroadcastReceiver() { // from class: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$appChangeReceiver$1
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
                        MediaDataProcessor.access$removeAllForPackage(this.this$0, encodedSchemeSpecificPart);
                        return;
                    }
                    if (action.equals("android.intent.action.PACKAGES_SUSPENDED") && (stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_package_list")) != null) {
                        MediaDataProcessor mediaDataProcessor = this.this$0;
                        for (String str : stringArrayExtra) {
                            str.getClass();
                            MediaDataProcessor.access$removeAllForPackage(mediaDataProcessor, str);
                        }
                    }
                }
            }
        };
    }

    public static final void access$removeAllForPackage(MediaDataProcessor mediaDataProcessor, String str) {
        Assert.isMainThread();
        Map map = (Map) mediaDataProcessor.mediaDataRepository.mediaEntries.$$delegate_0.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(((MediaData) entry.getValue()).packageName, str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            removeEntry$default(mediaDataProcessor, (String) ((Map.Entry) it.next()).getKey(), false, 6);
        }
    }

    public static void notifyMediaDataRemoved$default(MediaDataProcessor mediaDataProcessor, String str) {
        Iterator it = mediaDataProcessor.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, false);
        }
    }

    public static void removeEntry$default(MediaDataProcessor mediaDataProcessor, String str, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        MediaData mediaDataRemoveMediaEntry = mediaDataProcessor.mediaDataRepository.removeMediaEntry(str);
        if (mediaDataRemoveMediaEntry != null) {
            mediaDataProcessor.logger.logMediaRemoved(mediaDataRemoveMediaEntry.appUid, mediaDataRemoveMediaEntry.packageName, mediaDataRemoveMediaEntry.instanceId);
        }
        Iterator it = mediaDataProcessor.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, z);
        }
    }

    public final boolean dismissMediaData(String str, long j, boolean z) {
        boolean z2 = ((Map) this.mediaDataRepository.mediaEntries.$$delegate_0.getValue()).get(str) != null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$key = str;
        VarHandle.storeStoreFence();
        this.backgroundExecutor.execute(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$key = str;
        anonymousClass2.$userInitiated = z;
        VarHandle.storeStoreFence();
        this.foregroundExecutor.executeDelayed(anonymousClass2, j);
        return z2;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("internalListeners: " + this.internalListeners);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "useMediaResumption: ", this.useMediaResumption);
    }

    public final void notifyMediaDataLoaded(String str, String str2, MediaData mediaData) {
        Iterator it = this.internalListeners.iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str, str2, mediaData);
        }
    }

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
        MediaDataRepository mediaDataRepository = this.mediaDataRepository;
        Map map = (Map) mediaDataRepository.mediaEntries.$$delegate_0.getValue();
        if (map.containsKey(str)) {
            str2 = str;
        } else {
            if (!map.containsKey(packageName)) {
                packageName = null;
            }
            str2 = packageName;
        }
        if (str2 == null) {
            InstanceId instanceIdNewInstanceId = this.logger.instanceIdSequence.newInstanceId();
            MediaData mediaData = new MediaData(0, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 0, null, false, null, false, 0L, 0L, null, 0, false, null, 536870911);
            String packageName2 = statusBarNotification.getPackageName();
            ((SystemClockImpl) this.systemClock).getClass();
            mediaDataRepository.addMediaEntry(MediaData.copy$default(mediaData, null, null, null, packageName2, null, null, null, null, null, 0L, System.currentTimeMillis(), instanceIdNewInstanceId, 0, 486538239), str);
            z2 = false;
            z = true;
        } else {
            if (str2.equals(str)) {
                z = false;
            } else {
                MediaData mediaDataRemoveMediaEntry = mediaDataRepository.removeMediaEntry(str2);
                mediaDataRemoveMediaEntry.getClass();
                mediaDataRepository.addMediaEntry(mediaDataRemoveMediaEntry, str);
                z = true;
            }
            z2 = z;
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new MediaDataProcessor$loadMediaData$1(statusBarNotification, this, str, str2, null, z, z2), 7);
    }

    public final void onNotificationRemoved(String str) {
        MediaDataProcessor mediaDataProcessor;
        Assert.isMainThread();
        MediaDataRepository mediaDataRepository = this.mediaDataRepository;
        MediaData mediaDataRemoveMediaEntry = mediaDataRepository.removeMediaEntry(str);
        if (mediaDataRemoveMediaEntry == null) {
            return;
        }
        int i = mediaDataRemoveMediaEntry.appUid;
        String str2 = mediaDataRemoveMediaEntry.packageName;
        boolean zIsUserInLockdown = this.keyguardUpdateMonitor.isUserInLockdown(mediaDataRemoveMediaEntry.userId);
        MediaUiEventLogger mediaUiEventLogger = this.logger;
        if (zIsUserInLockdown) {
            mediaUiEventLogger.logMediaRemoved(i, str2, mediaDataRemoveMediaEntry.instanceId);
            return;
        }
        boolean z = mediaDataRemoveMediaEntry.playbackLocation == 0;
        if (!this.useMediaResumption || mediaDataRemoveMediaEntry.resumeAction == null || !z) {
            notifyMediaDataRemoved$default(this, str);
            mediaUiEventLogger.logMediaRemoved(i, str2, mediaDataRemoveMediaEntry.instanceId);
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("Converting ", str, " to resume", "MediaDataProcessor");
        CharSequence charSequence = mediaDataRemoveMediaEntry.song;
        if (charSequence == null || StringsKt.isBlank(charSequence)) {
            Log.e("MediaDataProcessor", "Description incomplete");
            notifyMediaDataRemoved$default(this, str);
            mediaUiEventLogger.logMediaRemoved(i, str2, mediaDataRemoveMediaEntry.instanceId);
            return;
        }
        Runnable runnable = mediaDataRemoveMediaEntry.resumeAction;
        MediaAction mediaAction = runnable != null ? new MediaAction(Icon.createWithResource(this.context, com.android.wm.shell.R.drawable.ic_media_play_button).setTint(this.themeText).loadDrawable(this.context), runnable, this.context.getString(com.android.wm.shell.R.string.controls_media_button_play), this.context.getDrawable(com.android.wm.shell.R.drawable.ic_media_play_button_container), null) : null;
        if (mediaAction == null || Collections.singletonList(mediaAction) == null) {
            EmptyList emptyList = EmptyList.INSTANCE;
        }
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(str2);
        MediaData mediaDataCopy$default = MediaData.copy$default(mediaDataRemoveMediaEntry, EmptyList.INSTANCE, Collections.singletonList(0), new MediaButton(mediaAction), null, launchIntentForPackage != null ? PendingIntent.getActivity(this.context, 0, launchIntentForPackage, 67108864) : null, null, null, null, Boolean.FALSE, mediaDataRemoveMediaEntry.active ? MediaProcessingHelperKt.getActiveTimestamp(this.systemClock) : mediaDataRemoveMediaEntry.lastActive, 0L, null, 0, 521888895);
        boolean z2 = mediaDataRepository.addMediaEntry(mediaDataCopy$default, str2) == null;
        Log.d("MediaDataProcessor", "migrating? " + z2 + " from " + str + " -> " + str2);
        if (z2) {
            mediaDataProcessor = this;
            mediaDataProcessor.notifyMediaDataLoaded(str2, str, mediaDataCopy$default);
        } else {
            mediaDataProcessor = this;
            notifyMediaDataRemoved$default(this, str);
            mediaDataProcessor.notifyMediaDataLoaded(str2, str2, mediaDataCopy$default);
        }
        mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.ACTIVE_TO_RESUME, mediaDataCopy$default.appUid, str2, mediaDataCopy$default.instanceId);
        Map map = (Map) mediaDataRepository.mediaEntries.$$delegate_0.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((MediaData) entry.getValue()).resumption) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        int size = linkedHashMap.size();
        if (size > 5) {
            for (Pair pair : CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap), new MediaDataProcessor$convertToResumePlayer$$inlined$sortedBy$1()).subList(0, size - 5)) {
                String str3 = (String) pair.component1();
                MediaData mediaData = (MediaData) pair.component2();
                Log.d("MediaDataProcessor", "Removing excess control " + str3);
                mediaDataRepository.removeMediaEntry(str3);
                notifyMediaDataRemoved$default(mediaDataProcessor, str3);
                mediaUiEventLogger.logMediaRemoved(mediaData.appUid, mediaData.packageName, mediaData.instanceId);
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
