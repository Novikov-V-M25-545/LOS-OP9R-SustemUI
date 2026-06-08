package com.android.systemui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.ArrayMap;
import android.util.Log;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dagger.GlobalRootComponent;
import com.android.systemui.dagger.ReferenceGlobalRootComponent;
import com.android.systemui.dagger.ReferenceSysUIComponent;
import com.android.systemui.dagger.SysUIComponent;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationSectionsManager;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.InitializationChecker;
import com.android.wm.shell.R;
import com.android.wm.shell.dagger.WMComponent;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.sysui.ShellInterface;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SystemUIInitializer {
    private static final String TAG = "SystemUIFactory";
    private final Context mContext;
    private InitializationChecker mInitializationChecker;
    private GlobalRootComponent mRootComponent;
    private SysUIComponent mSysUIComponent;
    private WMComponent mWMComponent;

    /* JADX INFO: renamed from: com.android.systemui.SystemUIInitializer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardTransitions {
    }

    /* JADX INFO: renamed from: com.android.systemui.SystemUIInitializer$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ShellTransitions {
    }

    /* JADX INFO: renamed from: com.android.systemui.SystemUIInitializer$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements ShellInterface {
    }

    public static void $r8$lambda$QYvDnW0XyzgDh_C_u5znA3aE5Nk(SystemUIInitializer systemUIInitializer, WMComponent.Builder builder, HandlerThread handlerThread) {
        DaggerReferenceGlobalRootComponent.WMComponentBuilder wMComponentBuilder = (DaggerReferenceGlobalRootComponent.WMComponentBuilder) builder;
        wMComponentBuilder.setShellMainThread = handlerThread;
        systemUIInitializer.mWMComponent = wMComponentBuilder.build();
    }

    public SystemUIInitializer(Context context) {
        this.mContext = context;
    }

    public abstract GlobalRootComponent.Builder getGlobalRootComponentBuilder();

    public GlobalRootComponent getRootComponent() {
        return this.mRootComponent;
    }

    public SysUIComponent getSysUIComponent() {
        return this.mSysUIComponent;
    }

    public String getVendorComponent(Resources resources) {
        return resources.getString(R.string.config_systemUIVendorServiceComponent);
    }

    public WMComponent getWMComponent() {
        return this.mWMComponent;
    }

    public void init(boolean z) throws ExecutionException, InterruptedException {
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentBuilder referenceSysUIComponentBuilder;
        GlobalRootComponent.Builder globalRootComponentBuilder = getGlobalRootComponentBuilder();
        Context context = this.mContext;
        DaggerReferenceGlobalRootComponent.Builder builder = (DaggerReferenceGlobalRootComponent.Builder) globalRootComponentBuilder;
        builder.getClass();
        context.getClass();
        builder.context = context;
        builder.instrumentationTest = Boolean.valueOf(z);
        ReferenceGlobalRootComponent referenceGlobalRootComponentBuild = builder.build();
        this.mRootComponent = referenceGlobalRootComponentBuild;
        InitializationChecker initializationChecker = ((DaggerReferenceGlobalRootComponent.ReferenceGlobalRootComponentImpl) referenceGlobalRootComponentBuild).getInitializationChecker();
        this.mInitializationChecker = initializationChecker;
        boolean zInitializeComponents = initializationChecker.initializeComponents();
        Context context2 = this.mContext;
        WMComponent.Builder wMComponentBuilder = this.mRootComponent.getWMComponentBuilder();
        if (this.mInitializationChecker.initializeComponents() && context2.getResources().getBoolean(R.bool.config_enableShellMainThread)) {
            HandlerThread handlerThread = new HandlerThread("wmshell.main", -4);
            handlerThread.start();
            Handler handlerCreateAsync = Handler.createAsync(handlerThread.getLooper());
            SystemUIInitializer$$ExternalSyntheticLambda0 systemUIInitializer$$ExternalSyntheticLambda0 = new SystemUIInitializer$$ExternalSyntheticLambda0();
            systemUIInitializer$$ExternalSyntheticLambda0.f$0 = this;
            systemUIInitializer$$ExternalSyntheticLambda0.f$1 = wMComponentBuilder;
            systemUIInitializer$$ExternalSyntheticLambda0.f$2 = handlerThread;
            VarHandle.storeStoreFence();
            if (!handlerCreateAsync.runWithScissors(systemUIInitializer$$ExternalSyntheticLambda0, 5000L)) {
                Log.w(TAG, "Failed to initialize WMComponent");
                throw new RuntimeException();
            }
        } else {
            this.mWMComponent = ((DaggerReferenceGlobalRootComponent.WMComponentBuilder) wMComponentBuilder).build();
        }
        ReferenceSysUIComponent.Builder sysUIComponent = ((DaggerReferenceGlobalRootComponent.ReferenceGlobalRootComponentImpl) this.mRootComponent).getSysUIComponent();
        if (zInitializeComponents) {
            SysUIComponent.Builder builderPrepareSysUIComponentBuilder = prepareSysUIComponentBuilder(sysUIComponent, this.mWMComponent);
            ShellInterface shell = this.mWMComponent.getShell();
            referenceSysUIComponentBuilder = (DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentBuilder) builderPrepareSysUIComponentBuilder;
            referenceSysUIComponentBuilder.getClass();
            shell.getClass();
            referenceSysUIComponentBuilder.setShell = shell;
            Optional pip = this.mWMComponent.getPip();
            pip.getClass();
            referenceSysUIComponentBuilder.setPip = pip;
            Optional splitScreen = this.mWMComponent.getSplitScreen();
            splitScreen.getClass();
            referenceSysUIComponentBuilder.setSplitScreen = splitScreen;
            Optional oneHanded = this.mWMComponent.getOneHanded();
            oneHanded.getClass();
            referenceSysUIComponentBuilder.setOneHanded = oneHanded;
            Optional bubbles = this.mWMComponent.getBubbles();
            bubbles.getClass();
            referenceSysUIComponentBuilder.setBubbles = bubbles;
            Optional taskViewFactory = this.mWMComponent.getTaskViewFactory();
            taskViewFactory.getClass();
            referenceSysUIComponentBuilder.setTaskViewFactory = taskViewFactory;
            ShellTransitions shellTransitions = this.mWMComponent.getShellTransitions();
            shellTransitions.getClass();
            referenceSysUIComponentBuilder.setShellTransitions = shellTransitions;
            KeyguardTransitions keyguardTransitions = this.mWMComponent.getKeyguardTransitions();
            keyguardTransitions.getClass();
            referenceSysUIComponentBuilder.setKeyguardTransitions = keyguardTransitions;
            Optional startingSurface = this.mWMComponent.getStartingSurface();
            startingSurface.getClass();
            referenceSysUIComponentBuilder.setStartingSurface = startingSurface;
            Optional displayAreaHelper = this.mWMComponent.getDisplayAreaHelper();
            displayAreaHelper.getClass();
            referenceSysUIComponentBuilder.setDisplayAreaHelper = displayAreaHelper;
            Optional recentTasks = this.mWMComponent.getRecentTasks();
            recentTasks.getClass();
            referenceSysUIComponentBuilder.setRecentTasks = recentTasks;
            Optional backAnimation = this.mWMComponent.getBackAnimation();
            backAnimation.getClass();
            referenceSysUIComponentBuilder.setBackAnimation = backAnimation;
            Optional desktopMode = this.mWMComponent.getDesktopMode();
            desktopMode.getClass();
            referenceSysUIComponentBuilder.setDesktopMode = desktopMode;
            Optional appZoomOut = this.mWMComponent.getAppZoomOut();
            appZoomOut.getClass();
            referenceSysUIComponentBuilder.setAppZoomOut = appZoomOut;
            Optional appHandles = this.mWMComponent.getAppHandles();
            appHandles.getClass();
            referenceSysUIComponentBuilder.setAppHandles = appHandles;
            this.mWMComponent.init();
        } else {
            SysUIComponent.Builder builderPrepareSysUIComponentBuilder2 = prepareSysUIComponentBuilder(sysUIComponent, this.mWMComponent);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            referenceSysUIComponentBuilder = (DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentBuilder) builderPrepareSysUIComponentBuilder2;
            referenceSysUIComponentBuilder.getClass();
            referenceSysUIComponentBuilder.setShell = anonymousClass3;
            Optional optionalOfNullable = Optional.ofNullable(null);
            optionalOfNullable.getClass();
            referenceSysUIComponentBuilder.setPip = optionalOfNullable;
            Optional optionalOfNullable2 = Optional.ofNullable(null);
            optionalOfNullable2.getClass();
            referenceSysUIComponentBuilder.setSplitScreen = optionalOfNullable2;
            Optional optionalOfNullable3 = Optional.ofNullable(null);
            optionalOfNullable3.getClass();
            referenceSysUIComponentBuilder.setOneHanded = optionalOfNullable3;
            Optional optionalOfNullable4 = Optional.ofNullable(null);
            optionalOfNullable4.getClass();
            referenceSysUIComponentBuilder.setBubbles = optionalOfNullable4;
            Optional optionalOfNullable5 = Optional.ofNullable(null);
            optionalOfNullable5.getClass();
            referenceSysUIComponentBuilder.setTaskViewFactory = optionalOfNullable5;
            referenceSysUIComponentBuilder.setShellTransitions = new AnonymousClass2();
            referenceSysUIComponentBuilder.setKeyguardTransitions = new AnonymousClass1();
            Optional optionalOfNullable6 = Optional.ofNullable(null);
            optionalOfNullable6.getClass();
            referenceSysUIComponentBuilder.setDisplayAreaHelper = optionalOfNullable6;
            Optional optionalOfNullable7 = Optional.ofNullable(null);
            optionalOfNullable7.getClass();
            referenceSysUIComponentBuilder.setStartingSurface = optionalOfNullable7;
            Optional optionalOfNullable8 = Optional.ofNullable(null);
            optionalOfNullable8.getClass();
            referenceSysUIComponentBuilder.setRecentTasks = optionalOfNullable8;
            Optional optionalOfNullable9 = Optional.ofNullable(null);
            optionalOfNullable9.getClass();
            referenceSysUIComponentBuilder.setBackAnimation = optionalOfNullable9;
            Optional optionalOfNullable10 = Optional.ofNullable(null);
            optionalOfNullable10.getClass();
            referenceSysUIComponentBuilder.setDesktopMode = optionalOfNullable10;
            Optional optionalOfNullable11 = Optional.ofNullable(null);
            optionalOfNullable11.getClass();
            referenceSysUIComponentBuilder.setAppZoomOut = optionalOfNullable11;
            Optional optionalOfNullable12 = Optional.ofNullable(null);
            optionalOfNullable12.getClass();
            referenceSysUIComponentBuilder.setAppHandles = optionalOfNullable12;
        }
        ReferenceSysUIComponent referenceSysUIComponentBuild = referenceSysUIComponentBuilder.build();
        this.mSysUIComponent = referenceSysUIComponentBuild;
        Dependency dependencyCreateDependency = ((DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl) referenceSysUIComponentBuild).createDependency();
        ArrayMap arrayMap = dependencyCreateDependency.mProviders;
        Lazy lazy = dependencyCreateDependency.mTimeTickHandler;
        Objects.requireNonNull(lazy);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda0 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda0.f$0 = lazy;
        VarHandle.storeStoreFence();
        arrayMap.put(Dependency.TIME_TICK_HANDLER, dependency$$ExternalSyntheticLambda0);
        ArrayMap arrayMap2 = dependencyCreateDependency.mProviders;
        Lazy lazy2 = dependencyCreateDependency.mBgLooper;
        Objects.requireNonNull(lazy2);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda02 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda02.f$0 = lazy2;
        VarHandle.storeStoreFence();
        arrayMap2.put(Dependency.BG_LOOPER, dependency$$ExternalSyntheticLambda02);
        ArrayMap arrayMap3 = dependencyCreateDependency.mProviders;
        Lazy lazy3 = dependencyCreateDependency.mBroadcastDispatcher;
        Objects.requireNonNull(lazy3);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda03 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda03.f$0 = lazy3;
        VarHandle.storeStoreFence();
        arrayMap3.put(BroadcastDispatcher.class, dependency$$ExternalSyntheticLambda03);
        ArrayMap arrayMap4 = dependencyCreateDependency.mProviders;
        Lazy lazy4 = dependencyCreateDependency.mBluetoothController;
        Objects.requireNonNull(lazy4);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda04 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda04.f$0 = lazy4;
        VarHandle.storeStoreFence();
        arrayMap4.put(BluetoothControllerImpl.class, dependency$$ExternalSyntheticLambda04);
        ArrayMap arrayMap5 = dependencyCreateDependency.mProviders;
        Lazy lazy5 = dependencyCreateDependency.mKeyguardUpdateMonitor;
        Objects.requireNonNull(lazy5);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda05 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda05.f$0 = lazy5;
        VarHandle.storeStoreFence();
        arrayMap5.put(KeyguardUpdateMonitor.class, dependency$$ExternalSyntheticLambda05);
        ArrayMap arrayMap6 = dependencyCreateDependency.mProviders;
        Lazy lazy6 = dependencyCreateDependency.mDeviceProvisionedController;
        Objects.requireNonNull(lazy6);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda06 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda06.f$0 = lazy6;
        VarHandle.storeStoreFence();
        arrayMap6.put(DeviceProvisionedController.class, dependency$$ExternalSyntheticLambda06);
        ArrayMap arrayMap7 = dependencyCreateDependency.mProviders;
        Lazy lazy7 = dependencyCreateDependency.mPluginManager;
        Objects.requireNonNull(lazy7);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda07 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda07.f$0 = lazy7;
        VarHandle.storeStoreFence();
        arrayMap7.put(PluginManager.class, dependency$$ExternalSyntheticLambda07);
        ArrayMap arrayMap8 = dependencyCreateDependency.mProviders;
        Lazy lazy8 = dependencyCreateDependency.mAssistManager;
        Objects.requireNonNull(lazy8);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda08 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda08.f$0 = lazy8;
        VarHandle.storeStoreFence();
        arrayMap8.put(AssistManager.class, dependency$$ExternalSyntheticLambda08);
        ArrayMap arrayMap9 = dependencyCreateDependency.mProviders;
        Lazy lazy9 = dependencyCreateDependency.mTunerService;
        Objects.requireNonNull(lazy9);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda09 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda09.f$0 = lazy9;
        VarHandle.storeStoreFence();
        arrayMap9.put(TunerService.class, dependency$$ExternalSyntheticLambda09);
        ArrayMap arrayMap10 = dependencyCreateDependency.mProviders;
        Lazy lazy10 = dependencyCreateDependency.mDarkIconDispatcher;
        Objects.requireNonNull(lazy10);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda010 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda010.f$0 = lazy10;
        VarHandle.storeStoreFence();
        arrayMap10.put(DarkIconDispatcher.class, dependency$$ExternalSyntheticLambda010);
        ArrayMap arrayMap11 = dependencyCreateDependency.mProviders;
        Lazy lazy11 = dependencyCreateDependency.mFragmentService;
        Objects.requireNonNull(lazy11);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda011 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda011.f$0 = lazy11;
        VarHandle.storeStoreFence();
        arrayMap11.put(FragmentService.class, dependency$$ExternalSyntheticLambda011);
        ArrayMap arrayMap12 = dependencyCreateDependency.mProviders;
        Lazy lazy12 = dependencyCreateDependency.mVolumeDialogController;
        Objects.requireNonNull(lazy12);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda012 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda012.f$0 = lazy12;
        VarHandle.storeStoreFence();
        arrayMap12.put(VolumeDialogController.class, dependency$$ExternalSyntheticLambda012);
        ArrayMap arrayMap13 = dependencyCreateDependency.mProviders;
        Lazy lazy13 = dependencyCreateDependency.mMetricsLogger;
        Objects.requireNonNull(lazy13);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda013 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda013.f$0 = lazy13;
        VarHandle.storeStoreFence();
        arrayMap13.put(MetricsLogger.class, dependency$$ExternalSyntheticLambda013);
        ArrayMap arrayMap14 = dependencyCreateDependency.mProviders;
        Lazy lazy14 = dependencyCreateDependency.mUiOffloadThread;
        Objects.requireNonNull(lazy14);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda014 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda014.f$0 = lazy14;
        VarHandle.storeStoreFence();
        arrayMap14.put(UiOffloadThread.class, dependency$$ExternalSyntheticLambda014);
        ArrayMap arrayMap15 = dependencyCreateDependency.mProviders;
        Lazy lazy15 = dependencyCreateDependency.mLightBarController;
        Objects.requireNonNull(lazy15);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda015 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda015.f$0 = lazy15;
        VarHandle.storeStoreFence();
        arrayMap15.put(LightBarControllerImpl.class, dependency$$ExternalSyntheticLambda015);
        ArrayMap arrayMap16 = dependencyCreateDependency.mProviders;
        Lazy lazy16 = dependencyCreateDependency.mLauncherProxyService;
        Objects.requireNonNull(lazy16);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda016 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda016.f$0 = lazy16;
        VarHandle.storeStoreFence();
        arrayMap16.put(LauncherProxyService.class, dependency$$ExternalSyntheticLambda016);
        ArrayMap arrayMap17 = dependencyCreateDependency.mProviders;
        Lazy lazy17 = dependencyCreateDependency.mNavBarModeController;
        Objects.requireNonNull(lazy17);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda017 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda017.f$0 = lazy17;
        VarHandle.storeStoreFence();
        arrayMap17.put(NavigationModeController.class, dependency$$ExternalSyntheticLambda017);
        ArrayMap arrayMap18 = dependencyCreateDependency.mProviders;
        Lazy lazy18 = dependencyCreateDependency.mNavigationBarController;
        Objects.requireNonNull(lazy18);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda018 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda018.f$0 = lazy18;
        VarHandle.storeStoreFence();
        arrayMap18.put(NavigationBarControllerImpl.class, dependency$$ExternalSyntheticLambda018);
        ArrayMap arrayMap19 = dependencyCreateDependency.mProviders;
        Lazy lazy19 = dependencyCreateDependency.mStatusBarStateController;
        Objects.requireNonNull(lazy19);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda019 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda019.f$0 = lazy19;
        VarHandle.storeStoreFence();
        arrayMap19.put(StatusBarStateController.class, dependency$$ExternalSyntheticLambda019);
        ArrayMap arrayMap20 = dependencyCreateDependency.mProviders;
        Lazy lazy20 = dependencyCreateDependency.mNotificationMediaManager;
        Objects.requireNonNull(lazy20);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda020 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda020.f$0 = lazy20;
        VarHandle.storeStoreFence();
        arrayMap20.put(NotificationMediaManager.class, dependency$$ExternalSyntheticLambda020);
        ArrayMap arrayMap21 = dependencyCreateDependency.mProviders;
        Lazy lazy21 = dependencyCreateDependency.mSysUiStateFlagsContainer;
        Objects.requireNonNull(lazy21);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda021 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda021.f$0 = lazy21;
        VarHandle.storeStoreFence();
        arrayMap21.put(SysUiState.class, dependency$$ExternalSyntheticLambda021);
        ArrayMap arrayMap22 = dependencyCreateDependency.mProviders;
        Lazy lazy22 = dependencyCreateDependency.mCommandQueue;
        Objects.requireNonNull(lazy22);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda022 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda022.f$0 = lazy22;
        VarHandle.storeStoreFence();
        arrayMap22.put(CommandQueue.class, dependency$$ExternalSyntheticLambda022);
        ArrayMap arrayMap23 = dependencyCreateDependency.mProviders;
        Lazy lazy23 = dependencyCreateDependency.mUiEventLogger;
        Objects.requireNonNull(lazy23);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda023 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda023.f$0 = lazy23;
        VarHandle.storeStoreFence();
        arrayMap23.put(UiEventLogger.class, dependency$$ExternalSyntheticLambda023);
        ArrayMap arrayMap24 = dependencyCreateDependency.mProviders;
        Lazy lazy24 = dependencyCreateDependency.mFeatureFlagsLazy;
        Objects.requireNonNull(lazy24);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda024 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda024.f$0 = lazy24;
        VarHandle.storeStoreFence();
        arrayMap24.put(FeatureFlags.class, dependency$$ExternalSyntheticLambda024);
        ArrayMap arrayMap25 = dependencyCreateDependency.mProviders;
        Lazy lazy25 = dependencyCreateDependency.mNotificationSectionsManagerLazy;
        Objects.requireNonNull(lazy25);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda025 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda025.f$0 = lazy25;
        VarHandle.storeStoreFence();
        arrayMap25.put(NotificationSectionsManager.class, dependency$$ExternalSyntheticLambda025);
        ArrayMap arrayMap26 = dependencyCreateDependency.mProviders;
        Lazy lazy26 = dependencyCreateDependency.mScreenOffAnimationController;
        Objects.requireNonNull(lazy26);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda026 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda026.f$0 = lazy26;
        VarHandle.storeStoreFence();
        arrayMap26.put(ScreenOffAnimationController.class, dependency$$ExternalSyntheticLambda026);
        ArrayMap arrayMap27 = dependencyCreateDependency.mProviders;
        Lazy lazy27 = dependencyCreateDependency.mAmbientStateLazy;
        Objects.requireNonNull(lazy27);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda027 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda027.f$0 = lazy27;
        VarHandle.storeStoreFence();
        arrayMap27.put(AmbientState.class, dependency$$ExternalSyntheticLambda027);
        ArrayMap arrayMap28 = dependencyCreateDependency.mProviders;
        Lazy lazy28 = dependencyCreateDependency.mGroupMembershipManagerLazy;
        Objects.requireNonNull(lazy28);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda028 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda028.f$0 = lazy28;
        VarHandle.storeStoreFence();
        arrayMap28.put(GroupMembershipManagerImpl.class, dependency$$ExternalSyntheticLambda028);
        ArrayMap arrayMap29 = dependencyCreateDependency.mProviders;
        Lazy lazy29 = dependencyCreateDependency.mGroupExpansionManagerLazy;
        Objects.requireNonNull(lazy29);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda029 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda029.f$0 = lazy29;
        VarHandle.storeStoreFence();
        arrayMap29.put(GroupExpansionManagerImpl.class, dependency$$ExternalSyntheticLambda029);
        ArrayMap arrayMap30 = dependencyCreateDependency.mProviders;
        Lazy lazy30 = dependencyCreateDependency.mSystemUIDialogManagerLazy;
        Objects.requireNonNull(lazy30);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda030 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda030.f$0 = lazy30;
        VarHandle.storeStoreFence();
        arrayMap30.put(SystemUIDialogManager.class, dependency$$ExternalSyntheticLambda030);
        ArrayMap arrayMap31 = dependencyCreateDependency.mProviders;
        Lazy lazy31 = dependencyCreateDependency.mDialogTransitionAnimatorLazy;
        Objects.requireNonNull(lazy31);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda031 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda031.f$0 = lazy31;
        VarHandle.storeStoreFence();
        arrayMap31.put(DialogTransitionAnimator.class, dependency$$ExternalSyntheticLambda031);
        ArrayMap arrayMap32 = dependencyCreateDependency.mProviders;
        Lazy lazy32 = dependencyCreateDependency.mUserTrackerLazy;
        Objects.requireNonNull(lazy32);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda032 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda032.f$0 = lazy32;
        VarHandle.storeStoreFence();
        arrayMap32.put(UserTracker.class, dependency$$ExternalSyntheticLambda032);
        ArrayMap arrayMap33 = dependencyCreateDependency.mProviders;
        Lazy lazy33 = dependencyCreateDependency.mSysUIStateDisplaysInteractor;
        Objects.requireNonNull(lazy33);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda033 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda033.f$0 = lazy33;
        VarHandle.storeStoreFence();
        arrayMap33.put(SysUIStateDisplaysInteractor.class, dependency$$ExternalSyntheticLambda033);
        ArrayMap arrayMap34 = dependencyCreateDependency.mProviders;
        Lazy lazy34 = dependencyCreateDependency.mStatusBarWindowControllerStoreLazy;
        Objects.requireNonNull(lazy34);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda034 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda034.f$0 = lazy34;
        VarHandle.storeStoreFence();
        arrayMap34.put(StatusBarWindowControllerStore.class, dependency$$ExternalSyntheticLambda034);
        Dependency.setInstance(dependencyCreateDependency);
    }

    public SysUIComponent.Builder prepareSysUIComponentBuilder(SysUIComponent.Builder builder, WMComponent wMComponent) {
        return builder;
    }
}
