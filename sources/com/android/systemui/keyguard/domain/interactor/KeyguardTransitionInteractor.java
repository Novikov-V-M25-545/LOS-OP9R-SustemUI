package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTraceName;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractList.IteratorImpl;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionInteractor {
    public static final String TAG = Reflection.getOrCreateKotlinClass(KeyguardTransitionInteractor.class).getSimpleName();
    public final StateFlow currentKeyguardState;
    public final StateFlow finishedKeyguardState;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isInTransition;
    public final PowerInteractor powerInteractor;
    public final KeyguardTransitionRepositoryImpl repository;
    public final SceneInteractor sceneInteractor;
    public final CoroutineScope scope;
    public final StateFlow startedKeyguardTransitionStep;
    public final SharedFlow startedStepWithPrecedingStep;
    public final StateFlow transitionState;
    public final Map transitionMap = new LinkedHashMap();
    public final Map transitionValueCache = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01511 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyguardTransitionInteractor this$0;

            public /* synthetic */ C01511(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        TransitionStep transitionStep = (TransitionStep) obj;
                        KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0;
                        TransitionState transitionState = transitionStep.transitionState;
                        KeyguardState keyguardState = transitionStep.from;
                        KeyguardState keyguardState2 = transitionStep.to;
                        if (transitionState != TransitionState.CANCELED) {
                            float f = transitionState == TransitionState.FINISHED ? 1.0f : transitionStep.value;
                            String str = KeyguardTransitionInteractor.TAG;
                            keyguardTransitionInteractor.getTransitionValueFlow(keyguardState).tryEmit(new Float(1.0f - f));
                            keyguardTransitionInteractor.getTransitionValueFlow(keyguardState2).tryEmit(new Float(f));
                        }
                        Map map = keyguardTransitionInteractor.transitionMap;
                        Edge.Companion companion = Edge.Companion;
                        MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) map.get(new Edge.StateToState(keyguardState, keyguardState2));
                        if (mutableSharedFlow != null) {
                            mutableSharedFlow.tryEmit(transitionStep);
                        }
                        MutableSharedFlow mutableSharedFlow2 = (MutableSharedFlow) keyguardTransitionInteractor.transitionMap.get(new Edge.StateToState(keyguardState, null));
                        if (mutableSharedFlow2 != null) {
                            mutableSharedFlow2.tryEmit(transitionStep);
                        }
                        MutableSharedFlow mutableSharedFlow3 = (MutableSharedFlow) keyguardTransitionInteractor.transitionMap.get(new Edge.StateToState(null, keyguardState2));
                        if (mutableSharedFlow3 != null) {
                            mutableSharedFlow3.tryEmit(transitionStep);
                        }
                        if (transitionStep.transitionState == TransitionState.FINISHED) {
                            AbstractList abstractList = (AbstractList) KeyguardState.$ENTRIES;
                            abstractList.getClass();
                            AbstractList.IteratorImpl iteratorImpl = abstractList.new IteratorImpl();
                            while (iteratorImpl.hasNext()) {
                                KeyguardState keyguardState3 = (KeyguardState) iteratorImpl.next();
                                if (keyguardState3 != keyguardState2) {
                                    MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState3);
                                    List replayCache = transitionValueFlow.getReplayCache();
                                    if (!replayCache.isEmpty() && ((Number) CollectionsKt.last(replayCache)).floatValue() != 0.0f) {
                                        transitionValueFlow.tryEmit(new Float(0.0f));
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        WithPrev withPrev = (WithPrev) obj;
                        TransitionStep transitionStep2 = (TransitionStep) withPrev.previousValue;
                        TransitionStep transitionStep3 = (TransitionStep) withPrev.newValue;
                        TransitionState transitionState2 = transitionStep2.transitionState;
                        if (transitionState2 == TransitionState.CANCELED) {
                            KeyguardState keyguardState4 = transitionStep3.to;
                            KeyguardState keyguardState5 = transitionStep2.from;
                            if (keyguardState4 != keyguardState5) {
                                KeyguardTransitionInteractor keyguardTransitionInteractor2 = this.this$0;
                                String str2 = KeyguardTransitionInteractor.TAG;
                                Object objEmit = keyguardTransitionInteractor2.getTransitionValueFlow(keyguardState5).emit(new Float(0.0f), continuation);
                                if (objEmit == CoroutineSingletons.COROUTINE_SUSPENDED) {
                                }
                            }
                        }
                        if (transitionState2 == TransitionState.RUNNING) {
                            Log.e(KeyguardTransitionInteractor.TAG, "STARTED step (" + transitionStep3 + ") was preceded by a RUNNING step (" + transitionStep2 + "), which should never happen. Things could go badly here.");
                        }
                        break;
                }
                return unit;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionInteractor.this.new AnonymousClass1(continuation);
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
                KeyguardTransitionInteractor keyguardTransitionInteractor = KeyguardTransitionInteractor.this;
                Flow flow = keyguardTransitionInteractor.repository.transitions;
                C01511 c01511 = new C01511(0);
                c01511.this$0 = keyguardTransitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c01511, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardTransitionInteractor keyguardTransitionInteractor = KeyguardTransitionInteractor.this;
                SharedFlow sharedFlow = keyguardTransitionInteractor.startedStepWithPrecedingStep;
                AnonymousClass1.C01511 c01511 = new AnonymousClass1.C01511(i2);
                c01511.this$0 = keyguardTransitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (sharedFlow.collect(c01511, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransition$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(3, (Continuation) obj3);
            anonymousClass3.Z$0 = zBooleanValue;
            anonymousClass3.L$0 = (ObservableTransitionState) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransition$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(2, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((TransitionStep) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TransitionStep transitionStep = (TransitionStep) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(transitionStep.transitionState.isTransitioning());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransition$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(2, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean bool = Boolean.FALSE;
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(bool, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $fromStatePredicate;
        final /* synthetic */ Function1 $toStatePredicate;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.$fromStatePredicate = function1;
            this.$toStatePredicate = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$fromStatePredicate, this.$toStatePredicate, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((TransitionStep) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TransitionStep transitionStep = (TransitionStep) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(transitionStep.transitionState != TransitionState.FINISHED && ((Boolean) this.$fromStatePredicate.invoke(transitionStep.from)).booleanValue() && ((Boolean) this.$toStatePredicate.invoke(transitionStep.to)).booleanValue());
        }
    }

    public KeyguardTransitionInteractor(CoroutineScope coroutineScope, KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, SceneInteractor sceneInteractor, PowerInteractor powerInteractor) {
        this.scope = coroutineScope;
        this.repository = keyguardTransitionRepositoryImpl;
        this.sceneInteractor = sceneInteractor;
        this.powerInteractor = powerInteractor;
        Flow flow = keyguardTransitionRepositoryImpl.transitions;
        TransitionStep transitionStep = new TransitionStep((KeyguardState) null, (KeyguardState) null, 0.0f, (TransitionState) null, 31);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.transitionState = FlowExtKt.stateInTraced(flow, "KTF-transitionState", coroutineScope, startedEagerly, transitionStep);
        SafeFlow safeFlowPairwise = FlowKt.pairwise(sceneInteractor.transitionState);
        StateFlow stateFlow = sceneInteractor.transitionState;
        FlowExtKt.stateInTraced(safeFlowPairwise, "KTF-sceneTransitionPair", coroutineScope, startedEagerly, new WithPrev(stateFlow.getValue(), stateFlow.getValue()));
        SafeFlow safeFlowPairwise2 = FlowKt.pairwise(keyguardTransitionRepositoryImpl.transitions);
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$1 = new KeyguardTransitionInteractor$special$$inlined$map$1(1);
        keyguardTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowPairwise2;
        VarHandle.storeStoreFence();
        this.startedStepWithPrecedingStep = FlowExtKt.traceAs("KTF-startedStepWithPrecedingStep", kotlinx.coroutines.flow.FlowKt.shareIn(DebugSysProps.coroutineTracingEnabled ? kotlinx.coroutines.flow.FlowKt.flowOn(keyguardTransitionInteractor$special$$inlined$map$1, new CoroutineTraceName("KTF-startedStepWithPrecedingStep")) : keyguardTransitionInteractor$special$$inlined$map$1, coroutineScope, startedEagerly, 1));
        AbstractList abstractList = (AbstractList) KeyguardState.$ENTRIES;
        abstractList.getClass();
        AbstractList.IteratorImpl iteratorImpl = abstractList.new IteratorImpl();
        while (iteratorImpl.hasNext()) {
            getTransitionValueFlow((KeyguardState) iteratorImpl.next()).tryEmit(Float.valueOf(0.0f));
        }
        CoroutineTracingKt.launchTraced$default(this.scope, "KTF-transition-update", null, null, new AnonymousClass1(null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "KTF-update-canceled", null, null, new AnonymousClass2(null), 6);
        Flow flow2 = this.repository.transitions;
        int i = 0;
        KeyguardTransitionInteractor$special$$inlined$filter$2 keyguardTransitionInteractor$special$$inlined$filter$2 = new KeyguardTransitionInteractor$special$$inlined$filter$2(i);
        keyguardTransitionInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = flow2;
        VarHandle.storeStoreFence();
        this.startedKeyguardTransitionStep = FlowExtKt.stateInTraced(keyguardTransitionInteractor$special$$inlined$filter$2, "KTF-startedKeyguardTransitionStep", this.scope, startedEagerly, new TransitionStep((KeyguardState) null, (KeyguardState) null, 0.0f, (TransitionState) null, 31));
        ChannelFlowTransformLatest channelFlowTransformLatestMapLatest = kotlinx.coroutines.flow.FlowKt.mapLatest(this.repository.transitions, new KeyguardTransitionInteractor$currentKeyguardState$1(2, null));
        CoroutineScope coroutineScope2 = this.scope;
        KeyguardState keyguardState = KeyguardState.OFF;
        this.currentKeyguardState = FlowExtKt.stateInTraced(channelFlowTransformLatestMapLatest, "KTF-currentKeyguardState", coroutineScope2, startedEagerly, keyguardState);
        this.isInTransition = kotlinx.coroutines.flow.FlowKt.flowCombine(isInTransitionWhere(new KeyguardTransitionInteractor$$ExternalSyntheticLambda0(), new KeyguardTransitionInteractor$$ExternalSyntheticLambda0()), this.sceneInteractor.transitionState, new AnonymousClass3(3, null));
        Flow flow3 = this.repository.transitions;
        KeyguardTransitionInteractor$special$$inlined$filter$2 keyguardTransitionInteractor$special$$inlined$filter$22 = new KeyguardTransitionInteractor$special$$inlined$filter$2(3);
        keyguardTransitionInteractor$special$$inlined$filter$22.$this_unsafeTransform$inlined = flow3;
        VarHandle.storeStoreFence();
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$12 = new KeyguardTransitionInteractor$special$$inlined$map$1(i);
        keyguardTransitionInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = keyguardTransitionInteractor$special$$inlined$filter$22;
        VarHandle.storeStoreFence();
        this.finishedKeyguardState = FlowExtKt.stateInTraced(keyguardTransitionInteractor$special$$inlined$map$12, "KTF-finishedKeyguardState", this.scope, startedEagerly, keyguardState);
    }

    public final KeyguardState getCurrentState() {
        return (KeyguardState) CollectionsKt.last(this.currentKeyguardState.getReplayCache());
    }

    public final MutableSharedFlow getTransitionValueFlow(KeyguardState keyguardState) {
        Map map = this.transitionValueCache;
        Object objTraceAs = map.get(keyguardState);
        if (objTraceAs == null) {
            SharedFlowImpl sharedFlowImplMutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 2, BufferOverflow.DROP_OLDEST);
            objTraceAs = FlowExtKt.traceAs("KTF-" + keyguardState.name(), (MutableSharedFlow) sharedFlowImplMutableSharedFlow);
            map.put(keyguardState, objTraceAs);
        }
        return (MutableSharedFlow) objTraceAs;
    }

    public final Flow isFinishedIn(KeyguardState keyguardState) {
        keyguardState.checkValidState();
        KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1 keyguardTransitionInteractor$isFinishedIn$$inlined$map$1 = new KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1(0);
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$this_unsafeTransform$inlined = this.finishedKeyguardState;
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$state$inlined = keyguardState;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$isFinishedIn$$inlined$map$1);
    }

    public final Flow isFinishedInStateWhere(Function1 function1) {
        KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1 keyguardTransitionInteractor$isFinishedIn$$inlined$map$1 = new KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1(1);
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$this_unsafeTransform$inlined = this.finishedKeyguardState;
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$state$inlined = function1;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$isFinishedIn$$inlined$map$1);
    }

    public final Flow isInTransition(Edge edge, Edge.StateToState stateToState) {
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(FlowExtKt.traceAs(kotlinx.coroutines.flow.FlowKt.onStart(kotlinx.coroutines.flow.FlowKt.mapLatest(transition(stateToState == null ? edge : stateToState), new AnonymousClass6(2, null)), new AnonymousClass7(2, null)), "isInTransition-" + edge + "-" + stateToState));
    }

    public final Flow isInTransitionWhere(Function1 function1, Function1 function12) {
        Flow flow = this.repository.transitions;
        KeyguardTransitionInteractor$special$$inlined$filter$2 keyguardTransitionInteractor$special$$inlined$filter$2 = new KeyguardTransitionInteractor$special$$inlined$filter$2(2);
        keyguardTransitionInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(kotlinx.coroutines.flow.FlowKt.mapLatest(keyguardTransitionInteractor$special$$inlined$filter$2, new AnonymousClass4(function1, function12, null)));
    }

    public final Flow transition(Edge edge) {
        edge.getClass();
        if (edge instanceof Edge.StateToState) {
            Edge.StateToState stateToState = (Edge.StateToState) edge;
            Edge.verifyValidKeyguardStates(stateToState.from, stateToState.to);
        } else if (edge instanceof Edge.ContentToState) {
            Edge.verifyValidKeyguardStates(null, ((Edge.ContentToState) edge).to);
        } else {
            if (!(edge instanceof Edge.StateToContent)) {
                throw new NoWhenBranchMatchedException();
            }
            Edge.verifyValidKeyguardStates(((Edge.StateToContent) edge).from, null);
        }
        Edge.StateToState stateToState2 = (Edge.StateToState) edge;
        Map map = this.transitionMap;
        Object objTraceAs = map.get(stateToState2);
        if (objTraceAs == null) {
            SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 10, BufferOverflow.DROP_OLDEST, 1);
            objTraceAs = FlowExtKt.traceAs("KTF-" + stateToState2.from + "-to-" + stateToState2.to, (MutableSharedFlow) sharedFlowImplMutableSharedFlow$default);
            map.put(stateToState2, objTraceAs);
        }
        return (Flow) objTraceAs;
    }
}
