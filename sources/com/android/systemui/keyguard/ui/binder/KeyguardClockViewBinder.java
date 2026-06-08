package com.android.systemui.keyguard.ui.binder;

import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.viewpager2.widget.ViewPager2;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.AodBurnInLayer;
import com.android.systemui.keyguard.ui.view.layout.sections.ClockSection;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.keyguard.ui.clocks.AodClockBurnInModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.util.kotlin.DisposableHandles;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardClockViewBinder {
    public static final KeyguardClockViewBinder INSTANCE = new KeyguardClockViewBinder();
    public static final String TAG;
    public static final Transition defaultTransition;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockInteractor $keyguardClockInteractor;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01851 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockInteractor $keyguardClockInteractor;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01851(KeyguardClockInteractor keyguardClockInteractor, Continuation continuation) {
                super(2, continuation);
                this.$keyguardClockInteractor = keyguardClockInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01851(this.$keyguardClockInteractor, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C01851 c01851 = (C01851) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c01851.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$keyguardClockInteractor.clockEventController.registerListeners();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardClockInteractor keyguardClockInteractor, Continuation continuation) {
            super(3, continuation);
            this.$keyguardClockInteractor = keyguardClockInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keyguardClockInteractor, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C01851 c01851 = new C01851(this.$keyguardClockInteractor, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01851, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
        final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
        final /* synthetic */ ClockSection $clockSection;
        final /* synthetic */ ConstraintLayout $keyguardRootView;
        final /* synthetic */ KeyguardRootViewModel $rootViewModel;
        final /* synthetic */ KeyguardClockViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
            final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
            final /* synthetic */ ClockSection $clockSection;
            final /* synthetic */ ConstraintLayout $keyguardRootView;
            final /* synthetic */ KeyguardRootViewModel $rootViewModel;
            final /* synthetic */ KeyguardClockViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01861 extends SuspendLambda implements Function2 {
                final /* synthetic */ ClockSection $clockSection;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ Ref$ObjectRef $lastClock;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01871 implements FlowCollector {
                    public /* synthetic */ ClockSection $clockSection;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ Ref$ObjectRef $lastClock;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ClockController clockController = (ClockController) obj;
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        Ref$ObjectRef ref$ObjectRef = this.$lastClock;
                        if (!Intrinsics.areEqual(ref$ObjectRef.element, clockController)) {
                            KeyguardClockViewBinder keyguardClockViewBinder = KeyguardClockViewBinder.INSTANCE;
                            KeyguardClockViewBinder.cleanupClockViews((ClockController) ref$ObjectRef.element, constraintLayout, keyguardClockViewModel.burnInLayer);
                            ref$ObjectRef.element = clockController;
                        }
                        KeyguardClockViewBinder keyguardClockViewBinder2 = KeyguardClockViewBinder.INSTANCE;
                        keyguardClockViewBinder2.addClockViews(clockController, constraintLayout);
                        keyguardClockViewBinder2.updateBurnInLayer(constraintLayout, keyguardClockViewModel, (ClockSize) keyguardClockViewModel.clockSize.$$delegate_0.getValue());
                        ClockSection clockSection = this.$clockSection;
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.clone(constraintLayout);
                        clockSection.applyConstraints(constraintSet);
                        TransitionManager.beginDelayedTransition(constraintLayout, KeyguardClockViewBinder.defaultTransition);
                        constraintSet.applyTo(constraintLayout);
                        if (clockController != null) {
                            clockController.getEventListeners().fire(new KeyguardClockViewBinder$bind$2$1$1$1$$ExternalSyntheticLambda0());
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01861(KeyguardClockViewModel keyguardClockViewModel, Ref$ObjectRef ref$ObjectRef, ConstraintLayout constraintLayout, ClockSection clockSection, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$lastClock = ref$ObjectRef;
                    this.$keyguardRootView = constraintLayout;
                    this.$clockSection = clockSection;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01861(this.$viewModel, this.$lastClock, this.$keyguardRootView, this.$clockSection, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((C01861) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        ReadonlyStateFlow readonlyStateFlow = keyguardClockViewModel.currentClock;
                        Ref$ObjectRef ref$ObjectRef = this.$lastClock;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        ClockSection clockSection = this.$clockSection;
                        C01871 c01871 = new C01871();
                        c01871.$lastClock = ref$ObjectRef;
                        c01871.$keyguardRootView = constraintLayout;
                        c01871.$viewModel = keyguardClockViewModel;
                        c01871.$clockSection = clockSection;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c01871, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$3$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01881 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        KeyguardClockViewBinder.INSTANCE.updateBurnInLayer(this.$keyguardRootView, this.$viewModel, (ClockSize) obj);
                        this.$blueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.ClockSize);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$keyguardRootView, this.$blueprintInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        ReadonlyStateFlow readonlyStateFlow = keyguardClockViewModel.clockSize;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C01881 c01881 = new C01881();
                        c01881.$keyguardRootView = constraintLayout;
                        c01881.$viewModel = keyguardClockViewModel;
                        c01881.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c01881, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$4$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01891 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    public /* synthetic */ C01891(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Boolean) obj).getClass();
                                ClockController clockController = (ClockController) this.$viewModel.currentClock.$$delegate_0.getValue();
                                if (clockController != null) {
                                    KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                                    if (clockController.getLargeClock().getConfig().getHasCustomPositionUpdatedAnimation()) {
                                        keyguardBlueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.DefaultClockStepping);
                                    } else {
                                        keyguardBlueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.DefaultTransition);
                                    }
                                }
                                break;
                            default:
                                ((Boolean) obj).getClass();
                                ClockController clockController2 = (ClockController) this.$viewModel.currentClock.$$delegate_0.getValue();
                                if (clockController2 != null) {
                                    KeyguardBlueprintInteractor keyguardBlueprintInteractor2 = this.$blueprintInteractor;
                                    if (clockController2.getConfig().getUseCustomClockScene()) {
                                        keyguardBlueprintInteractor2.refreshBlueprint(IntraBlueprintTransition.Type.DefaultTransition);
                                    }
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardClockViewModel keyguardClockViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$blueprintInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        ReadonlyStateFlow readonlyStateFlow = keyguardClockViewModel.clockShouldBeCentered;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C01891 c01891 = new C01891(0);
                        c01891.$viewModel = keyguardClockViewModel;
                        c01891.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c01891, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardRootViewModel $rootViewModel;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$5$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C01902 extends SuspendLambda implements Function3 {
                    /* synthetic */ boolean Z$0;
                    /* synthetic */ boolean Z$1;
                    int label;

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        C01902 c01902 = new C01902(3, (Continuation) obj3);
                        c01902.Z$0 = zBooleanValue;
                        c01902.Z$1 = zBooleanValue2;
                        return c01902.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        boolean z = this.Z$0;
                        boolean z2 = this.Z$1;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Boolean.valueOf(z && z2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardClockViewModel keyguardClockViewModel, KeyguardRootViewModel keyguardRootViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$rootViewModel = keyguardRootViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$rootViewModel, this.$blueprintInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.hasAodIcons;
                        ReadonlyStateFlow readonlyStateFlow2 = this.$rootViewModel.isNotifIconContainerVisible;
                        KeyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 keyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 = new KeyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1();
                        keyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow2;
                        VarHandle.storeStoreFence();
                        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowCombine(readonlyStateFlow, keyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1, new C01902(3, null)));
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        AnonymousClass4.C01891 c01891 = new AnonymousClass4.C01891(i2);
                        c01891.$viewModel = keyguardClockViewModel;
                        c01891.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDistinctUntilChanged.collect(c01891, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$6$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01911 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    public /* synthetic */ C01911(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ClockFaceController largeClock;
                        ClockFaceLayout layout;
                        ClockFaceController largeClock2;
                        ClockFaceEvents events;
                        switch (this.$r8$classId) {
                            case 0:
                                BurnInModel burnInModel = (BurnInModel) obj;
                                ClockController clockController = (ClockController) this.$viewModel.currentClock.$$delegate_0.getValue();
                                if (clockController != null && (largeClock = clockController.getLargeClock()) != null && (layout = largeClock.getLayout()) != null) {
                                    layout.applyAodBurnIn(new AodClockBurnInModel(burnInModel.scale, burnInModel.translationX, burnInModel.translationY));
                                }
                                break;
                            default:
                                int iIntValue = ((Number) obj).intValue();
                                ClockController clockController2 = (ClockController) this.$viewModel.currentClock.$$delegate_0.getValue();
                                if (clockController2 != null && (largeClock2 = clockController2.getLargeClock()) != null && (events = largeClock2.getEvents()) != null) {
                                    events.onFontSettingChanged(iIntValue);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(AodBurnInViewModel aodBurnInViewModel, KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$aodBurnInViewModel = aodBurnInViewModel;
                    this.$viewModel = keyguardClockViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$aodBurnInViewModel, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$aodBurnInViewModel.movement;
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        C01911 c01911 = new C01911(0);
                        c01911.$viewModel = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c01911, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        ChannelFlowTransformLatest channelFlowTransformLatest = keyguardClockViewModel.largeClockTextSize;
                        AnonymousClass6.C01911 c01911 = new AnonymousClass6.C01911(i2);
                        c01911.$viewModel = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (channelFlowTransformLatest.collect(c01911, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$8, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$8$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01921 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C01921(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Boolean) obj).getClass();
                                this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                                break;
                            default:
                                ((Boolean) obj).getClass();
                                this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(KeyguardClockViewModel keyguardClockViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.$blueprintInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.shouldDateWeatherBeBelowSmallClock;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C01921 c01921 = new C01921(0);
                        c01921.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c01921, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$9, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(KeyguardClockViewModel keyguardClockViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.$viewModel, this.$blueprintInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.shouldDateWeatherBeBelowLargeClock;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        AnonymousClass8.C01921 c01921 = new AnonymousClass8.C01921(i2);
                        c01921.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c01921, this) == coroutineSingletons) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, ClockSection clockSection, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardClockViewModel;
                this.$keyguardRootView = constraintLayout;
                this.$clockSection = clockSection;
                this.$blueprintInteractor = keyguardBlueprintInteractor;
                this.$rootViewModel = keyguardRootViewModel;
                this.$aodBurnInViewModel = aodBurnInViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$keyguardRootView, this.$clockSection, this.$blueprintInteractor, this.$rootViewModel, this.$aodBurnInViewModel, continuation);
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
                Ref$ObjectRef ref$ObjectRefM = MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(obj);
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01861(this.$viewModel, ref$ObjectRefM, this.$keyguardRootView, this.$clockSection, null), 7);
                ConstraintLayout constraintLayout = this.$keyguardRootView;
                KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                KeyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0 keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0 = new KeyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0();
                keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0.f$0 = ref$ObjectRefM;
                keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0.f$1 = constraintLayout;
                keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0.f$2 = keyguardClockViewModel;
                VarHandle.storeStoreFence();
                ((JobSupport) jobLaunchTraced$default).invokeOnCompletion(keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$keyguardRootView, this.$blueprintInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$blueprintInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$rootViewModel, this.$blueprintInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$aodBurnInViewModel, this.$viewModel, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, null), 7);
                String str = KeyguardClockViewBinder.TAG;
                CoroutineTracingKt.launchTraced$default(coroutineScope, TextUndoManager$$ExternalSyntheticOutline0.m(str, "#clockViewModel.shouldDateWeatherBeBelowSmallClock"), null, null, new AnonymousClass8(this.$viewModel, this.$blueprintInteractor, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, TextUndoManager$$ExternalSyntheticOutline0.m(str, "#clockViewModel.shouldDateWeatherBeBelowLargeClock"), null, null, new AnonymousClass9(this.$viewModel, this.$blueprintInteractor, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, ClockSection clockSection, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardClockViewModel;
            this.$keyguardRootView = constraintLayout;
            this.$clockSection = clockSection;
            this.$blueprintInteractor = keyguardBlueprintInteractor;
            this.$rootViewModel = keyguardRootViewModel;
            this.$aodBurnInViewModel = aodBurnInViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$keyguardRootView, this.$clockSection, this.$blueprintInteractor, this.$rootViewModel, this.$aodBurnInViewModel, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$keyguardRootView, this.$clockSection, this.$blueprintInteractor, this.$rootViewModel, this.$aodBurnInViewModel, null);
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$3$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01931 implements FlowCollector {
                public static final C01931 INSTANCE = new C01931();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ClockController clockController = (ClockController) obj;
                    if (clockController != null) {
                        ClockFaceController smallClock = clockController.getSmallClock();
                        smallClock.getEvents().onThemeChanged(smallClock.getTheme());
                        ClockFaceController largeClock = clockController.getLargeClock();
                        largeClock.getEvents().onThemeChanged(largeClock.getTheme());
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardClockViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ReadonlyStateFlow readonlyStateFlow = this.$viewModel.currentClock;
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(C01931.INSTANCE, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardClockViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$viewModel, (Continuation) obj3);
            anonymousClass3.L$0 = (LifecycleOwner) obj;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, null);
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

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(KeyguardClockViewBinder.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
        defaultTransition = new AutoTransition().excludeTarget(ViewPager2.class, true);
    }

    public static final DisposableHandles bind(ClockSection clockSection, ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, KeyguardClockInteractor keyguardClockInteractor, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel) {
        DisposableHandles disposableHandles = new DisposableHandles();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass1(keyguardClockInteractor, null), 3));
        disposableHandles.plusAssign(keyguardClockInteractor.clockEventController.bind(constraintLayout));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass2(keyguardClockViewModel, constraintLayout, clockSection, keyguardBlueprintInteractor, keyguardRootViewModel, aodBurnInViewModel, null), 3));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass3(keyguardClockViewModel, null), 3));
        return disposableHandles;
    }

    public static void cleanupClockViews(ClockController clockController, ConstraintLayout constraintLayout, AodBurnInLayer aodBurnInLayer) {
        if (clockController != null) {
            for (View view : clockController.getSmallClock().getLayout().getViews()) {
                if (aodBurnInLayer != null) {
                    aodBurnInLayer.removeView(view);
                }
                constraintLayout.removeView(view);
            }
            Iterator it = clockController.getLargeClock().getLayout().getViews().iterator();
            while (it.hasNext()) {
                constraintLayout.removeView((View) it.next());
            }
        }
    }

    public final void addClockViews(ClockController clockController, ConstraintLayout constraintLayout) {
        if (clockController != null) {
            for (View view : clockController.getSmallClock().getLayout().getViews()) {
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                constraintLayout.addView(view);
                view.setVisibility(4);
            }
            for (View view2 : clockController.getLargeClock().getLayout().getViews()) {
                if (view2.getParent() != null) {
                    ((ViewGroup) view2.getParent()).removeView(view2);
                }
                constraintLayout.addView(view2);
                view2.setVisibility(4);
            }
        }
    }

    public final void updateBurnInLayer(ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, ClockSize clockSize) {
        AodBurnInLayer aodBurnInLayer = keyguardClockViewModel.burnInLayer;
        ClockController clockController = (ClockController) keyguardClockViewModel.currentClock.$$delegate_0.getValue();
        if (clockController != null) {
            int iOrdinal = clockSize.ordinal();
            if (iOrdinal == 0) {
                for (View view : clockController.getSmallClock().getLayout().getViews()) {
                    if (aodBurnInLayer != null) {
                        aodBurnInLayer.addView(view);
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                for (View view2 : clockController.getSmallClock().getLayout().getViews()) {
                    if (aodBurnInLayer != null) {
                        aodBurnInLayer.removeView(view2);
                    }
                }
            }
        }
        AodBurnInLayer aodBurnInLayer2 = keyguardClockViewModel.burnInLayer;
        if (aodBurnInLayer2 != null) {
            aodBurnInLayer2.updatePostLayout();
        }
    }
}
