package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.service.notification.StatusBarNotification;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.DisplayCutoutBaseView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger$$ExternalSyntheticLambda8;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.Interpolators;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenShadeTransitionController implements Dumpable {
    public final ActivityStarter activityStarter;
    public final AmbientState ambientState;
    public Function1 animationHandlerOnKeyguardDismiss;
    public final List callbacks;
    public CentralSurfacesImpl centralSurfaces;
    public final Context context;
    public final NotificationShadeDepthController depthController;
    public int depthControllerTransitionDistance;
    public float dragDownAmount;
    public ValueAnimator dragDownAnimator;
    public final FalsingCollector falsingCollector;
    public boolean forceApplyAmount;
    public float fractionToShade;
    public int fullTransitionDistance;
    public int fullTransitionDistanceByTap;
    public boolean isWakingToShadeLocked;
    public final KeyguardBypassController keyguardBypassController;
    public final Lazy keyguardTransitionController$delegate;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass19 keyguardTransitionControllerFactory;
    public final NotificationLockscreenUserManager lockScreenUserManager;
    public final LSShadeTransitionLogger logger;
    public final MediaHierarchyManager mediaHierarchyManager;
    public boolean nextHideKeyguardNeedsNoAnimation;
    public int notificationShelfTransitionDistance;
    public NotificationStackScrollLayoutController nsslController;
    public final Lazy phoneShadeOverScroller$delegate;
    public float pulseHeight;
    public ValueAnimator pulseHeightAnimator;
    public QS qS;
    public final LockscreenShadeQsTransitionController qsTransitionController;
    public final LockscreenShadeScrimTransitionController scrimTransitionController;
    public final ShadeInteractor shadeInteractor;
    public final dagger.Lazy shadeLockscreenInteractorLazy;
    public final ShadeRepository shadeRepository;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass21 singleShadeOverScrollerFactory;
    public final Lazy splitShadeOverScroller$delegate;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass20 splitShadeOverScrollerFactory;
    public final SplitShadeStateControllerImpl splitShadeStateController;
    public final StatusBarStateControllerImpl statusBarStateController;
    public int statusBarTransitionDistance;
    public final DragDownHelper touchHelper;
    public int udfpsTransitionDistance;
    public boolean useSplitShade;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            LockscreenShadeTransitionController lockscreenShadeTransitionController = this.this$0;
            lockscreenShadeTransitionController.updateResources$6();
            DragDownHelper dragDownHelper = lockscreenShadeTransitionController.touchHelper;
            Context context = lockscreenShadeTransitionController.context;
            dragDownHelper.getClass();
            dragDownHelper.minDragDistance = context.getResources().getDimensionPixelSize(R.dimen.keyguard_drag_down_min_distance);
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            dragDownHelper.touchSlop = viewConfiguration.getScaledTouchSlop();
            dragDownHelper.slopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onExpandedChanged(boolean z) {
            ValueAnimator valueAnimator;
            LockscreenShadeTransitionController lockscreenShadeTransitionController = this.this$0;
            if (z) {
                return;
            }
            if (lockscreenShadeTransitionController.dragDownAmount != 0.0f && ((valueAnimator = lockscreenShadeTransitionController.dragDownAnimator) == null || !valueAnimator.isRunning())) {
                LogBuffer logBuffer = lockscreenShadeTransitionController.logger.buffer;
                logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.WARNING, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(3), null));
                lockscreenShadeTransitionController.setDragDownAmount$frameworks__base__packages__SystemUI__android_common__SystemUI_core(0.0f);
            }
            if (lockscreenShadeTransitionController.pulseHeight == 0.0f) {
                return;
            }
            ValueAnimator valueAnimator2 = lockscreenShadeTransitionController.pulseHeightAnimator;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                LogBuffer logBuffer2 = lockscreenShadeTransitionController.logger.buffer;
                logBuffer2.commit(logBuffer2.obtain("LockscreenShadeTransitionController", LogLevel.WARNING, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(2), null));
                lockscreenShadeTransitionController.setPulseHeight(0.0f, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onPostFinishedWakingUp() {
            this.this$0.isWakingToShadeLocked = false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$goToLockedShadeInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C07792 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ Function1 $animationHandler;
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            this.this$0.animationHandlerOnKeyguardDismiss = this.$animationHandler;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$setPulseHeight$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C07811 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        public /* synthetic */ C07811(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setPulseHeight(((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
                    break;
                default:
                    this.this$0.setDragDownAmount$frameworks__base__packages__SystemUI__android_common__SystemUI_core(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }

    public LockscreenShadeTransitionController(StatusBarStateControllerImpl statusBarStateControllerImpl, LSShadeTransitionLogger lSShadeTransitionLogger, KeyguardBypassController keyguardBypassController, NotificationLockscreenUserManager notificationLockscreenUserManager, FalsingCollector falsingCollector, AmbientState ambientState, MediaHierarchyManager mediaHierarchyManager, LockscreenShadeScrimTransitionController lockscreenShadeScrimTransitionController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass19 anonymousClass19, NotificationShadeDepthController notificationShadeDepthController, Context context, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass20 anonymousClass20, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass21 anonymousClass21, ActivityStarter activityStarter, WakefulnessLifecycle wakefulnessLifecycle, ConfigurationController configurationController, FalsingManager falsingManager, DumpManager dumpManager, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass22 anonymousClass22, ShadeRepository shadeRepository, ShadeInteractor shadeInteractor, SplitShadeStateControllerImpl splitShadeStateControllerImpl, dagger.Lazy lazy) {
        this.statusBarStateController = statusBarStateControllerImpl;
        this.logger = lSShadeTransitionLogger;
        this.keyguardBypassController = keyguardBypassController;
        this.lockScreenUserManager = notificationLockscreenUserManager;
        this.falsingCollector = falsingCollector;
        this.ambientState = ambientState;
        this.mediaHierarchyManager = mediaHierarchyManager;
        this.scrimTransitionController = lockscreenShadeScrimTransitionController;
        this.keyguardTransitionControllerFactory = anonymousClass19;
        this.depthController = notificationShadeDepthController;
        this.context = context;
        this.splitShadeOverScrollerFactory = anonymousClass20;
        this.singleShadeOverScrollerFactory = anonymousClass21;
        this.activityStarter = activityStarter;
        this.shadeRepository = shadeRepository;
        this.shadeInteractor = shadeInteractor;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.shadeLockscreenInteractorLazy = lazy;
        DragDownHelper dragDownHelper = new DragDownHelper();
        dragDownHelper.falsingManager = falsingManager;
        dragDownHelper.dragDownCallback = this;
        dragDownHelper.shadeRepository = shadeRepository;
        dragDownHelper.minDragDistance = context.getResources().getDimensionPixelSize(R.dimen.keyguard_drag_down_min_distance);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        dragDownHelper.touchSlop = viewConfiguration.getScaledTouchSlop();
        dragDownHelper.slopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
        VarHandle.storeStoreFence();
        this.touchHelper = dragDownHelper;
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(1);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.splitShadeOverScroller$delegate = LazyKt__LazyJVMKt.lazy(lockscreenShadeTransitionController$$ExternalSyntheticLambda0);
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda02 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(2);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.phoneShadeOverScroller$delegate = LazyKt__LazyJVMKt.lazy(lockscreenShadeTransitionController$$ExternalSyntheticLambda02);
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda03 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(3);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardTransitionController$delegate = LazyKt__LazyJVMKt.lazy(lockscreenShadeTransitionController$$ExternalSyntheticLambda03);
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda04 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(4);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.qsTransitionController = anonymousClass22.create(lockscreenShadeTransitionController$$ExternalSyntheticLambda04);
        this.callbacks = new ArrayList();
        updateResources$6();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        dumpManager.registerDumpable(this);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        wakefulnessLifecycle.mObservers.add(anonymousClass3);
    }

    public final boolean canDragDown$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        if (this.statusBarStateController.mState != 1) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
            if (notificationStackScrollLayoutController == null) {
                notificationStackScrollLayoutController = null;
            }
            if (!notificationStackScrollLayoutController.mDynamicPrivacyController.isInLockedDownShade()) {
                return false;
            }
        }
        QS qs = this.qS;
        return (qs != null ? qs.isFullyCollapsed() : true) || this.useSplitShade;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("LSShadeTransitionController:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("pulseHeight: " + this.pulseHeight);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("useSplitShade: ", this.useSplitShade, indentingPrintWriter);
        indentingPrintWriter.println("dragDownAmount: " + this.dragDownAmount);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("isDragDownAnywhereEnabled: ", isDragDownAnywhereEnabled$frameworks__base__packages__SystemUI__android_common__SystemUI_core(), indentingPrintWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("isFalsingCheckNeeded: ", this.statusBarStateController.mState == 1, indentingPrintWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("isWakingToShadeLocked: ", this.isWakingToShadeLocked, indentingPrintWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("hasPendingHandlerOnKeyguardDismiss: ", this.animationHandlerOnKeyguardDismiss != null, indentingPrintWriter);
    }

    public final void finishPulseAnimation(boolean z) {
        LogBuffer logBuffer = this.logger.buffer;
        if (z) {
            logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(11), null));
        } else {
            logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(13), null));
        }
        if (z) {
            setPulseHeight(0.0f, true);
            return;
        }
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = ((QuickSettingsControllerImpl.LockscreenShadeTransitionCallback) it.next()).this$0;
            quickSettingsControllerImpl.mAnimateNextNotificationBounds = true;
            quickSettingsControllerImpl.mNotificationBoundsAnimationDuration = 448L;
            quickSettingsControllerImpl.mNotificationBoundsAnimationDelay = 0L;
            quickSettingsControllerImpl.mIsPulseExpansionResettingAnimator = true;
        }
        setPulseHeight(0.0f, false);
    }

    public final float getFractionToShade() {
        return this.fractionToShade;
    }

    public final void goToLockedShade(View view, boolean z) {
        LockscreenShadeTransitionController$$ExternalSyntheticLambda1 lockscreenShadeTransitionController$$ExternalSyntheticLambda1;
        boolean z2 = this.statusBarStateController.mState == 1;
        LogBuffer logBuffer = this.logger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(19), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z2;
        logBuffer.commit(logMessageObtain);
        if (z2) {
            if (z || this.useSplitShade) {
                lockscreenShadeTransitionController$$ExternalSyntheticLambda1 = null;
            } else {
                lockscreenShadeTransitionController$$ExternalSyntheticLambda1 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda1();
                lockscreenShadeTransitionController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
            }
            goToLockedShadeInternal(view, lockscreenShadeTransitionController$$ExternalSyntheticLambda1, null);
        }
    }

    public final void goToLockedShadeInternal(View view, Function1 function1, LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1) {
        boolean z;
        C07792 c07792;
        LogBuffer logBuffer = this.logger.buffer;
        if (!((Boolean) ((ShadeInteractorImpl) this.shadeInteractor).isShadeEnabled.$$delegate_0.getValue()).booleanValue()) {
            if (lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 != null) {
                lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1.run();
            }
            logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.WARNING, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(1), null));
            return;
        }
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) this.lockScreenUserManager;
        int userId = notificationLockscreenUserManagerImpl.mCurrentUserId;
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            expandableNotificationRow.setUserExpanded(true, true);
            expandableNotificationRow.mGroupExpansionChanging = true;
            StatusBarNotification sbn = expandableNotificationRow.mEntryAdapter.getSbn();
            if (sbn != null) {
                userId = sbn.getUserId();
            }
        }
        if (notificationLockscreenUserManagerImpl.mShowLockscreenNotifications) {
            this.falsingCollector.getClass();
            z = false;
        } else {
            z = true;
        }
        if (this.keyguardBypassController.getBypassEnabled()) {
            z = false;
        }
        boolean zIsLockscreenPublicMode = notificationLockscreenUserManagerImpl.isLockscreenPublicMode(userId);
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.statusBarStateController;
        if (!zIsLockscreenPublicMode || !z) {
            boolean z2 = function1 != null;
            LogLevel logLevel = LogLevel.INFO;
            LSShadeTransitionLogger$$ExternalSyntheticLambda8 lSShadeTransitionLogger$$ExternalSyntheticLambda8 = new LSShadeTransitionLogger$$ExternalSyntheticLambda8();
            lSShadeTransitionLogger$$ExternalSyntheticLambda8.f$0 = z2;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("LockscreenShadeTransitionController", logLevel, lSShadeTransitionLogger$$ExternalSyntheticLambda8, null);
            ((LogMessageImpl) logMessageObtain).bool1 = z2;
            logBuffer.commit(logMessageObtain);
            if (statusBarStateControllerImpl.mIsDozing) {
                this.isWakingToShadeLocked = true;
            }
            statusBarStateControllerImpl.setState(2, false);
            QS qs = this.qS;
            if (qs != null) {
                qs.setListening(true);
            }
            if (function1 != null) {
                function1.invoke(0L);
                return;
            } else {
                performDefaultGoToFullShadeAnimation(0L);
                return;
            }
        }
        statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide = true;
        if (function1 != null) {
            c07792 = new C07792();
            c07792.this$0 = this;
            c07792.$animationHandler = function1;
            VarHandle.storeStoreFence();
        } else {
            c07792 = null;
        }
        LockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1 lockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1 = new LockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1();
        lockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1.this$0 = this;
        lockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1.$cancelAction = lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1;
        VarHandle.storeStoreFence();
        logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(18), null));
        CentralSurfacesImpl centralSurfacesImpl = this.centralSurfaces;
        if (centralSurfacesImpl == null) {
            centralSurfacesImpl = null;
        }
        int i = centralSurfacesImpl.mState;
        if ((i == 1 || i == 2) && !centralSurfacesImpl.mKeyguardViewMediator.mHiding) {
            centralSurfacesImpl.mStatusBarKeyguardViewManager.dismissWithAction(c07792, lockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1, false, null);
        } else {
            lockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1.run();
        }
    }

    public final boolean isDragDownAnywhereEnabled$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        if (this.statusBarStateController.mState != 1 || this.keyguardBypassController.getBypassEnabled()) {
            return false;
        }
        QS qs = this.qS;
        return (qs != null ? qs.isFullyCollapsed() : true) || this.useSplitShade;
    }

    public final boolean isDragDownEnabledForView$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ExpandableView expandableView) {
        EntryAdapter entryAdapter;
        StateFlowImpl stateFlowImplIsSensitive;
        if (isDragDownAnywhereEnabled$frameworks__base__packages__SystemUI__android_common__SystemUI_core()) {
            return true;
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        if (!notificationStackScrollLayoutController.mDynamicPrivacyController.isInLockedDownShade()) {
            return false;
        }
        if (expandableView == null) {
            return true;
        }
        if (!(expandableView instanceof ExpandableNotificationRow) || (entryAdapter = ((ExpandableNotificationRow) expandableView).mEntryAdapter) == null || (stateFlowImplIsSensitive = entryAdapter.isSensitive()) == null) {
            return false;
        }
        return Intrinsics.areEqual(stateFlowImplIsSensitive.getValue(), Boolean.TRUE);
    }

    public final void performDefaultGoToFullShadeAnimation(long j) {
        LogBuffer logBuffer = this.logger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.DEBUG, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(14), null);
        ((LogMessageImpl) logMessageObtain).long1 = j;
        logBuffer.commit(logMessageObtain);
        ((ShadeLockscreenInteractor) this.shadeLockscreenInteractorLazy.get()).transitionToExpandedShade(j);
        this.forceApplyAmount = true;
        setDragDownAmount$frameworks__base__packages__SystemUI__android_common__SystemUI_core(1.0f);
        float f = this.fullTransitionDistanceByTap;
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(0);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setDragDownAmountAnimated(f, j, lockscreenShadeTransitionController$$ExternalSyntheticLambda0);
    }

    public final void setDragDownAmount$frameworks__base__packages__SystemUI__android_common__SystemUI_core(float f) {
        if (this.dragDownAmount != f || this.forceApplyAmount) {
            this.dragDownAmount = f;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
            if (notificationStackScrollLayoutController == null) {
                notificationStackScrollLayoutController = null;
            }
            if (!notificationStackScrollLayoutController.mDynamicPrivacyController.isInLockedDownShade() || this.dragDownAmount == 0.0f || this.forceApplyAmount) {
                float fSaturate = MathUtils.saturate(this.dragDownAmount / this.notificationShelfTransitionDistance);
                this.fractionToShade = fSaturate;
                ClockEventController$$ExternalSyntheticOutline0.m(fSaturate, ((ShadeRepositoryImpl) this.shadeRepository)._lockscreenShadeExpansion, (Object) null);
                NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.nsslController;
                NotificationStackScrollLayoutController notificationStackScrollLayoutController3 = notificationStackScrollLayoutController2 != null ? notificationStackScrollLayoutController2 : null;
                float f2 = this.fractionToShade;
                NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController3.mView;
                notificationStackScrollLayout.mAmbientState.mFractionToShade = f2;
                notificationStackScrollLayout.updateContentHeight();
                notificationStackScrollLayout.requestChildrenUpdate();
                LockscreenShadeQsTransitionController lockscreenShadeQsTransitionController = this.qsTransitionController;
                if (f != lockscreenShadeQsTransitionController.dragDownAmount) {
                    lockscreenShadeQsTransitionController.dragDownAmount = f;
                    float f3 = f - lockscreenShadeQsTransitionController.qsTransitionStartDelay;
                    lockscreenShadeQsTransitionController.qsDragDownAmount = f3;
                    lockscreenShadeQsTransitionController.qsTransitionFraction = MathUtils.saturate(f3 / lockscreenShadeQsTransitionController.qsTransitionDistance);
                    lockscreenShadeQsTransitionController.qsSquishTransitionFraction = MathUtils.lerp(lockscreenShadeQsTransitionController.qsSquishStartFraction, 1.0f, MathUtils.saturate(lockscreenShadeQsTransitionController.qsDragDownAmount / lockscreenShadeQsTransitionController.qsSquishTransitionDistance));
                    lockscreenShadeQsTransitionController.isTransitioningToFullShade = f > 0.0f;
                    QS qs = (QS) lockscreenShadeQsTransitionController.qsProvider.invoke();
                    if (qs != null) {
                        qs.setTransitionToFullShadeProgress(lockscreenShadeQsTransitionController.isTransitioningToFullShade, lockscreenShadeQsTransitionController.qsTransitionFraction, lockscreenShadeQsTransitionController.qsSquishTransitionFraction);
                    }
                }
                Iterator it = this.callbacks.iterator();
                while (it.hasNext()) {
                    ((QuickSettingsControllerImpl.LockscreenShadeTransitionCallback) it.next()).setTransitionToFullShadeAmount(this.dragDownAmount, 0L, false);
                }
                this.mediaHierarchyManager.setTransitionToFullShadeAmount(this.dragDownAmount);
                LockscreenShadeScrimTransitionController lockscreenShadeScrimTransitionController = this.scrimTransitionController;
                if (f != lockscreenShadeScrimTransitionController.dragDownAmount) {
                    lockscreenShadeScrimTransitionController.dragDownAmount = f;
                    lockscreenShadeScrimTransitionController.scrimProgress = MathUtils.saturate(f / lockscreenShadeScrimTransitionController.scrimTransitionDistance);
                    float f4 = f - lockscreenShadeScrimTransitionController.notificationsScrimTransitionDelay;
                    lockscreenShadeScrimTransitionController.notificationsScrimDragAmount = f4;
                    lockscreenShadeScrimTransitionController.notificationsScrimProgress = MathUtils.saturate(f4 / lockscreenShadeScrimTransitionController.notificationsScrimTransitionDistance);
                    ScrimController scrimController = (ScrimController) lockscreenShadeScrimTransitionController.scrimController.get();
                    float f5 = lockscreenShadeScrimTransitionController.scrimProgress;
                    float f6 = lockscreenShadeScrimTransitionController.notificationsScrimProgress;
                    if (f5 != scrimController.mTransitionToFullShadeProgress || f6 != scrimController.mTransitionToLockScreenFullShadeNotificationsProgress) {
                        scrimController.mTransitionToFullShadeProgress = f5;
                        scrimController.mTransitionToLockScreenFullShadeNotificationsProgress = f6;
                        boolean z = f5 > 0.0f || f6 > 0.0f;
                        if (z != scrimController.mTransitioningToFullShade) {
                            scrimController.mTransitioningToFullShade = z;
                        }
                        scrimController.applyAndDispatchState();
                    }
                }
                transitionToShadeAmountCommon(this.dragDownAmount);
                LockscreenShadeKeyguardTransitionController lockscreenShadeKeyguardTransitionController = (LockscreenShadeKeyguardTransitionController) this.keyguardTransitionController$delegate.getValue();
                if (f != lockscreenShadeKeyguardTransitionController.dragDownAmount) {
                    lockscreenShadeKeyguardTransitionController.dragDownAmount = f;
                    float fSaturate2 = MathUtils.saturate(f / lockscreenShadeKeyguardTransitionController.alphaTransitionDistance);
                    lockscreenShadeKeyguardTransitionController.alphaProgress = fSaturate2;
                    float f7 = 1.0f - fSaturate2;
                    lockscreenShadeKeyguardTransitionController.alpha = f7;
                    if (!lockscreenShadeKeyguardTransitionController.useSplitShade) {
                        f7 = -1.0f;
                    }
                    lockscreenShadeKeyguardTransitionController.statusBarAlpha = f7;
                    lockscreenShadeKeyguardTransitionController.shadeLockscreenInteractor.setKeyguardStatusBarAlpha(f7);
                }
                (this.useSplitShade ? (SplitShadeLockScreenOverScroller) this.splitShadeOverScroller$delegate.getValue() : (SingleShadeLockScreenOverScroller) this.phoneShadeOverScroller$delegate.getValue()).setExpansionDragDownAmount(this.dragDownAmount);
            }
        }
    }

    public final void setDragDownAmountAnimated(float f, long j, final LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0) {
        LogBuffer logBuffer = this.logger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.DEBUG, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(6), null);
        ((LogMessageImpl) logMessageObtain).double1 = f;
        logBuffer.commit(logMessageObtain);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.dragDownAmount, f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfFloat.setDuration(375L);
        C07811 c07811 = new C07811(1);
        c07811.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(c07811);
        if (j > 0) {
            valueAnimatorOfFloat.setStartDelay(j);
        }
        if (lockscreenShadeTransitionController$$ExternalSyntheticLambda0 != null) {
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.LockscreenShadeTransitionController.setDragDownAmountAnimated.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    lockscreenShadeTransitionController$$ExternalSyntheticLambda0.invoke();
                }
            });
        }
        valueAnimatorOfFloat.start();
        this.dragDownAnimator = valueAnimatorOfFloat;
    }

    public final void setPulseHeight(float f, boolean z) {
        if (!z) {
            this.pulseHeight = f;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
            if (notificationStackScrollLayoutController == null) {
                notificationStackScrollLayoutController = null;
            }
            ((ShadeLockscreenInteractor) this.shadeLockscreenInteractorLazy.get()).setOverStretchAmount(notificationStackScrollLayoutController.mView.setPulseHeight(f));
            if (!this.keyguardBypassController.getBypassEnabled()) {
                f = 0.0f;
            }
            transitionToShadeAmountCommon(f);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.pulseHeight, f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfFloat.setDuration(375L);
        C07811 c07811 = new C07811(0);
        c07811.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(c07811);
        valueAnimatorOfFloat.start();
        this.pulseHeightAnimator = valueAnimatorOfFloat;
    }

    public final void transitionToShadeAmountCommon(float f) {
        int i = this.depthControllerTransitionDistance;
        NotificationShadeDepthController notificationShadeDepthController = this.depthController;
        if (i != 0) {
            float fSaturate = MathUtils.saturate(f / i);
            if (notificationShadeDepthController.transitionToFullShadeProgress != fSaturate) {
                notificationShadeDepthController.transitionToFullShadeProgress = fSaturate;
                notificationShadeDepthController.scheduleUpdate();
            }
        } else if (notificationShadeDepthController.transitionToFullShadeProgress != 0.0f) {
            notificationShadeDepthController.transitionToFullShadeProgress = 0.0f;
            notificationShadeDepthController.scheduleUpdate();
        }
        ClockEventController$$ExternalSyntheticOutline0.m(MathUtils.saturate(f / this.udfpsTransitionDistance), ((ShadeRepositoryImpl) this.shadeRepository)._udfpsTransitionToFullShadeProgress, (Object) null);
        float fSaturate2 = MathUtils.saturate(f / this.statusBarTransitionDistance);
        CentralSurfacesImpl centralSurfacesImpl = this.centralSurfaces;
        (centralSurfacesImpl != null ? centralSurfacesImpl : null).mTransitionToFullShadeProgress = fSaturate2;
    }

    public final void updateResources$6() {
        this.fullTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_full_transition_distance);
        this.fullTransitionDistanceByTap = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_transition_by_tap_distance);
        this.notificationShelfTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_notif_shelf_transition_distance);
        this.depthControllerTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_depth_controller_transition_distance);
        this.udfpsTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_udfps_keyguard_transition_distance);
        this.statusBarTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_status_bar_transition_distance);
        this.useSplitShade = this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources());
    }

    public static /* synthetic */ void getDragDownAnimator$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getPulseHeightAnimator$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
