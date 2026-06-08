package com.android.systemui.application.impl;

import android.animation.Animator;
import android.app.ActivityThread;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.tracing.perfetto.InitArguments;
import android.tracing.perfetto.Producer;
import android.util.Log;
import android.util.TimingsTraceLog;
import android.view.SurfaceControl;
import android.view.ThreadedRenderer;
import android.view.View;
import com.airbnb.lottie.L;
import com.android.app.viewcapture.ViewCapture$$ExternalSyntheticLambda5;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.BootCompleteCacheImpl;
import com.android.systemui.CoreStartable;
import com.android.systemui.InitController;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.SystemUIAppComponentFactoryBase$instantiateApplicationCompat$1;
import com.android.systemui.SystemUIInitializerImpl;
import com.android.systemui.dagger.GlobalRootComponent;
import com.android.systemui.dagger.SysUIComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.util.NotificationChannels;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeMap;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class SystemUIApplicationImpl extends Application {
    public BootCompleteCacheImpl mBootCompleteCache;
    public SystemUIAppComponentFactoryBase$instantiateApplicationCompat$1 mContextAvailableCallback;
    public SystemUIInitializerImpl mInitializer;
    public ProcessWrapper mProcessWrapper;
    public CoreStartable[] mServices;
    public boolean mServicesStarted;
    public SysUIComponent mSysUIComponent;

    public SystemUIApplicationImpl() {
        String strCurrentProcessName = ActivityThread.currentProcessName();
        if (strCurrentProcessName == null || !strCurrentProcessName.contains(":")) {
            Producer.init(new InitArguments(2, LineageHardwareManager.FEATURE_VIBRATOR));
            Trace.registerWithPerfetto();
        }
        ProtoLog.REQUIRE_PROTOLOGTOOL = false;
    }

    public static void notifyBootCompleted(CoreStartable coreStartable) {
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, coreStartable.getClass().getSimpleName().concat(".onBootCompleted()"));
        }
        coreStartable.onBootCompleted();
        Trace.endSection();
    }

    public static void startStartable(CoreStartable coreStartable) {
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, coreStartable.getClass().getSimpleName().concat(".start()"));
        }
        coreStartable.start();
        Trace.endSection();
    }

    public static void timeInitialization(String str, Runnable runnable, TimingsTraceLog timingsTraceLog, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        timingsTraceLog.traceBegin(str2 + " " + str);
        runnable.run();
        timingsTraceLog.traceEnd();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 1000) {
            Log.w("SystemUIService", "Initialization of " + str + " took " + jCurrentTimeMillis2 + " ms");
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        if (this.mServicesStarted) {
            ConfigurationForwarder configurationForwarder = this.mSysUIComponent.getConfigurationForwarder();
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, configurationForwarder.getClass().getSimpleName().concat(".onConfigurationChanged()"));
            }
            configurationForwarder.onConfigurationChanged(configuration);
            Trace.endSection();
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        TimingsTraceLog timingsTraceLog = new TimingsTraceLog("SystemUIBootTiming", 4096L);
        timingsTraceLog.traceBegin("DependencyInjection");
        SystemUIInitializerImpl systemUIInitializerImplAccess$createSystemUIInitializerInternal = SystemUIAppComponentFactoryBase.access$createSystemUIInitializerInternal(this.mContextAvailableCallback.this$0, this);
        this.mInitializer = systemUIInitializerImplAccess$createSystemUIInitializerInternal;
        SysUIComponent sysUIComponent = systemUIInitializerImplAccess$createSystemUIInitializerInternal.getSysUIComponent();
        this.mSysUIComponent = sysUIComponent;
        this.mBootCompleteCache = sysUIComponent.provideBootCacheImpl();
        timingsTraceLog.traceEnd();
        GlobalRootComponent rootComponent = this.mInitializer.getRootComponent();
        rootComponent.getMainLooper().setTraceTag(4096L);
        this.mProcessWrapper = rootComponent.getProcessWrapper();
        setTheme(R.style.Theme_SystemUI);
        rootComponent.getSystemPropertiesHelper().getClass();
        final int i = 0;
        View.setTraceLayoutSteps(SystemProperties.getBoolean("persist.debug.trace_layouts", false));
        rootComponent.getSystemPropertiesHelper().getClass();
        View.setTracedRequestLayoutClassClass(SystemProperties.get("persist.debug.trace_request_layout_class", (String) null));
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (L.traceEnabled != zIsTagEnabled) {
            L.traceEnabled = zIsTagEnabled;
            if (zIsTagEnabled && L.lottieTrace == null) {
                L.lottieTrace = new ThreadLocal();
            }
        }
        L.networkCacheEnabled = false;
        final int i2 = 1;
        Animator.setPostNotifyEndListenerEnabled(true);
        this.mProcessWrapper.getClass();
        if (!ProcessWrapper.isSystemUser()) {
            String strCurrentProcessName = ActivityThread.currentProcessName();
            if (strCurrentProcessName == null || !strCurrentProcessName.contains(":")) {
                startSecondaryUserServicesIfNeeded();
                return;
            }
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCKED_BOOT_COMPLETED");
        intentFilter.setPriority(1000);
        int gPUContextPriority = SurfaceControl.getGPUContextPriority();
        Log.i("SystemUIService", "Found SurfaceFlinger's GPU Priority: " + gPUContextPriority);
        if (gPUContextPriority == ThreadedRenderer.EGL_CONTEXT_PRIORITY_REALTIME_NV) {
            Log.i("SystemUIService", "Setting SysUI's GPU Context priority to: " + ThreadedRenderer.EGL_CONTEXT_PRIORITY_HIGH_IMG);
            ThreadedRenderer.setContextPriority(ThreadedRenderer.EGL_CONTEXT_PRIORITY_HIGH_IMG);
        }
        registerReceiver(new BroadcastReceiver(this) { // from class: com.android.systemui.application.impl.SystemUIApplicationImpl.1
            public final /* synthetic */ SystemUIApplicationImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                switch (i) {
                    case 0:
                        if (!this.this$0.mBootCompleteCache.bootComplete.get()) {
                            this.this$0.unregisterReceiver(this);
                            this.this$0.mBootCompleteCache.setBootComplete();
                            SystemUIApplicationImpl systemUIApplicationImpl = this.this$0;
                            if (systemUIApplicationImpl.mServicesStarted) {
                                int length = systemUIApplicationImpl.mServices.length;
                                for (int i3 = 0; i3 < length; i3++) {
                                    SystemUIApplicationImpl.notifyBootCompleted(this.this$0.mServices[i3]);
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        if ("android.intent.action.LOCALE_CHANGED".equals(intent.getAction()) && this.this$0.mBootCompleteCache.bootComplete.get()) {
                            NotificationChannels.createAll(context);
                            break;
                        }
                        break;
                }
            }
        }, intentFilter);
        registerReceiver(new BroadcastReceiver(this) { // from class: com.android.systemui.application.impl.SystemUIApplicationImpl.1
            public final /* synthetic */ SystemUIApplicationImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                switch (i2) {
                    case 0:
                        if (!this.this$0.mBootCompleteCache.bootComplete.get()) {
                            this.this$0.unregisterReceiver(this);
                            this.this$0.mBootCompleteCache.setBootComplete();
                            SystemUIApplicationImpl systemUIApplicationImpl = this.this$0;
                            if (systemUIApplicationImpl.mServicesStarted) {
                                int length = systemUIApplicationImpl.mServices.length;
                                for (int i3 = 0; i3 < length; i3++) {
                                    SystemUIApplicationImpl.notifyBootCompleted(this.this$0.mServices[i3]);
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        if ("android.intent.action.LOCALE_CHANGED".equals(intent.getAction()) && this.this$0.mBootCompleteCache.bootComplete.get()) {
                            NotificationChannels.createAll(context);
                            break;
                        }
                        break;
                }
            }
        }, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
    }

    public final void startSecondaryUserServicesIfNeeded() {
        this.mProcessWrapper.getClass();
        if (ProcessWrapper.isSystemUser()) {
            return;
        }
        TreeMap treeMap = new TreeMap(Comparator.comparing(new ViewCapture$$ExternalSyntheticLambda5()));
        treeMap.putAll(this.mSysUIComponent.getPerUserStartables());
        startServicesIfNeeded(treeMap, "StartSecondaryServices", null);
    }

    public final void startServicesIfNeeded(Map map, String str, String str2) {
        ArrayDeque arrayDeque;
        if (this.mServicesStarted) {
            return;
        }
        this.mServices = new CoreStartable[map.size() + (str2 == null ? 0 : 1)];
        if (!this.mBootCompleteCache.bootComplete.get()) {
            this.mInitializer.getRootComponent().getSystemPropertiesHelper().getClass();
            if ("1".equals(SystemProperties.get("sys.boot_completed"))) {
                this.mBootCompleteCache.setBootComplete();
            }
        }
        DumpManager dumpManagerCreateDumpManager = this.mSysUIComponent.createDumpManager();
        Process.myUserHandle().getIdentifier();
        TimingsTraceLog timingsTraceLog = new TimingsTraceLog("SystemUIBootTiming", 4096L);
        timingsTraceLog.traceBegin(str);
        HashSet hashSet = new HashSet();
        timingsTraceLog.traceBegin("Topologically start Core Startables");
        ArrayDeque arrayDeque2 = new ArrayDeque(((TreeMap) map).entrySet());
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayDeque = new ArrayDeque(map.size());
            boolean z = false;
            while (!arrayDeque2.isEmpty()) {
                Map.Entry entry = (Map.Entry) arrayDeque2.removeFirst();
                Class cls = (Class) entry.getKey();
                Set set = (Set) this.mSysUIComponent.getStartableDependencies().get(cls);
                if (set == null || hashSet.containsAll(set)) {
                    String name = cls.getName();
                    SystemUIApplicationImpl$$ExternalSyntheticLambda0 systemUIApplicationImpl$$ExternalSyntheticLambda0 = new SystemUIApplicationImpl$$ExternalSyntheticLambda0();
                    systemUIApplicationImpl$$ExternalSyntheticLambda0.f$0 = this;
                    systemUIApplicationImpl$$ExternalSyntheticLambda0.f$1 = i2;
                    systemUIApplicationImpl$$ExternalSyntheticLambda0.f$2 = name;
                    systemUIApplicationImpl$$ExternalSyntheticLambda0.f$3 = entry;
                    VarHandle.storeStoreFence();
                    timeInitialization(name, systemUIApplicationImpl$$ExternalSyntheticLambda0, timingsTraceLog, str);
                    hashSet.add(cls);
                    i2++;
                    z = true;
                } else {
                    arrayDeque.add(entry);
                }
            }
            i++;
            if (!z || arrayDeque.isEmpty()) {
                break;
            } else {
                arrayDeque2 = arrayDeque;
            }
        }
        if (!arrayDeque.isEmpty()) {
            while (!arrayDeque.isEmpty()) {
                Class cls2 = (Class) ((Map.Entry) arrayDeque.removeFirst()).getKey();
                Set<Class> set2 = (Set) this.mSysUIComponent.getStartableDependencies().get(cls2);
                StringJoiner stringJoiner = new StringJoiner(", ");
                for (Class cls3 : set2) {
                    if (!hashSet.contains(cls3)) {
                        stringJoiner.add(cls3.getName());
                    }
                }
                Log.e("SystemUIService", "Failed to start " + cls2.getName() + ". Missing dependencies: [" + stringJoiner + "]");
            }
            throw new RuntimeException("Failed to start all CoreStartables. Check logcat!");
        }
        Log.i("SystemUIService", "Topological CoreStartables completed in " + i + " iterations");
        timingsTraceLog.traceEnd();
        if (str2 != null) {
            SystemUIApplicationImpl$$ExternalSyntheticLambda1 systemUIApplicationImpl$$ExternalSyntheticLambda1 = new SystemUIApplicationImpl$$ExternalSyntheticLambda1();
            systemUIApplicationImpl$$ExternalSyntheticLambda1.f$0 = this;
            systemUIApplicationImpl$$ExternalSyntheticLambda1.f$1 = str2;
            VarHandle.storeStoreFence();
            timeInitialization(str2, systemUIApplicationImpl$$ExternalSyntheticLambda1, timingsTraceLog, str);
        }
        int i3 = 0;
        while (true) {
            CoreStartable[] coreStartableArr = this.mServices;
            if (i3 >= coreStartableArr.length) {
                break;
            }
            CoreStartable coreStartable = coreStartableArr[i3];
            if (this.mBootCompleteCache.bootComplete.get()) {
                notifyBootCompleted(coreStartable);
            }
            if (coreStartable.isDumpCritical()) {
                dumpManagerCreateDumpManager.getClass();
                dumpManagerCreateDumpManager.registerCriticalDumpable(coreStartable.getClass().getName(), coreStartable);
            } else {
                dumpManagerCreateDumpManager.registerNormalDumpable(coreStartable);
            }
            i3++;
        }
        InitController initController = this.mSysUIComponent.getInitController();
        while (!initController.mTasks.isEmpty()) {
            ((Runnable) initController.mTasks.remove(0)).run();
        }
        initController.mTasksExecuted = true;
        timingsTraceLog.traceEnd();
        this.mServicesStarted = true;
    }

    public final void startSystemUserServicesIfNeeded() {
        this.mProcessWrapper.getClass();
        if (!ProcessWrapper.isSystemUser()) {
            Log.wtf("SystemUIService", "Tried starting SystemUser services on non-SystemUser");
            return;
        }
        String vendorComponent = this.mInitializer.getVendorComponent(getResources());
        TreeMap treeMap = new TreeMap(Comparator.comparing(new ViewCapture$$ExternalSyntheticLambda5()));
        treeMap.putAll(this.mSysUIComponent.getStartables());
        treeMap.putAll(this.mSysUIComponent.getPerUserStartables());
        startServicesIfNeeded(treeMap, "StartServices", vendorComponent);
    }
}
