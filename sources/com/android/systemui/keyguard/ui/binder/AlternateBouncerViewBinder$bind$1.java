package com.android.systemui.keyguard.ui.binder;

import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel;
import com.android.systemui.keyguard.ui.SwipeUpAnywhereGestureHandler;
import com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerUdfpsIconViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$special$$inlined$map$1;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.statusbar.gesture.TapGestureDetector;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AlternateBouncerViewBinder$bind$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ AlternateBouncerDependencies $alternateBouncerDependencies;
    final /* synthetic */ ScrimView $scrim;
    final /* synthetic */ SwipeUpAnywhereGestureHandler $swipeUpAnywhereGestureHandler;
    final /* synthetic */ TapGestureDetector $tapGestureDetector;
    final /* synthetic */ AlternateBouncerViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AlternateBouncerDependencies $alternateBouncerDependencies;
        final /* synthetic */ ScrimView $scrim;
        final /* synthetic */ SwipeUpAnywhereGestureHandler $swipeUpAnywhereGestureHandler;
        final /* synthetic */ TapGestureDetector $tapGestureDetector;
        final /* synthetic */ AlternateBouncerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01641 extends SuspendLambda implements Function2 {
            final /* synthetic */ AlternateBouncerDependencies $alternateBouncerDependencies;
            final /* synthetic */ SwipeUpAnywhereGestureHandler $swipeUpAnywhereGestureHandler;
            final /* synthetic */ TapGestureDetector $tapGestureDetector;
            final /* synthetic */ AlternateBouncerViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01651 implements FlowCollector {
                public /* synthetic */ Object $alternateBouncerDependencies;
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ Object $swipeUpAnywhereGestureHandler;
                public /* synthetic */ Object $tapGestureDetector;
                public /* synthetic */ Object $viewModel;

                public /* synthetic */ C01651(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    int i = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            TapGestureDetector tapGestureDetector = (TapGestureDetector) this.$tapGestureDetector;
                            AlternateBouncerViewModel alternateBouncerViewModel = (AlternateBouncerViewModel) this.$viewModel;
                            AlternateBouncerDependencies alternateBouncerDependencies = (AlternateBouncerDependencies) this.$alternateBouncerDependencies;
                            SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = (SwipeUpAnywhereGestureHandler) this.$swipeUpAnywhereGestureHandler;
                            if (!zBooleanValue) {
                                swipeUpAnywhereGestureHandler.removeOnGestureDetectedCallback("AlternateBouncer-SWIPE");
                                tapGestureDetector.removeOnGestureDetectedCallback("AlternateBouncer-TAP");
                            } else {
                                AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0(1);
                                alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = alternateBouncerDependencies;
                                alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = alternateBouncerViewModel;
                                VarHandle.storeStoreFence();
                                swipeUpAnywhereGestureHandler.addOnGestureDetectedCallback("AlternateBouncer-SWIPE", alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0);
                                AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02 = new AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0(2);
                                alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02.f$0 = alternateBouncerDependencies;
                                alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02.f$1 = alternateBouncerViewModel;
                                VarHandle.storeStoreFence();
                                tapGestureDetector.addOnGestureDetectedCallback("AlternateBouncer-TAP", alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda02);
                            }
                            break;
                        default:
                            AlternateBouncerUdfpsIconViewModel.IconLocation iconLocation = (AlternateBouncerUdfpsIconViewModel.IconLocation) obj;
                            ConstraintLayout constraintLayout = (ConstraintLayout) this.$swipeUpAnywhereGestureHandler;
                            if (constraintLayout.getViewById(R.id.alternate_bouncer_udfps_accessibility_overlay) == null) {
                                UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = new UdfpsAccessibilityOverlay(constraintLayout.getContext(), null, 2, null);
                                udfpsAccessibilityOverlay.setId(R.id.alternate_bouncer_udfps_accessibility_overlay);
                                constraintLayout.addView(udfpsAccessibilityOverlay);
                                UdfpsAccessibilityOverlayBinder.bind(udfpsAccessibilityOverlay, (UdfpsAccessibilityOverlayViewModel) ((Lazy) this.$tapGestureDetector).get());
                            }
                            if (constraintLayout.getViewById(R.id.alternate_bouncer_udfps_icon_view) == null) {
                                DeviceEntryIconView deviceEntryIconView = new DeviceEntryIconView(constraintLayout.getContext(), (TouchHandlingViewLogger) this.$alternateBouncerDependencies);
                                deviceEntryIconView.setId(R.id.alternate_bouncer_udfps_icon_view);
                                deviceEntryIconView.setContentDescription(deviceEntryIconView.getContext().getResources().getString(R.string.accessibility_fingerprint_label));
                                constraintLayout.addView(deviceEntryIconView);
                                AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel = (AlternateBouncerUdfpsIconViewModel) this.$viewModel;
                                ImageView imageView = deviceEntryIconView.iconView;
                                ImageView imageView2 = deviceEntryIconView.bgView;
                                RepeatWhenAttachedKt.repeatWhenAttached$default(deviceEntryIconView, null, new AlternateBouncerUdfpsViewBinder$bind$1(deviceEntryIconView, alternateBouncerUdfpsIconViewModel, null), 3);
                                RepeatWhenAttachedKt.repeatWhenAttached$default(imageView, null, new AlternateBouncerUdfpsViewBinder$bind$2(alternateBouncerUdfpsIconViewModel, imageView, deviceEntryIconView, null), 3);
                                imageView2.setVisibility(0);
                                RepeatWhenAttachedKt.repeatWhenAttached$default(imageView2, null, new AlternateBouncerUdfpsViewBinder$bind$3(alternateBouncerUdfpsIconViewModel, imageView2, null), 3);
                            }
                            ConstraintSet constraintSet = new ConstraintSet();
                            constraintSet.clone(constraintLayout);
                            constraintSet.constrainWidth(R.id.alternate_bouncer_udfps_icon_view, iconLocation.width);
                            constraintSet.constrainHeight(R.id.alternate_bouncer_udfps_icon_view, iconLocation.height);
                            constraintSet.connect(R.id.alternate_bouncer_udfps_icon_view, 3, 0, 3, iconLocation.top);
                            constraintSet.connect(R.id.alternate_bouncer_udfps_icon_view, 6, 0, 6, iconLocation.left);
                            constraintSet.constrainWidth(R.id.alternate_bouncer_udfps_accessibility_overlay, -1);
                            constraintSet.constrainHeight(R.id.alternate_bouncer_udfps_accessibility_overlay, -1);
                            constraintSet.applyTo(constraintLayout);
                            break;
                    }
                    return unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01641(AlternateBouncerViewModel alternateBouncerViewModel, SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler, TapGestureDetector tapGestureDetector, AlternateBouncerDependencies alternateBouncerDependencies, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = alternateBouncerViewModel;
                this.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
                this.$tapGestureDetector = tapGestureDetector;
                this.$alternateBouncerDependencies = alternateBouncerDependencies;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01641(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01641) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AlternateBouncerViewModel alternateBouncerViewModel = this.$viewModel;
                    Flow flow = alternateBouncerViewModel.registerForDismissGestures;
                    SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = this.$swipeUpAnywhereGestureHandler;
                    TapGestureDetector tapGestureDetector = this.$tapGestureDetector;
                    AlternateBouncerDependencies alternateBouncerDependencies = this.$alternateBouncerDependencies;
                    C01651 c01651 = new C01651(0);
                    c01651.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
                    c01651.$tapGestureDetector = tapGestureDetector;
                    c01651.$alternateBouncerDependencies = alternateBouncerDependencies;
                    c01651.$viewModel = alternateBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c01651, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ ScrimView $scrim;
            final /* synthetic */ AlternateBouncerViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(AlternateBouncerViewModel alternateBouncerViewModel, ScrimView scrimView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = alternateBouncerViewModel;
                this.$scrim = scrimView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$viewModel, this.$scrim, continuation);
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
                    AlternateBouncerViewModel$special$$inlined$map$1 alternateBouncerViewModel$special$$inlined$map$1 = this.$viewModel.scrimAlpha;
                    ScrimView scrimView = this.$scrim;
                    AlternateBouncerViewBinder.AnonymousClass1.C01671 c01671 = new AlternateBouncerViewBinder.AnonymousClass1.C01671(1);
                    c01671.this$0 = scrimView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (alternateBouncerViewModel$special$$inlined$map$1.collect(c01671, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ ScrimView $scrim;
            final /* synthetic */ AlternateBouncerViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(AlternateBouncerViewModel alternateBouncerViewModel, ScrimView scrimView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = alternateBouncerViewModel;
                this.$scrim = scrimView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$scrim, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 = this.$viewModel.scrimColor;
                ScrimView scrimView = this.$scrim;
                this.label = 1;
                scrimView.setTint(((Number) flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2.$value$inlined).intValue());
                return unit == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AlternateBouncerViewModel alternateBouncerViewModel, SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler, TapGestureDetector tapGestureDetector, AlternateBouncerDependencies alternateBouncerDependencies, ScrimView scrimView, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = alternateBouncerViewModel;
            this.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
            this.$tapGestureDetector = tapGestureDetector;
            this.$alternateBouncerDependencies = alternateBouncerDependencies;
            this.$scrim = scrimView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, this.$scrim, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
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
            Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#viewModel.registerForDismissGestures", null, null, new C01641(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, null), 6);
            SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = this.$swipeUpAnywhereGestureHandler;
            TapGestureDetector tapGestureDetector = this.$tapGestureDetector;
            AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0(0);
            alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = swipeUpAnywhereGestureHandler;
            alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = tapGestureDetector;
            VarHandle.storeStoreFence();
            ((JobSupport) jobLaunchTraced$default).invokeOnCompletion(alternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#viewModel.scrimAlpha", null, null, new AnonymousClass3(this.$viewModel, this.$scrim, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#viewModel.scrimColor", null, null, new AnonymousClass4(this.$viewModel, this.$scrim, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerViewBinder$bind$1(AlternateBouncerViewModel alternateBouncerViewModel, SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler, TapGestureDetector tapGestureDetector, AlternateBouncerDependencies alternateBouncerDependencies, ScrimView scrimView, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = alternateBouncerViewModel;
        this.$swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
        this.$tapGestureDetector = tapGestureDetector;
        this.$alternateBouncerDependencies = alternateBouncerDependencies;
        this.$scrim = scrimView;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerViewBinder$bind$1 alternateBouncerViewBinder$bind$1 = new AlternateBouncerViewBinder$bind$1(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, this.$scrim, (Continuation) obj3);
        alternateBouncerViewBinder$bind$1.L$0 = (LifecycleOwner) obj;
        return alternateBouncerViewBinder$bind$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$swipeUpAnywhereGestureHandler, this.$tapGestureDetector, this.$alternateBouncerDependencies, this.$scrim, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
