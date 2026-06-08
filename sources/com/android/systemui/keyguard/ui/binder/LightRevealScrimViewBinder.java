package com.android.systemui.keyguard.ui.binder;

import android.animation.ValueAnimator;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.domain.interactor.LightRevealScrimInteractor$special$$inlined$filter$1;
import com.android.systemui.keyguard.ui.viewmodel.LightRevealScrimViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.wallpapers.ui.viewmodel.WallpaperViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LightRevealScrimViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ LightRevealScrim $revealScrim;
        final /* synthetic */ LightRevealScrimViewModel $viewModel;
        final /* synthetic */ WallpaperViewModel $wallpaperViewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02361 extends SuspendLambda implements Function2 {
            final /* synthetic */ LightRevealScrim $revealScrim;
            final /* synthetic */ LightRevealScrimViewModel $viewModel;
            final /* synthetic */ WallpaperViewModel $wallpaperViewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02371 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                final /* synthetic */ WallpaperViewModel $wallpaperViewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02371(WallpaperViewModel wallpaperViewModel, LightRevealScrimViewModel lightRevealScrimViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$wallpaperViewModel = wallpaperViewModel;
                    this.$viewModel = lightRevealScrimViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02371(this.$wallpaperViewModel, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02371) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$wallpaperViewModel.wallpaperSupportsAmbientMode;
                        LightRevealScrimViewModel lightRevealScrimViewModel = this.$viewModel;
                        AnonymousClass3.C02391 c02391 = new AnonymousClass3.C02391(2);
                        c02391.$revealScrim = lightRevealScrimViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c02391, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrim $revealScrim;
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02381 implements FlowCollector {
                    public /* synthetic */ Ref$ObjectRef $animator;
                    public /* synthetic */ LightRevealScrim $revealScrim;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Pair pair = (Pair) obj;
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        float fFloatValue = ((Number) pair.component1()).floatValue();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        Ref$ObjectRef ref$ObjectRef = this.$animator;
                        ValueAnimator valueAnimator = (ValueAnimator) ref$ObjectRef.element;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (zBooleanValue) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(lightRevealScrim.getAlpha(), fFloatValue);
                            valueAnimatorOfFloat.setStartDelay(333L);
                            valueAnimatorOfFloat.setDuration(733L);
                            valueAnimatorOfFloat.setInterpolator(Interpolators.ALPHA_IN);
                            LightRevealScrimViewBinder$bind$1$1$2$1$1$1 lightRevealScrimViewBinder$bind$1$1$2$1$1$1 = new LightRevealScrimViewBinder$bind$1$1$2$1$1$1();
                            lightRevealScrimViewBinder$bind$1$1$2$1$1$1.$revealScrim = lightRevealScrim;
                            VarHandle.storeStoreFence();
                            valueAnimatorOfFloat.addUpdateListener(lightRevealScrimViewBinder$bind$1$1$2$1$1$1);
                            valueAnimatorOfFloat.start();
                            ref$ObjectRef.element = valueAnimatorOfFloat;
                        } else {
                            lightRevealScrim.setAlpha(fFloatValue);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = lightRevealScrimViewModel;
                    this.$revealScrim = lightRevealScrim;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$revealScrim, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        Ref$ObjectRef ref$ObjectRefM = MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(obj);
                        Flow flow = this.$viewModel.maxAlpha;
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        C02381 c02381 = new C02381();
                        c02381.$animator = ref$ObjectRefM;
                        c02381.$revealScrim = lightRevealScrim;
                        VarHandle.storeStoreFence();
                        this.L$0 = null;
                        this.label = 1;
                        if (flow.collect(c02381, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrim $revealScrim;
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02391 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $revealScrim;

                    public /* synthetic */ C02391(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((LightRevealScrim) this.$revealScrim).setRevealAmount(((Number) obj).floatValue());
                                break;
                            case 1:
                                ((LightRevealScrim) this.$revealScrim).setRevealEffect((LightRevealEffect) obj);
                                break;
                            default:
                                Boolean bool = (Boolean) obj;
                                bool.getClass();
                                StateFlowImpl stateFlowImpl = ((LightRevealScrimViewModel) this.$revealScrim).interactor.repository.wallpaperSupportsAmbientMode;
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, bool);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = lightRevealScrimViewModel;
                    this.$revealScrim = lightRevealScrim;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$revealScrim, continuation);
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
                        LightRevealScrimInteractor$special$$inlined$filter$1 lightRevealScrimInteractor$special$$inlined$filter$1 = this.$viewModel.revealAmount;
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        C02391 c02391 = new C02391(0);
                        c02391.$revealScrim = lightRevealScrim;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (lightRevealScrimInteractor$special$$inlined$filter$1.collect(c02391, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrim $revealScrim;
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = lightRevealScrimViewModel;
                    this.$revealScrim = lightRevealScrim;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$revealScrim, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.lightRevealEffect;
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        AnonymousClass3.C02391 c02391 = new AnonymousClass3.C02391(i2);
                        c02391.$revealScrim = lightRevealScrim;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c02391, this) == coroutineSingletons) {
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
            public C02361(WallpaperViewModel wallpaperViewModel, LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                super(2, continuation);
                this.$wallpaperViewModel = wallpaperViewModel;
                this.$viewModel = lightRevealScrimViewModel;
                this.$revealScrim = lightRevealScrim;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02361 c02361 = new C02361(this.$wallpaperViewModel, this.$viewModel, this.$revealScrim, continuation);
                c02361.L$0 = obj;
                return c02361;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C02361 c02361 = (C02361) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c02361.invokeSuspend(unit);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#wallpaperViewModel.wallpaperSupportsAmbientMode", null, null, new C02371(this.$wallpaperViewModel, this.$viewModel, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#viewModel.maxAlpha", null, null, new AnonymousClass2(this.$viewModel, this.$revealScrim, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#viewModel.revealAmount", null, null, new AnonymousClass3(this.$viewModel, this.$revealScrim, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#viewModel.lightRevealEffect", null, null, new AnonymousClass4(this.$viewModel, this.$revealScrim, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WallpaperViewModel wallpaperViewModel, LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
            super(3, continuation);
            this.$wallpaperViewModel = wallpaperViewModel;
            this.$viewModel = lightRevealScrimViewModel;
            this.$revealScrim = lightRevealScrim;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$wallpaperViewModel, this.$viewModel, this.$revealScrim, (Continuation) obj3);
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
                C02361 c02361 = new C02361(this.$wallpaperViewModel, this.$viewModel, this.$revealScrim, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02361, this) == coroutineSingletons) {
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

    public static final void bind(LightRevealScrim lightRevealScrim, LightRevealScrimViewModel lightRevealScrimViewModel, WallpaperViewModel wallpaperViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(lightRevealScrim, null, new AnonymousClass1(wallpaperViewModel, lightRevealScrimViewModel, lightRevealScrim, null), 3);
    }
}
