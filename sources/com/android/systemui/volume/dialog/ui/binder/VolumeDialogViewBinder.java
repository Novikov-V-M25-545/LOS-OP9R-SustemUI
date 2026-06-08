package com.android.systemui.volume.dialog.ui.binder;

import android.app.Dialog;
import android.graphics.Insets;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.compose.ui.util.MathHelpersKt;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.common.ui.view.ViewExtKt$onTouchListener$1;
import com.android.systemui.util.kotlin.DisposableHandleExtKt;
import com.android.systemui.util.view.ViewTreeObserverExtKt;
import com.android.systemui.volume.dialog.captions.ui.viewmodel.VolumeDialogCaptionsButtonViewModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.dialog.ui.utils.JankListenerFactory;
import com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt$suspendAnimate$2$1;
import com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt$suspendAnimate$2$2;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.systemui.volume.dialog.utils.VolumeTracerImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogViewBinder {
    public VolumeDialogCaptionsButtonViewModel captionsButtonViewModel;
    public float halfOpenedOffsetPx;
    public JankListenerFactory jankListenerFactory;
    public Lazy mainSliderVerticalMargin$delegate;
    public Lazy mainSliderWithCaptionsToggleVerticalMargin$delegate;
    public VolumeTracerImpl tracer;
    public List viewBinders;
    public VolumeDialogViewModel viewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Accessibility extends View.AccessibilityDelegate {
        public VolumeDialogViewModel viewModel;

        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            String str = (String) this.viewModel.dialogTitle.$$delegate_0.getValue();
            if (str.length() <= 0) {
                return true;
            }
            accessibilityEvent.getText().add(str);
            return true;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            this.viewModel.dialogVisibilityInteractor.resetDismissTimeout();
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnHoverListener {
        public /* synthetic */ VolumeDialogViewBinder this$0;

        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            Object value;
            VolumeDialogViewModel volumeDialogViewModel = this.this$0.viewModel;
            boolean z = motionEvent.getActionMasked() == 9 || motionEvent.getActionMasked() == 7;
            StateFlowImpl stateFlowImpl = volumeDialogViewModel.volumeDialogStateInteractor.volumeDialogStateRepository.mutableState;
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, VolumeDialogStateModel.copy$default((VolumeDialogStateModel) value, false, null, null, z, null, 0, 0, 0, null, null, 0, false, false, false, false, 32759)));
            volumeDialogViewModel.dialogVisibilityInteractor.resetDismissTimeout();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Dialog $dialog;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Dialog dialog, Continuation continuation) {
            super(2, continuation);
            this.$dialog = dialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$dialog, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((String) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str = (String) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Window window = this.$dialog.getWindow();
            if (window != null) {
                window.setTitle(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        final /* synthetic */ ViewGroup $root;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ VolumeDialogViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ViewGroup viewGroup, VolumeDialogViewBinder volumeDialogViewBinder, Continuation continuation) {
            super(3, continuation);
            this.this$0 = volumeDialogViewBinder;
            this.$root = viewGroup;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$root, volumeDialogViewBinder, (Continuation) obj3);
            anonymousClass4.L$0 = (Boolean) obj;
            anonymousClass4.Z$0 = zBooleanValue;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean bool = (Boolean) this.L$0;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
                ViewGroup viewGroup = this.$root;
                float f = z ? volumeDialogViewBinder.halfOpenedOffsetPx : 0.0f;
                boolean z2 = bool != null;
                this.L$0 = null;
                this.Z$0 = z;
                this.label = 1;
                volumeDialogViewBinder.getClass();
                Object obj2 = Unit.INSTANCE;
                if (z2) {
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewGroup.animate().setDuration(150L).translationY(f);
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    viewPropertyAnimatorTranslationY.start();
                    SuspendAnimatorsKt$suspendAnimate$2$1 suspendAnimatorsKt$suspendAnimate$2$1 = new SuspendAnimatorsKt$suspendAnimate$2$1();
                    suspendAnimatorsKt$suspendAnimate$2$1.$continuation = cancellableContinuationImpl;
                    VarHandle.storeStoreFence();
                    viewPropertyAnimatorTranslationY.setListener(suspendAnimatorsKt$suspendAnimate$2$1);
                    SuspendAnimatorsKt$suspendAnimate$2$2 suspendAnimatorsKt$suspendAnimate$2$2 = new SuspendAnimatorsKt$suspendAnimate$2$2();
                    suspendAnimatorsKt$suspendAnimate$2$2.$this_suspendAnimate = viewPropertyAnimatorTranslationY;
                    VarHandle.storeStoreFence();
                    cancellableContinuationImpl.invokeOnCancellation(suspendAnimatorsKt$suspendAnimate$2$2);
                    Object result = cancellableContinuationImpl.getResult();
                    if (result != coroutineSingletons) {
                        result = obj2;
                    }
                    if (result == coroutineSingletons) {
                        obj2 = result;
                    }
                } else {
                    viewGroup.setTranslationY(f);
                }
                if (obj2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ ViewGroup $root;
        int label;
        final /* synthetic */ VolumeDialogViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(ViewGroup viewGroup, VolumeDialogViewBinder volumeDialogViewBinder, Continuation continuation) {
            super(2, continuation);
            this.$root = viewGroup;
            this.this$0 = volumeDialogViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass5(this.$root, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ViewTreeObserver viewTreeObserver = this.$root.getViewTreeObserver();
                VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
                VolumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0 volumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0 = new VolumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0();
                volumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0.f$0 = volumeDialogViewBinder;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ViewTreeObserverExtKt.listenToComputeInternalInsets(viewTreeObserver, volumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isVolumeDialogVertical;
        final /* synthetic */ View $mainSliderContainer;
        final /* synthetic */ ViewGroup $root;
        int label;
        final /* synthetic */ VolumeDialogViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements View.OnApplyWindowInsetsListener {
            public /* synthetic */ boolean $isVolumeDialogVertical;
            public /* synthetic */ View $mainSliderContainer;
            public /* synthetic */ VolumeDialogViewBinder this$0;

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.statusBars());
                view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                if (this.$isVolumeDialogVertical) {
                    View view2 = this.$mainSliderContainer;
                    if (view2 != null) {
                        ViewExtKt.updateMargin$default(view2, 0, VolumeDialogViewBinder.access$getSliderVerticalMargin(this.this$0) - view.getPaddingTop(), 0, VolumeDialogViewBinder.access$getSliderVerticalMargin(this.this$0) - view.getPaddingBottom(), 5);
                    }
                } else {
                    View view3 = this.$mainSliderContainer;
                    if (view3 != null) {
                        ViewExtKt.updateMargin$default(view3, VolumeDialogViewBinder.access$getSliderVerticalMargin(this.this$0) - view.getPaddingLeft(), 0, VolumeDialogViewBinder.access$getSliderVerticalMargin(this.this$0) - view.getPaddingRight(), 0, 10);
                    }
                }
                return WindowInsets.CONSUMED;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(ViewGroup viewGroup, boolean z, View view, VolumeDialogViewBinder volumeDialogViewBinder, Continuation continuation) {
            super(2, continuation);
            this.$root = viewGroup;
            this.$isVolumeDialogVertical = z;
            this.$mainSliderContainer = view;
            this.this$0 = volumeDialogViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass6(this.$root, this.$isVolumeDialogVertical, this.$mainSliderContainer, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            ViewGroup viewGroup = this.$root;
            boolean z = this.$isVolumeDialogVertical;
            View view = this.$mainSliderContainer;
            VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$isVolumeDialogVertical = z;
            anonymousClass1.$mainSliderContainer = view;
            anonymousClass1.this$0 = volumeDialogViewBinder;
            VarHandle.storeStoreFence();
            viewGroup.setOnApplyWindowInsetsListener(anonymousClass1);
            ViewExtKt$onTouchListener$1 viewExtKt$onTouchListener$1 = new ViewExtKt$onTouchListener$1(1);
            viewExtKt$onTouchListener$1.$this_onTouchListener = viewGroup;
            VarHandle.storeStoreFence();
            this.label = 1;
            DisposableHandleExtKt.awaitCancellationThenDispose(viewExtKt$onTouchListener$1, this);
            return coroutineSingletons;
        }
    }

    public static final int access$getSliderVerticalMargin(VolumeDialogViewBinder volumeDialogViewBinder) {
        return ((Boolean) volumeDialogViewBinder.captionsButtonViewModel.isVisible.getValue()).booleanValue() ? ((Number) volumeDialogViewBinder.mainSliderWithCaptionsToggleVerticalMargin$delegate.getValue()).intValue() : ((Number) volumeDialogViewBinder.mainSliderVerticalMargin$delegate.getValue()).intValue();
    }

    public static void applyAnimationProgress(View view, float f, boolean z) {
        view.setAlpha((float) Math.ceil(f));
        view.setTranslationX(MathHelpersKt.lerp(z ? -view.getWidth() : view.getWidth(), 0.0f, f));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bind(kotlinx.coroutines.CoroutineScope r12, android.app.Dialog r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder.bind(kotlinx.coroutines.CoroutineScope, android.app.Dialog, boolean):void");
    }
}
