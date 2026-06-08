package com.android.systemui.media.controls.domain.resume;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListenerKt;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.Utils;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaResumeListener implements MediaDataManager.Listener, Dumpable {
    public final Executor backgroundExecutor;
    public final Context context;
    public int currentUserId;
    public ResumeMediaBrowser mediaBrowser;
    public final MediaResumeListener$mediaBrowserCallback$1 mediaBrowserCallback;
    public final ResumeMediaBrowserFactory mediaBrowserFactory;
    public LegacyMediaDataManagerImpl mediaDataManager;
    public final ConcurrentLinkedQueue resumeComponents = new ConcurrentLinkedQueue();
    public final SystemClock systemClock;
    public final TunerService tunerService;
    public boolean useMediaResumption;
    public final MediaResumeListener$userTrackerCallback$1 userTrackerCallback;
    public final MediaResumeListener$userUnlockReceiver$1 userUnlockReceiver;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.resume.MediaResumeListener$onMediaDataLoaded$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ String $key;
        public /* synthetic */ MediaResumeListener this$0;

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public final void run() {
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0.mediaDataManager;
            if (legacyMediaDataManagerImpl == null) {
                legacyMediaDataManagerImpl = null;
            }
            legacyMediaDataManagerImpl.setResumeAction(null, this.$key);
            FragmentManagerViewModel$$ExternalSyntheticOutline0.m("Checking for service component for ", this.$data.packageName, "MediaResumeListener");
            List listQueryIntentServicesAsUser = this.this$0.context.getPackageManager().queryIntentServicesAsUser(new Intent("android.media.browse.MediaBrowserService"), 0, this.this$0.currentUserId);
            MediaData mediaData = this.$data;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listQueryIntentServicesAsUser) {
                if (Intrinsics.areEqual(((ResolveInfo) obj).serviceInfo.packageName, mediaData.packageName)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 0) {
                MediaResumeListener mediaResumeListener = this.this$0;
                String str = this.$key;
                ComponentName componentName = ((ResolveInfo) arrayList.get(0)).getComponentInfo().getComponentName();
                Log.d("MediaResumeListener", "Testing if we can connect to " + componentName);
                ResumeMediaBrowserFactory resumeMediaBrowserFactory = mediaResumeListener.mediaBrowserFactory;
                MediaResumeListener$tryUpdateResumptionList$1 mediaResumeListener$tryUpdateResumptionList$1 = new MediaResumeListener$tryUpdateResumptionList$1();
                mediaResumeListener$tryUpdateResumptionList$1.$componentName = componentName;
                mediaResumeListener$tryUpdateResumptionList$1.this$0 = mediaResumeListener;
                mediaResumeListener$tryUpdateResumptionList$1.$key = str;
                VarHandle.storeStoreFence();
                mediaResumeListener.setMediaBrowser(resumeMediaBrowserFactory.create(mediaResumeListener$tryUpdateResumptionList$1, componentName, mediaResumeListener.currentUserId));
                ResumeMediaBrowser resumeMediaBrowser = mediaResumeListener.mediaBrowser;
                if (resumeMediaBrowser != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.service.media.extra.RECENT", true);
                    MediaBrowserFactory mediaBrowserFactory = resumeMediaBrowser.mBrowserFactory;
                    ComponentName componentName2 = resumeMediaBrowser.mComponentName;
                    ResumeMediaBrowser.AnonymousClass2 anonymousClass2 = resumeMediaBrowser.mConnectionCallback;
                    mediaBrowserFactory.getClass();
                    resumeMediaBrowser.connectBrowser(new MediaBrowser(mediaBrowserFactory.mContext, componentName2, anonymousClass2, bundle), "testConnection");
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.BroadcastReceiver, com.android.systemui.media.controls.domain.resume.MediaResumeListener$userUnlockReceiver$1] */
    public MediaResumeListener(Context context, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, Executor executor, Executor executor2, TunerService tunerService, ResumeMediaBrowserFactory resumeMediaBrowserFactory, DumpManager dumpManager, SystemClock systemClock) {
        this.context = context;
        this.backgroundExecutor = executor2;
        this.tunerService = tunerService;
        this.mediaBrowserFactory = resumeMediaBrowserFactory;
        this.systemClock = systemClock;
        this.useMediaResumption = Utils.useMediaResumption(context);
        this.currentUserId = context.getUserId();
        ?? r1 = new BroadcastReceiver() { // from class: com.android.systemui.media.controls.domain.resume.MediaResumeListener$userUnlockReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.USER_UNLOCKED".equals(intent.getAction())) {
                    int intExtra = intent.getIntExtra("android.intent.extra.user_handle", -1);
                    MediaResumeListener mediaResumeListener = this.this$0;
                    if (intExtra == mediaResumeListener.currentUserId && mediaResumeListener.useMediaResumption) {
                        PackageManager packageManager = mediaResumeListener.context.getPackageManager();
                        ((SystemClockImpl) mediaResumeListener.systemClock).getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        for (Pair pair : mediaResumeListener.resumeComponents) {
                            if (jCurrentTimeMillis - ((Number) pair.getSecond()).longValue() <= MediaTimeoutListenerKt.RESUME_MEDIA_TIMEOUT) {
                                Intent intent2 = new Intent("android.media.browse.MediaBrowserService");
                                intent2.setComponent((ComponentName) pair.getFirst());
                                if (packageManager.resolveServiceAsUser(intent2, 0, mediaResumeListener.currentUserId) != null) {
                                    ResumeMediaBrowser resumeMediaBrowserCreate = mediaResumeListener.mediaBrowserFactory.create(mediaResumeListener.mediaBrowserCallback, (ComponentName) pair.getFirst(), mediaResumeListener.currentUserId);
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("android.service.media.extra.RECENT", true);
                                    MediaBrowserFactory mediaBrowserFactory = resumeMediaBrowserCreate.mBrowserFactory;
                                    ComponentName componentName = resumeMediaBrowserCreate.mComponentName;
                                    ResumeMediaBrowser.AnonymousClass2 anonymousClass2 = resumeMediaBrowserCreate.mConnectionCallback;
                                    mediaBrowserFactory.getClass();
                                    resumeMediaBrowserCreate.connectBrowser(new MediaBrowser(mediaBrowserFactory.mContext, componentName, anonymousClass2, bundle), "findRecentMedia");
                                } else if (Log.isLoggable("MediaResumeListener", 3)) {
                                    Log.d("MediaResumeListener", "User " + mediaResumeListener.currentUserId + " does not have component " + pair.getFirst());
                                }
                            }
                        }
                    }
                }
            }
        };
        this.userUnlockReceiver = r1;
        MediaResumeListener$userTrackerCallback$1 mediaResumeListener$userTrackerCallback$1 = new MediaResumeListener$userTrackerCallback$1();
        mediaResumeListener$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = mediaResumeListener$userTrackerCallback$1;
        MediaResumeListener$mediaBrowserCallback$1 mediaResumeListener$mediaBrowserCallback$1 = new MediaResumeListener$mediaBrowserCallback$1();
        mediaResumeListener$mediaBrowserCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mediaBrowserCallback = mediaResumeListener$mediaBrowserCallback$1;
        if (this.useMediaResumption) {
            dumpManager.registerNormalDumpable("MediaResumeListener", this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, r1, intentFilter, executor2, UserHandle.ALL, 0, 48);
            ((UserTrackerImpl) userTracker).addCallback(mediaResumeListener$userTrackerCallback$1, executor);
            loadSavedComponents();
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("resumeComponents: " + this.resumeComponents);
    }

    public final void loadSavedComponents() {
        long jCurrentTimeMillis;
        List listSplit;
        this.resumeComponents.clear();
        boolean z = false;
        Iterable iterableTake = null;
        String string = this.context.getSharedPreferences("media_control_prefs", 0).getString("browser_components_" + this.currentUserId, null);
        if (string != null && (listSplit = new Regex(":").split(string)) != null) {
            if (listSplit.isEmpty()) {
                iterableTake = EmptyList.INSTANCE;
            } else {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        iterableTake = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                iterableTake = EmptyList.INSTANCE;
            }
        }
        if (iterableTake != null) {
            Iterator it = iterableTake.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"/"}, 6);
                ComponentName componentName = new ComponentName((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                int size = listSplit$default.size();
                SystemClock systemClock = this.systemClock;
                if (size == 3) {
                    try {
                        jCurrentTimeMillis = Long.parseLong((String) listSplit$default.get(2));
                    } catch (NumberFormatException unused) {
                        ((SystemClockImpl) systemClock).getClass();
                        jCurrentTimeMillis = System.currentTimeMillis();
                        z2 = true;
                    }
                    this.resumeComponents.add(new Pair(componentName, Long.valueOf(jCurrentTimeMillis)));
                } else {
                    ((SystemClockImpl) systemClock).getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                z2 = true;
                this.resumeComponents.add(new Pair(componentName, Long.valueOf(jCurrentTimeMillis)));
            }
            z = z2;
        }
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "loaded resume components for " + this.currentUserId + ": " + Arrays.toString(this.resumeComponents.toArray()));
        }
        if (z) {
            writeSharedPrefs();
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        if (this.useMediaResumption) {
            if (!str.equals(str2)) {
                setMediaBrowser(null);
            }
            boolean z = mediaData.playbackLocation == 0;
            if (mediaData.resumeAction == null && !mediaData.hasCheckedForResume && z) {
                Executor executor = this.backgroundExecutor;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                anonymousClass1.$key = str;
                anonymousClass1.$data = mediaData;
                VarHandle.storeStoreFence();
                executor.execute(anonymousClass1);
            }
        }
    }

    public final void setMediaBrowser(ResumeMediaBrowser resumeMediaBrowser) {
        ResumeMediaBrowser resumeMediaBrowser2 = this.mediaBrowser;
        if (resumeMediaBrowser2 != null) {
            resumeMediaBrowser2.disconnect();
        }
        this.mediaBrowser = resumeMediaBrowser;
    }

    public final void writeSharedPrefs() {
        StringBuilder sb = new StringBuilder();
        for (Pair pair : this.resumeComponents) {
            sb.append(((ComponentName) pair.getFirst()).flattenToString());
            sb.append("/");
            sb.append(((Number) pair.getSecond()).longValue());
            sb.append(":");
        }
        this.context.getSharedPreferences("media_control_prefs", 0).edit().putString(SubMenuBuilder$$ExternalSyntheticOutline0.m(this.currentUserId, "browser_components_"), sb.toString()).apply();
    }

    public static /* synthetic */ void getUserUnlockReceiver$annotations() {
    }
}
