package com.android.systemui.biometrics.ui.binder;

import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder;
import com.android.systemui.biometrics.ui.viewmodel.SideFpsOverlayViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SideFpsOverlayViewBinder$Companion$bind$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ View $overlayView;
    final /* synthetic */ SideFpsOverlayViewModel $viewModel;
    final /* synthetic */ WindowManager $windowManager;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$Companion$bind$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements LottieOnCompositionLoadedListener {
        public /* synthetic */ View $overlayView;
        public /* synthetic */ SideFpsOverlayViewModel $viewModel;

        @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
        public final void onCompositionLoaded(LottieComposition lottieComposition) {
            if (this.$overlayView.getVisibility() != 0) {
                SideFpsOverlayViewModel sideFpsOverlayViewModel = this.$viewModel;
                sideFpsOverlayViewModel._lottieBounds.setValue(lottieComposition.bounds);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$Companion$bind$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $it;
        final /* synthetic */ LottieAnimationView $lottie;
        final /* synthetic */ View $overlayView;
        final /* synthetic */ SideFpsOverlayViewModel $viewModel;
        final /* synthetic */ WindowManager $windowManager;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$Companion$bind$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LottieAnimationView $lottie;
            final /* synthetic */ SideFpsOverlayViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SideFpsOverlayViewModel sideFpsOverlayViewModel, LottieAnimationView lottieAnimationView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = sideFpsOverlayViewModel;
                this.$lottie = lottieAnimationView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$viewModel, this.$lottie, continuation);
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
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$viewModel.lottieCallbacks;
                    LottieAnimationView lottieAnimationView = this.$lottie;
                    SideFpsOverlayViewBinder.AnonymousClass1.C00701 c00701 = new SideFpsOverlayViewBinder.AnonymousClass1.C00701(1);
                    c00701.this$0 = lottieAnimationView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c00701, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$Companion$bind$1$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00692 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $it;
            final /* synthetic */ LottieAnimationView $lottie;
            final /* synthetic */ View $overlayView;
            final /* synthetic */ SideFpsOverlayViewModel $viewModel;
            final /* synthetic */ WindowManager $windowManager;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$Companion$bind$1$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ View $it;
                public /* synthetic */ LottieAnimationView $lottie;
                public /* synthetic */ View $overlayView;
                public /* synthetic */ WindowManager $windowManager;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.$windowManager.updateViewLayout(this.$it, (WindowManager.LayoutParams) obj);
                    this.$lottie.resumeAnimation();
                    this.$overlayView.setVisibility(0);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00692(View view, View view2, WindowManager windowManager, LottieAnimationView lottieAnimationView, SideFpsOverlayViewModel sideFpsOverlayViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = sideFpsOverlayViewModel;
                this.$windowManager = windowManager;
                this.$it = view;
                this.$lottie = lottieAnimationView;
                this.$overlayView = view2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                SideFpsOverlayViewModel sideFpsOverlayViewModel = this.$viewModel;
                WindowManager windowManager = this.$windowManager;
                return new C00692(this.$it, this.$overlayView, windowManager, this.$lottie, sideFpsOverlayViewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00692) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = this.$viewModel.overlayViewParams;
                    WindowManager windowManager = this.$windowManager;
                    View view = this.$it;
                    LottieAnimationView lottieAnimationView = this.$lottie;
                    View view2 = this.$overlayView;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$windowManager = windowManager;
                    anonymousClass1.$it = view;
                    anonymousClass1.$lottie = lottieAnimationView;
                    anonymousClass1.$overlayView = view2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$Companion$bind$1$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $it;
            final /* synthetic */ LottieAnimationView $lottie;
            final /* synthetic */ SideFpsOverlayViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$Companion$bind$1$2$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ View $it;
                public /* synthetic */ LottieAnimationView $lottie;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    SideFpsOverlayViewModel.OverlayViewProperties overlayViewProperties = (SideFpsOverlayViewModel.OverlayViewProperties) obj;
                    this.$it.setRotation(overlayViewProperties.overlayViewRotation);
                    this.$lottie.setAnimation(overlayViewProperties.indicatorAsset);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(SideFpsOverlayViewModel sideFpsOverlayViewModel, View view, LottieAnimationView lottieAnimationView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = sideFpsOverlayViewModel;
                this.$it = view;
                this.$lottie = lottieAnimationView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$viewModel, this.$it, this.$lottie, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$viewModel.overlayViewProperties;
                    View view = this.$it;
                    LottieAnimationView lottieAnimationView = this.$lottie;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$it = view;
                    anonymousClass1.$lottie = lottieAnimationView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(anonymousClass1, this) == coroutineSingletons) {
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
        public AnonymousClass2(View view, View view2, WindowManager windowManager, LottieAnimationView lottieAnimationView, SideFpsOverlayViewModel sideFpsOverlayViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = sideFpsOverlayViewModel;
            this.$lottie = lottieAnimationView;
            this.$windowManager = windowManager;
            this.$it = view;
            this.$overlayView = view2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            SideFpsOverlayViewModel sideFpsOverlayViewModel = this.$viewModel;
            LottieAnimationView lottieAnimationView = this.$lottie;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$it, this.$overlayView, this.$windowManager, lottieAnimationView, sideFpsOverlayViewModel, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$viewModel, this.$lottie, null), 7);
            SideFpsOverlayViewModel sideFpsOverlayViewModel = this.$viewModel;
            WindowManager windowManager = this.$windowManager;
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00692(this.$it, this.$overlayView, windowManager, this.$lottie, sideFpsOverlayViewModel, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$it, this.$lottie, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideFpsOverlayViewBinder$Companion$bind$1(View view, SideFpsOverlayViewModel sideFpsOverlayViewModel, WindowManager windowManager, Continuation continuation) {
        super(3, continuation);
        this.$overlayView = view;
        this.$viewModel = sideFpsOverlayViewModel;
        this.$windowManager = windowManager;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SideFpsOverlayViewBinder$Companion$bind$1 sideFpsOverlayViewBinder$Companion$bind$1 = new SideFpsOverlayViewBinder$Companion$bind$1(this.$overlayView, this.$viewModel, this.$windowManager, (Continuation) obj3);
        sideFpsOverlayViewBinder$Companion$bind$1.L$0 = (LifecycleOwner) obj;
        sideFpsOverlayViewBinder$Companion$bind$1.L$1 = (View) obj2;
        return sideFpsOverlayViewBinder$Companion$bind$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        View view = (View) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.requireViewById(R.id.sidefps_animation);
            View view2 = this.$overlayView;
            SideFpsOverlayViewModel sideFpsOverlayViewModel = this.$viewModel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$overlayView = view2;
            anonymousClass1.$viewModel = sideFpsOverlayViewModel;
            VarHandle.storeStoreFence();
            lottieAnimationView.addLottieOnCompositionLoadedListener(anonymousClass1);
            view.setAlpha(0.0f);
            view.animate().alpha(1.0f).setDuration(650L).setInterpolator(Interpolators.ALPHA_IN).start();
            Lifecycle.State state = Lifecycle.State.CREATED;
            SideFpsOverlayViewModel sideFpsOverlayViewModel2 = this.$viewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(view, this.$overlayView, this.$windowManager, lottieAnimationView, sideFpsOverlayViewModel2, null);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass2, this) == coroutineSingletons) {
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
