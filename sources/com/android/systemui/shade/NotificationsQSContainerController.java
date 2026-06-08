package com.android.systemui.shade;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.shade.ShadeHeaderController.CustomizerAnimationListener;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsQSContainerController extends ViewController implements QSContainerController {
    public int bottomCutoutInsets;
    public int bottomStableInsets;
    public final DelayableExecutor delayableExecutor;
    public final NotificationsQSContainerController$delayedInsetSetter$1 delayedInsetSetter;
    public int footerActionsOffset;
    public final FragmentService fragmentService;
    public boolean isGestureNavigation;
    public boolean isQSCustomizerAnimating;
    public boolean isQSCustomizing;
    public boolean isQSDetailShowing;
    public final Lazy largeScreenHeaderHelperLazy;
    public boolean largeScreenShadeHeaderActive;
    public int largeScreenShadeHeaderHeight;
    public final LauncherProxyService launcherProxyService;
    public final NavigationModeController navigationModeController;
    public final NotificationStackScrollLayoutController notificationStackScrollLayoutController;
    public int notificationsBottomMargin;
    public int panelMarginHorizontal;
    public int scrimShadeBottomMargin;
    public final ShadeHeaderController shadeHeaderController;
    public int shadeHeaderHeight;
    public final ShadeInteractor shadeInteractor;
    public boolean splitShadeEnabled;
    public final SplitShadeStateControllerImpl splitShadeStateController;
    public final NotificationsQSContainerController$taskbarVisibilityListener$1 taskbarVisibilityListener;
    public boolean taskbarVisible;
    public int topMargin;

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationsQSContainerController$onInit$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.shade.NotificationsQSContainerController$onInit$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03251 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsQSContainerController this$0;

            /* JADX INFO: renamed from: com.android.systemui.shade.NotificationsQSContainerController$onInit$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03261 implements FlowCollector {
                public /* synthetic */ NotificationsQSContainerController this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((Boolean) obj).booleanValue();
                    ((NotificationsQuickSettingsContainer) this.this$0.mView).invalidate();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03251(NotificationsQSContainerController notificationsQSContainerController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsQSContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03251(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C03251) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsQsExpanded = ((ShadeInteractorImpl) this.this$0.shadeInteractor).baseShadeInteractor.isQsExpanded();
                    NotificationsQSContainerController notificationsQSContainerController = this.this$0;
                    C03261 c03261 = new C03261();
                    c03261.this$0 = notificationsQSContainerController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (stateFlowIsQsExpanded.collect(c03261, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = NotificationsQSContainerController.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C03251(NotificationsQSContainerController.this, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationsQSContainerController$onViewAttached$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C07641 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationsQSContainerController this$0;

        public /* synthetic */ C07641(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ((QS) obj).setContainerController(this.this$0);
                    break;
                default:
                    this.this$0.updateResources();
                    break;
            }
        }
    }

    public NotificationsQSContainerController(NotificationsQuickSettingsContainer notificationsQuickSettingsContainer, NavigationModeController navigationModeController, LauncherProxyService launcherProxyService, ShadeHeaderController shadeHeaderController, ShadeInteractor shadeInteractor, FragmentService fragmentService, DelayableExecutor delayableExecutor, NotificationStackScrollLayoutController notificationStackScrollLayoutController, SplitShadeStateControllerImpl splitShadeStateControllerImpl, Lazy lazy) {
        super(notificationsQuickSettingsContainer);
        this.navigationModeController = navigationModeController;
        this.launcherProxyService = launcherProxyService;
        this.shadeHeaderController = shadeHeaderController;
        this.shadeInteractor = shadeInteractor;
        this.fragmentService = fragmentService;
        this.delayableExecutor = delayableExecutor;
        this.notificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.largeScreenHeaderHelperLazy = lazy;
        this.isGestureNavigation = true;
        NotificationsQSContainerController$taskbarVisibilityListener$1 notificationsQSContainerController$taskbarVisibilityListener$1 = new NotificationsQSContainerController$taskbarVisibilityListener$1();
        notificationsQSContainerController$taskbarVisibilityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.taskbarVisibilityListener = notificationsQSContainerController$taskbarVisibilityListener$1;
        NotificationsQSContainerController$delayedInsetSetter$1 notificationsQSContainerController$delayedInsetSetter$1 = new NotificationsQSContainerController$delayedInsetSetter$1();
        notificationsQSContainerController$delayedInsetSetter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.delayedInsetSetter = notificationsQSContainerController$delayedInsetSetter$1;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass1(null), 3);
        NotificationsQSContainerController$onInit$currentMode$1 notificationsQSContainerController$onInit$currentMode$1 = new NotificationsQSContainerController$onInit$currentMode$1();
        notificationsQSContainerController$onInit$currentMode$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isGestureNavigation = QuickStepContract.isGesturalMode(this.navigationModeController.addListener(notificationsQSContainerController$onInit$currentMode$1));
        ((NotificationsQuickSettingsContainer) this.mView).mStackScroller = this.notificationStackScrollLayoutController.mView;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        updateResources();
        this.launcherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) this.taskbarVisibilityListener);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer.mInsetsChangedListener = this.delayedInsetSetter;
        C07641 c07641 = new C07641(0);
        c07641.this$0 = this;
        VarHandle.storeStoreFence();
        notificationsQuickSettingsContainer.mQSFragmentAttachedListener = c07641;
        QS qs = notificationsQuickSettingsContainer.mQs;
        if (qs != null) {
            c07641.accept(qs);
        }
        View view = this.mView;
        C07641 c076412 = new C07641(1);
        c076412.this$0 = this;
        VarHandle.storeStoreFence();
        ((NotificationsQuickSettingsContainer) view).mConfigurationChangedListener = c076412;
        this.fragmentService.getFragmentHostManager(view).addTagListener(QS.TAG, (FragmentHostManager.FragmentListener) this.mView);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.launcherProxyService.removeCallback((LauncherProxyService.LauncherProxyListener) this.taskbarVisibilityListener);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer.getClass();
        notificationsQuickSettingsContainer.mInsetsChangedListener = new NotificationsQuickSettingsContainer$$ExternalSyntheticLambda0(0);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer2 = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer2.getClass();
        notificationsQuickSettingsContainer2.mQSFragmentAttachedListener = new NotificationsQuickSettingsContainer$$ExternalSyntheticLambda0(1);
        View view = this.mView;
        ((NotificationsQuickSettingsContainer) view).mConfigurationChangedListener = null;
        FragmentHostManager fragmentHostManager = this.fragmentService.getFragmentHostManager(view);
        FragmentHostManager.FragmentListener fragmentListener = (FragmentHostManager.FragmentListener) this.mView;
        ArrayList arrayList = (ArrayList) fragmentHostManager.mListeners.get(QS.TAG);
        if (arrayList != null && arrayList.remove(fragmentListener) && arrayList.size() == 0) {
            fragmentHostManager.mListeners.remove(QS.TAG);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSContainerController
    public final void setCustomizerAnimating(boolean z) {
        if (this.isQSCustomizerAnimating != z) {
            this.isQSCustomizerAnimating = z;
            ((NotificationsQuickSettingsContainer) this.mView).invalidate();
        }
    }

    @Override // com.android.systemui.plugins.qs.QSContainerController
    public final void setCustomizerShowing(boolean z, long j) {
        if (z != this.isQSCustomizing) {
            this.isQSCustomizing = z;
            ShadeHeaderController shadeHeaderController = this.shadeHeaderController;
            shadeHeaderController.header.animate().setDuration(j).alpha(z ? 0.0f : 1.0f).setInterpolator(z ? Interpolators.ALPHA_OUT : Interpolators.ALPHA_IN).setListener(shadeHeaderController.new CustomizerAnimationListener(z)).start();
            updateBottomSpacing();
        }
    }

    @Override // com.android.systemui.plugins.qs.QSContainerController
    public final void setDetailShowing(boolean z) {
        this.isQSDetailShowing = z;
        updateBottomSpacing();
    }

    public final void updateBottomSpacing() {
        int i;
        int i2;
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer;
        View view;
        boolean z = this.splitShadeEnabled;
        if (!z && (this.isQSCustomizing || this.isQSDetailShowing)) {
            i2 = 0;
            i = 0;
        } else if (this.isGestureNavigation) {
            i2 = this.bottomCutoutInsets;
            i = this.notificationsBottomMargin;
        } else if (this.taskbarVisible) {
            i2 = this.bottomStableInsets;
            i = this.notificationsBottomMargin;
        } else {
            i = this.notificationsBottomMargin + this.bottomStableInsets;
            i2 = 0;
        }
        int i3 = !this.isQSDetailShowing ? z ? (i - this.scrimShadeBottomMargin) - this.footerActionsOffset : this.bottomStableInsets : 0;
        ((NotificationsQuickSettingsContainer) this.mView).setPadding(0, 0, 0, i2);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer2 = (NotificationsQuickSettingsContainer) this.mView;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) notificationsQuickSettingsContainer2.mStackScroller.getLayoutParams();
        marginLayoutParams.bottomMargin = i;
        notificationsQuickSettingsContainer2.mStackScroller.setLayoutParams(marginLayoutParams);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer3 = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer3.mLastQSPaddingBottom = i3;
        QS qs = notificationsQuickSettingsContainer3.mQs;
        if (qs != null) {
            qs.setQSContentPaddingBottom(i3);
        }
        if (this.isQSCustomizing || (view = (notificationsQuickSettingsContainer = (NotificationsQuickSettingsContainer) this.mView).mQsFrame) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams2.bottomMargin = -i2;
        notificationsQuickSettingsContainer.mQsFrame.setLayoutParams(marginLayoutParams2);
    }

    public final void updateResources() {
        boolean zShouldUseSplitNotificationShade = this.splitShadeStateController.shouldUseSplitNotificationShade(this.mView.getResources());
        boolean z = zShouldUseSplitNotificationShade != this.splitShadeEnabled;
        this.splitShadeEnabled = zShouldUseSplitNotificationShade;
        this.largeScreenShadeHeaderActive = this.mView.getResources().getBoolean(R.bool.config_use_large_screen_shade_header);
        this.notificationsBottomMargin = this.mView.getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_bottom);
        this.largeScreenShadeHeaderHeight = ((LargeScreenHeaderHelper) this.largeScreenHeaderHelperLazy.get()).getLargeScreenHeaderHeight();
        int dimensionPixelSize = this.mView.getResources().getDimensionPixelSize(R.dimen.qs_header_height);
        int dimensionPixelSize2 = this.mView.getResources().getDimensionPixelSize(R.dimen.new_qs_header_non_clickable_element_height) + (this.mView.getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_min_height) * 2);
        if (dimensionPixelSize2 >= dimensionPixelSize) {
            dimensionPixelSize = dimensionPixelSize2;
        }
        this.shadeHeaderHeight = dimensionPixelSize;
        this.panelMarginHorizontal = this.mView.getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_horizontal);
        this.topMargin = this.largeScreenShadeHeaderActive ? this.largeScreenShadeHeaderHeight : this.mView.getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_top);
        ViewGroup viewGroup = (ViewGroup) this.mView;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getId() == -1) {
                childAt.setId(View.generateViewId());
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone((ConstraintLayout) this.mView);
        constraintSet.connect(R.id.qs_frame, 7, this.splitShadeEnabled ? R.id.qs_edge_guideline : 0, 7);
        constraintSet.setMargin(R.id.qs_frame, 6, this.splitShadeEnabled ? 0 : this.panelMarginHorizontal);
        constraintSet.setMargin(R.id.qs_frame, 7, this.splitShadeEnabled ? 0 : this.panelMarginHorizontal);
        constraintSet.setMargin(R.id.qs_frame, 3, this.topMargin);
        if (this.largeScreenShadeHeaderActive) {
            constraintSet.constrainHeight(R.id.split_shade_status_bar, this.largeScreenShadeHeaderHeight);
        } else {
            constraintSet.constrainHeight(R.id.split_shade_status_bar, this.shadeHeaderHeight);
        }
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer.getClass();
        constraintSet.applyTo(notificationsQuickSettingsContainer);
        NotificationsQSContainerController$updateResources$scrimMarginChanged$1 notificationsQSContainerController$updateResources$scrimMarginChanged$1 = new NotificationsQSContainerController$updateResources$scrimMarginChanged$1(this, NotificationsQSContainerController.class, "scrimShadeBottomMargin", "getScrimShadeBottomMargin()I", 0);
        int dimensionPixelSize3 = this.mView.getResources().getDimensionPixelSize(R.dimen.split_shade_notifications_scrim_margin_bottom);
        int iIntValue = ((Number) notificationsQSContainerController$updateResources$scrimMarginChanged$1.get()).intValue();
        notificationsQSContainerController$updateResources$scrimMarginChanged$1.set(Integer.valueOf(dimensionPixelSize3));
        boolean z2 = iIntValue != dimensionPixelSize3;
        NotificationsQSContainerController$updateResources$footerOffsetChanged$1 notificationsQSContainerController$updateResources$footerOffsetChanged$1 = new NotificationsQSContainerController$updateResources$footerOffsetChanged$1(this, NotificationsQSContainerController.class, "footerActionsOffset", "getFooterActionsOffset()I", 0);
        int dimensionPixelSize4 = this.mView.getResources().getDimensionPixelSize(R.dimen.qs_footer_actions_bottom_padding) + this.mView.getResources().getDimensionPixelSize(R.dimen.qs_footer_action_inset);
        int iIntValue2 = ((Number) notificationsQSContainerController$updateResources$footerOffsetChanged$1.get()).intValue();
        notificationsQSContainerController$updateResources$footerOffsetChanged$1.set(Integer.valueOf(dimensionPixelSize4));
        boolean z3 = z2 || (iIntValue2 != dimensionPixelSize4);
        if (z || z3) {
            updateBottomSpacing();
        }
    }
}
