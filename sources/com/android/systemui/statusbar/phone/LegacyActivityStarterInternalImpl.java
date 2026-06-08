package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.desktop.DesktopFirstRepository;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.model.SysUiState;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyActivityStarterInternalImpl implements ActivityStarterInternal {
    public final ActivityIntentHelper activityIntentHelper;
    public final IActivityTaskManager activityTaskManager;
    public final ActivityTransitionAnimator activityTransitionAnimator;
    public final Lazy assistManagerLazy;
    public final Lazy biometricUnlockControllerLazy;
    public final Lazy centralSurfacesOptLazy;
    public final CommandQueue commandQueue;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final ShadeDialogContextInteractorImpl contextInteractor;
    public final DesktopFirstRepository desktopFirstRepository;
    public final DeviceProvisionedController deviceProvisionedController;
    public final Lazy dozeServiceHostLazy;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final Lazy keyguardViewMediatorLazy;
    public final NotificationLockscreenUserManager lockScreenUserManager;
    public final DelayableExecutor mainExecutor;
    public final Lazy notifShadeWindowControllerLazy;
    public final PerDisplayRepository perDisplaySysUiStateRepository;
    public final ShadeAnimationInteractor shadeAnimationInteractor;
    public final Lazy shadeControllerLazy;
    public final Lazy statusBarKeyguardViewManagerLazy;
    public final StatusBarStateControllerImpl statusBarStateController;
    public final StatusBarWindowControllerStore statusBarWindowControllerStore;
    public final UserTracker userTracker;
    public final WakefulnessLifecycle wakefulnessLifecycle;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $animate;
        public /* synthetic */ boolean $collapse;
        public /* synthetic */ String $customMessage;
        public /* synthetic */ boolean $isCommunalDismissLaunch;
        public /* synthetic */ LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 $runnable;
        public /* synthetic */ boolean $willLaunchResolverActivity;
        public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityStarterInternal.executeRunnableDismissingKeyguard$default(this.this$0, this.$runnable, null, this.$collapse, this.$willLaunchResolverActivity, this.$isCommunalDismissLaunch, this.$animate, this.$customMessage, 2);
        }
    }

    public LegacyActivityStarterInternalImpl(Lazy lazy, KeyguardStateController keyguardStateController, StatusBarStateControllerImpl statusBarStateControllerImpl, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, CommandQueue commandQueue, ShadeAnimationInteractor shadeAnimationInteractor, Lazy lazy7, Lazy lazy8, ActivityTransitionAnimator activityTransitionAnimator, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, NotificationLockscreenUserManager notificationLockscreenUserManager, StatusBarWindowControllerStore statusBarWindowControllerStore, WakefulnessLifecycle wakefulnessLifecycle, KeyguardUpdateMonitor keyguardUpdateMonitor, DeviceProvisionedController deviceProvisionedController, UserTracker userTracker, ActivityIntentHelper activityIntentHelper, IActivityTaskManager iActivityTaskManager, DelayableExecutor delayableExecutor, CoroutineScope coroutineScope, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, PerDisplayRepository perDisplayRepository, DesktopFirstRepository desktopFirstRepository) {
        this.centralSurfacesOptLazy = lazy;
        this.keyguardStateController = keyguardStateController;
        this.statusBarStateController = statusBarStateControllerImpl;
        this.assistManagerLazy = lazy2;
        this.dozeServiceHostLazy = lazy3;
        this.biometricUnlockControllerLazy = lazy4;
        this.keyguardViewMediatorLazy = lazy5;
        this.shadeControllerLazy = lazy6;
        this.commandQueue = commandQueue;
        this.shadeAnimationInteractor = shadeAnimationInteractor;
        this.statusBarKeyguardViewManagerLazy = lazy7;
        this.notifShadeWindowControllerLazy = lazy8;
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.contextInteractor = shadeDialogContextInteractorImpl;
        this.lockScreenUserManager = notificationLockscreenUserManager;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.deviceProvisionedController = deviceProvisionedController;
        this.userTracker = userTracker;
        this.activityIntentHelper = activityIntentHelper;
        this.activityTaskManager = iActivityTaskManager;
        this.mainExecutor = delayableExecutor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.perDisplaySysUiStateRepository = perDisplayRepository;
        this.desktopFirstRepository = desktopFirstRepository;
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str) {
        CentralSurfaces centralSurfaces$1;
        Log.i("LegacyActivityStarterInternalImpl", "Invoking dismissKeyguardThenExecute, afterKeyguardGone: " + z);
        boolean zWillRunAnimationOnKeyguard = onDismissAction.willRunAnimationOnKeyguard();
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        if (!zWillRunAnimationOnKeyguard && this.wakefulnessLifecycle.mWakefulness == 0 && ((KeyguardStateControllerImpl) keyguardStateController).mCanDismissLockScreen && !this.statusBarStateController.mLeaveOpenOnKeyguardHide && ((DozeServiceHost) this.dozeServiceHostLazy.get()).mPulsing) {
            ((BiometricUnlockController) this.biometricUnlockControllerLazy.get()).startWakeAndUnlock(2, (BiometricUnlockSource) null);
        }
        if (((KeyguardStateControllerImpl) keyguardStateController).mShowing) {
            ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).dismissWithAction(onDismissAction, runnable, z, str);
            return;
        }
        if (this.keyguardUpdateMonitor.mIsDreaming && (centralSurfaces$1 = getCentralSurfaces$1()) != null) {
            ((CentralSurfacesImpl) centralSurfaces$1).awakenDreams();
        }
        onDismissAction.onDismiss();
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void executeRunnableDismissingKeyguard(Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        LegacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1 legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1 = new LegacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1();
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$runnable = runnable;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.this$0 = this;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$dismissShade = z;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$deferred = z3;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$willAnimateOnKeyguard = z4;
        VarHandle.storeStoreFence();
        dismissKeyguardThenExecute(legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1, runnable2, z2, str);
    }

    public final UserHandle getActivityUserHandle$1(Intent intent) {
        for (String str : this.contextInteractor.getContext().getResources().getStringArray(R.array.system_ui_packages)) {
            ComponentName component = intent.getComponent();
            if (component == null) {
                break;
            }
            if (Intrinsics.areEqual(str, component.getPackageName())) {
                return new UserHandle(UserHandle.myUserId());
            }
        }
        return ((UserTrackerImpl) this.userTracker).getUserHandle();
    }

    public final CentralSurfaces getCentralSurfaces$1() {
        return (CentralSurfaces) ((Optional) this.centralSurfacesOptLazy.get()).orElse(null);
    }

    public final int getCurrentShadeDisplayId$1() {
        return this.contextInteractor.getContext().getDisplayId();
    }

    public final boolean isCommunalWidgetLaunch() {
        if (!this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            return false;
        }
        CommunalSceneInteractor communalSceneInteractor = this.communalSceneInteractor;
        return ((Boolean) communalSceneInteractor.isCommunalVisible.$$delegate_0.getValue()).booleanValue() && ((Boolean) communalSceneInteractor.isLaunchingWidget.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void registerTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie, ActivityTransitionAnimator.ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        this.activityTransitionAnimator.registerLongLivedTransitions(transitionCookie, new LegacyActivityStarterInternalImpl$registerTransition$factory$1(controllerFactory, this, controllerFactory.cookie, controllerFactory.component, controllerFactory.launchCujType, controllerFactory.returnCujType), coroutineScope);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final boolean shouldAnimateLaunch(boolean z) {
        return shouldAnimateLaunch$1(z, false);
    }

    public final boolean shouldAnimateLaunch$1(boolean z, boolean z2) {
        long flags;
        boolean z3 = z2 || isCommunalWidgetLaunch();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
        if (!keyguardStateControllerImpl.mOccluded || z3) {
            SysUiState sysUiState = (SysUiState) this.perDisplaySysUiStateRepository.get(getCurrentShadeDisplayId$1());
            if (sysUiState == null) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(getCurrentShadeDisplayId$1(), "SysUiState is null for display ", "LegacyActivityStarterInternalImpl");
                flags = 0;
            } else {
                flags = sysUiState.getFlags();
            }
            if ((flags & 67108864) == 0) {
                if (!Intrinsics.areEqual(this.desktopFirstRepository._isDisplayDesktopFirst.get(Integer.valueOf(getCurrentShadeDisplayId$1())), Boolean.TRUE)) {
                    if (z2 || !keyguardStateControllerImpl.mShowing) {
                        return true;
                    }
                    return z;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startActivity(android.content.Intent r22, boolean r23, com.android.systemui.animation.ActivityTransitionAnimator.Controller r24, boolean r25, android.os.UserHandle r26) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl.startActivity(android.content.Intent, boolean, com.android.systemui.animation.ActivityTransitionAnimator$Controller, boolean, android.os.UserHandle):void");
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions) {
        startActivityDismissingKeyguard(new ActivityStartOptions(intent, z, z2, callback, i, controller, str, z3, userHandle, activityOptions));
    }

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
    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, boolean z, Runnable runnable, View view, ActivityTransitionAnimator.Controller controller, boolean z2, boolean z3, Intent intent, Bundle bundle, String str) {
        if (view instanceof ExpandableNotificationRow) {
            CentralSurfaces centralSurfaces$1 = getCentralSurfaces$1();
            controller = centralSurfaces$1 != null ? ((CentralSurfacesImpl) centralSurfaces$1).mNotificationAnimationProvider.getAnimatorController((ExpandableNotificationRow) view) : null;
        }
        boolean zIsActivity = pendingIntent.isActivity();
        NotificationLockscreenUserManager notificationLockscreenUserManager = this.lockScreenUserManager;
        ActivityIntentHelper activityIntentHelper = this.activityIntentHelper;
        boolean z4 = zIsActivity && activityIntentHelper.getPendingTargetActivityInfo(pendingIntent, ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mCurrentUserId) == null;
        boolean z5 = z2 && pendingIntent.isActivity() && (z3 || activityIntentHelper.wouldPendingShowOverLockscreen(pendingIntent, ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mCurrentUserId));
        boolean z6 = (z4 || controller == null || !shouldAnimateLaunch$1(pendingIntent.isActivity(), z5)) ? false : true;
        ActivityTransitionAnimator.Controller controllerWrapAnimationControllerForShadeOrStatusBar$1 = wrapAnimationControllerForShadeOrStatusBar$1(controller, z, pendingIntent.isActivity());
        if (z5) {
            controllerWrapAnimationControllerForShadeOrStatusBar$1 = controllerWrapAnimationControllerForShadeOrStatusBar$1 != null ? new LegacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1(controllerWrapAnimationControllerForShadeOrStatusBar$1, this, z) : null;
        }
        boolean z7 = isCommunalWidgetLaunch() && !z5;
        boolean z8 = (z || z7) && !z6;
        LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 = new LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1();
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$controller = controllerWrapAnimationControllerForShadeOrStatusBar$1;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.this$0 = this;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$animate = z6;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$actuallyShowOverLockscreen = z5;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$intent = pendingIntent;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$collapse = z8;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$intentSentUiThreadCallback = runnable;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$extraOptions = bundle;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$fillInIntent = intent;
        VarHandle.storeStoreFence();
        DelayableExecutor delayableExecutor = this.mainExecutor;
        if (z5) {
            delayableExecutor.executeDelayed(legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1, 0);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$runnable = legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1;
        anonymousClass1.$collapse = z8;
        anonymousClass1.$willLaunchResolverActivity = z4;
        anonymousClass1.$isCommunalDismissLaunch = z7;
        anonymousClass1.$animate = z6;
        anonymousClass1.$customMessage = str;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(anonymousClass1, 0);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void unregisterTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie) {
        this.activityTransitionAnimator.unregister(transitionCookie);
    }

    public final ActivityTransitionAnimator.Controller wrapAnimationControllerForShadeOrStatusBar$1(ActivityTransitionAnimator.Controller controller, boolean z, boolean z2) {
        if (controller == null) {
            return null;
        }
        View rootView = controller.getTransitionContainer().getRootView();
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.getDefaultDisplay();
        rootView.getClass();
        Optional optionalWrapAnimationControllerIfInStatusBar = ((StatusBarWindowControllerImpl) statusBarWindowController).wrapAnimationControllerIfInStatusBar(rootView, controller);
        if (optionalWrapAnimationControllerIfInStatusBar.isPresent()) {
            return (ActivityTransitionAnimator.Controller) optionalWrapAnimationControllerIfInStatusBar.get();
        }
        if (getCentralSurfaces$1() == null || !z) {
            return controller;
        }
        return new StatusBarTransitionAnimatorController(controller, this.shadeAnimationInteractor, (ShadeController) this.shadeControllerLazy.get(), (NotificationShadeWindowController) this.notifShadeWindowControllerLazy.get(), this.commandQueue, getCurrentShadeDisplayId$1(), z2);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void startActivityDismissingKeyguard(ActivityStartOptions activityStartOptions) {
        Intent intent = activityStartOptions.getIntent();
        UserHandle userHandle = activityStartOptions.getUserHandle();
        if (userHandle == null) {
            userHandle = getActivityUserHandle$1(intent);
        }
        if (!activityStartOptions.getOnlyProvisioned() || ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).deviceProvisioned.get()) {
            boolean z = this.activityIntentHelper.getTargetActivityInfo(intent, ((NotificationLockscreenUserManagerImpl) this.lockScreenUserManager).mCurrentUserId, false) == null;
            boolean z2 = (activityStartOptions.getAnimationController() == null || z || !shouldAnimateLaunch$1(true, false)) ? false : true;
            ActivityTransitionAnimator.Controller controllerWrapAnimationControllerForShadeOrStatusBar$1 = wrapAnimationControllerForShadeOrStatusBar$1(activityStartOptions.getAnimationController(), activityStartOptions.getDismissShade(), true);
            boolean z3 = activityStartOptions.getDismissShade() && controllerWrapAnimationControllerForShadeOrStatusBar$1 == null;
            LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1 = new LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1();
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.this$0 = this;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$intent = intent;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$options = activityStartOptions;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$animController = controllerWrapAnimationControllerForShadeOrStatusBar$1;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$animate = z2;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$userHandle = userHandle;
            VarHandle.storeStoreFence();
            LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1 = new LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1();
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1.$options = activityStartOptions;
            VarHandle.storeStoreFence();
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
            executeRunnableDismissingKeyguard(legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1, legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1, z3, z, !(keyguardStateControllerImpl.mShowing && keyguardStateControllerImpl.mOccluded) || (this.communalSettingsInteractor.isCommunalFlagEnabled() && ((Boolean) this.communalSceneInteractor.isCommunalVisible.$$delegate_0.getValue()).booleanValue() && z3), z2, activityStartOptions.getCustomMessage());
        }
    }
}
