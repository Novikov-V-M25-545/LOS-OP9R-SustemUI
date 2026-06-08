package com.android.systemui.qs.pipeline.data.repository;

import android.database.ContentObserver;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class UserAutoAddRepository$startFlowCollections$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ StateFlow $autoAdded;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserAutoAddRepository this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ StateFlow $autoAdded;
        int label;
        final /* synthetic */ UserAutoAddRepository this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C02711 implements FlowCollector {
            public /* synthetic */ UserAutoAddRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                Object objAccess$store = UserAutoAddRepository.access$store(this.this$0, (Set) obj, continuation);
                return objAccess$store == CoroutineSingletons.COROUTINE_SUSPENDED ? objAccess$store : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserAutoAddRepository userAutoAddRepository, Continuation continuation, StateFlow stateFlow) {
            super(2, continuation);
            this.$autoAdded = stateFlow;
            this.this$0 = userAutoAddRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation, this.$autoAdded);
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
                StateFlow stateFlow = this.$autoAdded;
                UserAutoAddRepository userAutoAddRepository = this.this$0;
                C02711 c02711 = new C02711();
                c02711.this$0 = userAutoAddRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlow.collect(c02711, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StateFlow $autoAdded;
        int label;
        final /* synthetic */ UserAutoAddRepository this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ UserAutoAddRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UserAutoAddRepository userAutoAddRepository, Continuation continuation) {
                super(2, continuation);
                this.this$0 = userAutoAddRepository;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v1, types: [android.database.ContentObserver, com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1$2$1$observer$1] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ?? r7 = new ContentObserver() { // from class: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1$2$1$observer$1
                        {
                            super(null);
                        }

                        @Override // android.database.ContentObserver
                        public final void onChange(boolean z) {
                            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Unit.INSTANCE);
                        }
                    };
                    UserAutoAddRepository userAutoAddRepository = this.this$0;
                    userAutoAddRepository.secureSettings.registerContentObserverForUserSync("qs_auto_tiles", r7, userAutoAddRepository.userId);
                    UserAutoAddRepository userAutoAddRepository2 = this.this$0;
                    UserAutoAddRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0 userAutoAddRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0 = new UserAutoAddRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0();
                    userAutoAddRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0.f$0 = userAutoAddRepository2;
                    userAutoAddRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0.f$1 = r7;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, userAutoAddRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ StateFlow $autoAdded;
            public /* synthetic */ UserAutoAddRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objAccess$store;
                Set set = (Set) this.$autoAdded.getValue();
                return (Intrinsics.areEqual((Set) obj, set) || (objAccess$store = UserAutoAddRepository.access$store(this.this$0, set, continuation)) != CoroutineSingletons.COROUTINE_SUSPENDED) ? Unit.INSTANCE : objAccess$store;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserAutoAddRepository userAutoAddRepository, Continuation continuation, StateFlow stateFlow) {
            super(2, continuation);
            this.this$0 = userAutoAddRepository;
            this.$autoAdded = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation, this.$autoAdded);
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
                Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(this.this$0, null));
                UserAutoAddRepository userAutoAddRepository = this.this$0;
                UserAutoAddRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1 userAutoAddRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1 = new UserAutoAddRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1();
                userAutoAddRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
                userAutoAddRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1.this$0 = userAutoAddRepository;
                VarHandle.storeStoreFence();
                Flow flowFlowOn = FlowKt.flowOn(userAutoAddRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1, userAutoAddRepository.bgDispatcher);
                StateFlow stateFlow = this.$autoAdded;
                UserAutoAddRepository userAutoAddRepository2 = this.this$0;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$autoAdded = stateFlow;
                anonymousClass3.this$0 = userAutoAddRepository2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowFlowOn.collect(anonymousClass3, this) == coroutineSingletons) {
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
    public UserAutoAddRepository$startFlowCollections$1(UserAutoAddRepository userAutoAddRepository, Continuation continuation, StateFlow stateFlow) {
        super(2, continuation);
        this.$autoAdded = stateFlow;
        this.this$0 = userAutoAddRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserAutoAddRepository$startFlowCollections$1 userAutoAddRepository$startFlowCollections$1 = new UserAutoAddRepository$startFlowCollections$1(this.this$0, continuation, this.$autoAdded);
        userAutoAddRepository$startFlowCollections$1.L$0 = obj;
        return userAutoAddRepository$startFlowCollections$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        UserAutoAddRepository$startFlowCollections$1 userAutoAddRepository$startFlowCollections$1 = (UserAutoAddRepository$startFlowCollections$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        userAutoAddRepository$startFlowCollections$1.invokeSuspend(unit);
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
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.this$0, null, this.$autoAdded), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, null, this.$autoAdded), 7);
        return Unit.INSTANCE;
    }
}
