package com.android.systemui.biometrics.ui.binder;

import android.graphics.Rect;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Guideline;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.ui.BiometricPromptLayoutState;
import com.android.systemui.biometrics.ui.PromptPosition;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricViewSizeBinder$bind$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ AccessibilityManager $accessibilityManager;
    final /* synthetic */ ConstraintSet $baseConstraintSet;
    final /* synthetic */ Ref$ObjectRef $currentPosition;
    final /* synthetic */ Ref$ObjectRef $currentSize;
    final /* synthetic */ Ref$ObjectRef $currentView;
    final /* synthetic */ ConstraintSet $flipConstraintSet;
    final /* synthetic */ View $iconHolderView;
    final /* synthetic */ ConstraintSet $largeConstraintSet;
    final /* synthetic */ Guideline $leftGuideline;
    final /* synthetic */ ConstraintSet $mediumConstraintSet;
    final /* synthetic */ Guideline $midGuideline;
    final /* synthetic */ View $panelView;
    final /* synthetic */ Ref$ObjectRef $previousLayoutState;
    final /* synthetic */ float $pxToDp;
    final /* synthetic */ Guideline $rightGuideline;
    final /* synthetic */ ConstraintSet $smallConstraintSet;
    final /* synthetic */ Guideline $topGuideline;
    final /* synthetic */ View $view;
    final /* synthetic */ PromptViewModel $viewModel;
    final /* synthetic */ List $viewsToHideWhenSmall;
    final /* synthetic */ WindowManager $windowManager;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinder$bind$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConstraintSet $baseConstraintSet;
        final /* synthetic */ Ref$ObjectRef $currentPosition;
        final /* synthetic */ Ref$ObjectRef $currentView;
        final /* synthetic */ View $panelView;
        final /* synthetic */ Ref$ObjectRef $previousLayoutState;
        final /* synthetic */ View $view;
        final /* synthetic */ PromptViewModel $viewModel;
        final /* synthetic */ List $viewsToHideWhenSmall;
        final /* synthetic */ WindowManager $windowManager;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00531 implements FlowCollector {
            public /* synthetic */ ConstraintSet $baseConstraintSet;
            public /* synthetic */ Ref$ObjectRef $currentPosition;
            public /* synthetic */ Ref$ObjectRef $currentView;
            public /* synthetic */ View $panelView;
            public /* synthetic */ Ref$ObjectRef $previousLayoutState;
            public /* synthetic */ View $view;
            public /* synthetic */ List $viewsToHideWhenSmall;
            public /* synthetic */ WindowManager $windowManager;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i;
                int width;
                BiometricPromptLayoutState biometricPromptLayoutState = (BiometricPromptLayoutState) obj;
                Ref$ObjectRef ref$ObjectRef = this.$previousLayoutState;
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(this.$baseConstraintSet);
                int i2 = this.$windowManager.getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars()).bottom;
                Rect rect = biometricPromptLayoutState.guidelineBounds;
                PromptPosition promptPosition = biometricPromptLayoutState.position;
                Pair pair = biometricPromptLayoutState.iconSize;
                BiometricPromptView biometricPromptView = biometricPromptLayoutState.activeView;
                PromptSize promptSize = biometricPromptLayoutState.size;
                View view = this.$view;
                constraintSet.setGuidelineEnd(R.id.bottomGuideline, i2);
                int i3 = rect.left;
                if (i3 >= 0) {
                    constraintSet.setGuidelineBegin(R.id.leftGuideline, i3);
                } else if (i3 < 0) {
                    constraintSet.setGuidelineEnd(R.id.leftGuideline, Math.abs(i3));
                }
                int i4 = rect.right;
                if (i4 >= 0) {
                    constraintSet.setGuidelineEnd(R.id.rightGuideline, i4);
                } else if (i4 < 0) {
                    constraintSet.setGuidelineBegin(R.id.rightGuideline, Math.abs(i4));
                }
                int i5 = rect.top;
                if (i5 >= 0) {
                    constraintSet.setGuidelineBegin(R.id.topGuideline, i5);
                } else if (i5 < 0) {
                    constraintSet.setGuidelineEnd(R.id.topGuideline, Math.abs(i5));
                }
                if (view.findViewById(R.id.midGuideline) != null) {
                    int i6 = rect.left;
                    if (i6 >= 0) {
                        width = Math.abs(i6);
                        i = 2;
                    } else {
                        i = 2;
                        width = ((ConstraintLayout) view).getWidth() - Math.abs(rect.left);
                    }
                    int i7 = rect.right;
                    constraintSet.setGuidelineBegin(R.id.midGuideline, (width + (i7 >= 0 ? ((ConstraintLayout) view).getWidth() - Math.abs(rect.right) : Math.abs(i7))) / 2);
                } else {
                    i = 2;
                }
                boolean zIsSmall = PromptSizeKt.isSmall(promptSize);
                boolean z = biometricPromptView == BiometricPromptView.CREDENTIAL;
                boolean z2 = biometricPromptView == BiometricPromptView.FALLBACK;
                boolean z3 = biometricPromptView == BiometricPromptView.BIOMETRIC;
                for (View view2 : this.$viewsToHideWhenSmall) {
                    view2.setVisibility((zIsSmall || ((view2 instanceof TextView) && StringsKt.isBlank(((TextView) view2).getText())) || ((view2 instanceof ImageView) && ((ImageView) view2).getDrawable() == null)) ? 8 : 0);
                }
                if (z) {
                    constraintSet.constrainMaxWidth(R.id.panel, 0);
                    constraintSet.setGuidelineBegin(R.id.leftGuideline, 0);
                    constraintSet.setGuidelineBegin(R.id.topGuideline, 0);
                    constraintSet.setGuidelineEnd(R.id.rightGuideline, 0);
                }
                if (z2) {
                    constraintSet.constrainMaxWidth(R.id.panel, ((ConstraintLayout) this.$view).getResources().getDimensionPixelSize(R.dimen.biometric_prompt_panel_max_width));
                }
                constraintSet.setVisibility(R.id.credential_view, z ? 0 : 8);
                constraintSet.setVisibility(R.id.fallback_view, z2 ? 0 : 8);
                constraintSet.setVisibility(R.id.auth_screen, z3 ? 0 : 8);
                constraintSet.setVisibility(R.id.biometric_icon, (!z3 || biometricPromptLayoutState.hideSensorIcon) ? 8 : 0);
                constraintSet.constrainWidth(R.id.biometric_icon, ((Number) pair.getFirst()).intValue());
                constraintSet.constrainHeight(R.id.biometric_icon, ((Number) pair.getSecond()).intValue());
                Rect rect2 = biometricPromptLayoutState.iconPosition;
                int i8 = i;
                BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, 1, rect2.left, i8);
                BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, i8, rect2.right, 1);
                BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, 3, rect2.top, 4);
                BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, 4, rect2.bottom, 3);
                if (promptPosition != null && promptPosition == PromptPosition.Left) {
                    constraintSet.clear(R.id.scrollView, 1);
                    constraintSet.clear(R.id.scrollView, 2);
                    constraintSet.connect(R.id.scrollView, 1, R.id.midGuideline, 1);
                    constraintSet.connect(R.id.scrollView, 2, R.id.rightGuideline, 2);
                }
                Object obj2 = ref$ObjectRef.element;
                if (obj2 != null && !obj2.equals(biometricPromptLayoutState)) {
                    Object obj3 = ref$ObjectRef.element;
                    obj3.getClass();
                    TransitionManager.beginDelayedTransition((ViewGroup) this.$view, new AutoTransition().setDuration((PromptSizeKt.isMedium(((BiometricPromptLayoutState) obj3).size) && promptSize != null && promptSize == PromptSize.LARGE) ? 450 : 150));
                }
                constraintSet.applyTo((ConstraintLayout) this.$view);
                ref$ObjectRef.element = biometricPromptLayoutState;
                this.$currentPosition.element = promptPosition;
                this.$currentView.element = biometricPromptView;
                this.$panelView.invalidateOutline();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PromptViewModel promptViewModel, ConstraintSet constraintSet, WindowManager windowManager, List list, View view, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, View view2, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = promptViewModel;
            this.$baseConstraintSet = constraintSet;
            this.$windowManager = windowManager;
            this.$viewsToHideWhenSmall = list;
            this.$view = view;
            this.$previousLayoutState = ref$ObjectRef;
            this.$currentPosition = ref$ObjectRef2;
            this.$currentView = ref$ObjectRef3;
            this.$panelView = view2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$viewModel, this.$baseConstraintSet, this.$windowManager, this.$viewsToHideWhenSmall, this.$view, this.$previousLayoutState, this.$currentPosition, this.$currentView, this.$panelView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$viewModel.layoutState;
                ConstraintSet constraintSet = this.$baseConstraintSet;
                WindowManager windowManager = this.$windowManager;
                List list = this.$viewsToHideWhenSmall;
                View view = this.$view;
                Ref$ObjectRef ref$ObjectRef = this.$previousLayoutState;
                Ref$ObjectRef ref$ObjectRef2 = this.$currentPosition;
                Ref$ObjectRef ref$ObjectRef3 = this.$currentView;
                View view2 = this.$panelView;
                C00531 c00531 = new C00531();
                c00531.$baseConstraintSet = constraintSet;
                c00531.$windowManager = windowManager;
                c00531.$viewsToHideWhenSmall = list;
                c00531.$view = view;
                c00531.$previousLayoutState = ref$ObjectRef;
                c00531.$currentPosition = ref$ObjectRef2;
                c00531.$currentView = ref$ObjectRef3;
                c00531.$panelView = view2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c00531, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricViewSizeBinder$bind$2(PromptViewModel promptViewModel, ConstraintSet constraintSet, WindowManager windowManager, List list, View view, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, View view2, View view3, ConstraintSet constraintSet2, ConstraintSet constraintSet3, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, ConstraintSet constraintSet4, ConstraintSet constraintSet5, float f, Ref$ObjectRef ref$ObjectRef4, AccessibilityManager accessibilityManager, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = promptViewModel;
        this.$baseConstraintSet = constraintSet;
        this.$windowManager = windowManager;
        this.$viewsToHideWhenSmall = list;
        this.$view = view;
        this.$previousLayoutState = ref$ObjectRef;
        this.$currentPosition = ref$ObjectRef2;
        this.$currentView = ref$ObjectRef3;
        this.$panelView = view2;
        this.$iconHolderView = view3;
        this.$mediumConstraintSet = constraintSet2;
        this.$smallConstraintSet = constraintSet3;
        this.$leftGuideline = guideline;
        this.$rightGuideline = guideline2;
        this.$topGuideline = guideline3;
        this.$midGuideline = guideline4;
        this.$largeConstraintSet = constraintSet4;
        this.$flipConstraintSet = constraintSet5;
        this.$pxToDp = f;
        this.$currentSize = ref$ObjectRef4;
        this.$accessibilityManager = accessibilityManager;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricViewSizeBinder$bind$2 biometricViewSizeBinder$bind$2 = new BiometricViewSizeBinder$bind$2(this.$viewModel, this.$baseConstraintSet, this.$windowManager, this.$viewsToHideWhenSmall, this.$view, this.$previousLayoutState, this.$currentPosition, this.$currentView, this.$panelView, this.$iconHolderView, this.$mediumConstraintSet, this.$smallConstraintSet, this.$leftGuideline, this.$rightGuideline, this.$topGuideline, this.$midGuideline, this.$largeConstraintSet, this.$flipConstraintSet, this.$pxToDp, this.$currentSize, this.$accessibilityManager, (Continuation) obj3);
        biometricViewSizeBinder$bind$2.L$0 = (LifecycleOwner) obj;
        Unit unit = Unit.INSTANCE;
        biometricViewSizeBinder$bind$2.invokeSuspend(unit);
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
        CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass1(this.$viewModel, this.$baseConstraintSet, this.$windowManager, this.$viewsToHideWhenSmall, this.$view, this.$previousLayoutState, this.$currentPosition, this.$currentView, this.$panelView, null), 7);
        return Unit.INSTANCE;
    }
}
