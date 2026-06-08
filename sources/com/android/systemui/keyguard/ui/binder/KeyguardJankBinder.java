package com.android.systemui.keyguard.ui.binder;

import android.util.Log;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractorKt;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardJankViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardJankBinder {

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockInteractor $clockInteractor;
        final /* synthetic */ InteractionJankMonitor $jankMonitor;
        final /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardJankViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02001 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockInteractor $clockInteractor;
            final /* synthetic */ InteractionJankMonitor $jankMonitor;
            final /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardJankViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02011 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02021 implements FlowCollector {
                    public /* synthetic */ KeyguardClockInteractor $clockInteractor;
                    public /* synthetic */ InteractionJankMonitor $jankMonitor;
                    public /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
                    public /* synthetic */ ViewGroup $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        KeyguardViewMediator keyguardViewMediator;
                        TransitionStep transitionStep = (TransitionStep) obj;
                        KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, transitionStep, 41);
                        if (transitionStep.transitionState == TransitionState.FINISHED && (keyguardViewMediator = this.$keyguardViewMediator) != null) {
                            keyguardViewMediator.maybeHandlePendingLock();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02011(KeyguardJankViewModel keyguardJankViewModel, KeyguardViewMediator keyguardViewMediator, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$keyguardViewMediator = keyguardViewMediator;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02011(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.goneToAodTransition;
                        KeyguardViewMediator keyguardViewMediator = this.$keyguardViewMediator;
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        C02021 c02021 = new C02021();
                        c02021.$keyguardViewMediator = keyguardViewMediator;
                        c02021.$clockInteractor = keyguardClockInteractor;
                        c02021.$view = viewGroup;
                        c02021.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c02021, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02031 implements FlowCollector {
                    public /* synthetic */ KeyguardClockInteractor $clockInteractor;
                    public /* synthetic */ InteractionJankMonitor $jankMonitor;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ ViewGroup $view;

                    public /* synthetic */ C02031(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, (TransitionStep) obj, 24);
                                break;
                            default:
                                KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, (TransitionStep) obj, 23);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardJankViewModel keyguardJankViewModel, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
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
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.lockscreenToAodTransition;
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        C02031 c02031 = new C02031(0);
                        c02031.$clockInteractor = keyguardClockInteractor;
                        c02031.$view = viewGroup;
                        c02031.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c02031, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardJankViewModel keyguardJankViewModel, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.aodToLockscreenTransition;
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        AnonymousClass2.C02031 c02031 = new AnonymousClass2.C02031(i2);
                        c02031.$clockInteractor = keyguardClockInteractor;
                        c02031.$view = viewGroup;
                        c02031.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c02031, this) == coroutineSingletons) {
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
            public C02001(KeyguardJankViewModel keyguardJankViewModel, KeyguardViewMediator keyguardViewMediator, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardJankViewModel;
                this.$keyguardViewMediator = keyguardViewMediator;
                this.$clockInteractor = keyguardClockInteractor;
                this.$view = viewGroup;
                this.$jankMonitor = interactionJankMonitor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02001 c02001 = new C02001(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
                c02001.L$0 = obj;
                return c02001;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C02001 c02001 = (C02001) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c02001.invokeSuspend(unit);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02011(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardJankViewModel keyguardJankViewModel, KeyguardViewMediator keyguardViewMediator, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardJankViewModel;
            this.$keyguardViewMediator = keyguardViewMediator;
            this.$clockInteractor = keyguardClockInteractor;
            this.$view = viewGroup;
            this.$jankMonitor = interactionJankMonitor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, (Continuation) obj3);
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
                C02001 c02001 = new C02001(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02001, this) == coroutineSingletons) {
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

    public static final void access$bind$processStep(KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, TransitionStep transitionStep, int i) {
        String id;
        ClockConfig config;
        ClockController clockController = keyguardClockInteractor.clock$receiver.clock;
        if (clockController == null || (config = clockController.getConfig()) == null || (id = config.getId()) == null) {
            Log.e(KeyguardClockInteractorKt.TAG, "No clock is available");
            id = "MISSING_CLOCK_ID";
        }
        int iOrdinal = transitionStep.transitionState.ordinal();
        if (iOrdinal == 0) {
            interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(i, viewGroup).setTag(id));
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                interactionJankMonitor.end(i);
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                interactionJankMonitor.cancel(i);
            }
        }
    }

    public static final RepeatWhenAttachedKt$repeatWhenAttached$1 bind(ViewGroup viewGroup, KeyguardJankViewModel keyguardJankViewModel, InteractionJankMonitor interactionJankMonitor, KeyguardClockInteractor keyguardClockInteractor, KeyguardViewMediator keyguardViewMediator, CoroutineDispatcher coroutineDispatcher) {
        if (interactionJankMonitor == null) {
            return null;
        }
        return RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, coroutineDispatcher, new AnonymousClass1(keyguardJankViewModel, keyguardViewMediator, keyguardClockInteractor, viewGroup, interactionJankMonitor, null), 2);
    }
}
