package com.android.systemui.util.kotlin;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class JavaAdapter {
    public final CoroutineScope applicationScope;
    public final CoroutineScope backgroundScope;

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.JavaAdapter$alwaysCollectFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer $consumer;
        final /* synthetic */ Flow $flow;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.util.kotlin.JavaAdapter$alwaysCollectFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C04911 implements FlowCollector {
            public /* synthetic */ Consumer $consumer;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.$consumer.accept(obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.$flow = flow;
            this.$consumer = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$flow, this.$consumer, continuation);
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
                Flow flow = this.$flow;
                Consumer consumer = this.$consumer;
                C04911 c04911 = new C04911();
                c04911.$consumer = consumer;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c04911, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.JavaAdapter$callSuspend$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08321 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $arg;
        final /* synthetic */ Function1 $onCancel;
        final /* synthetic */ Function1 $onFailure;
        final /* synthetic */ Function1 $onSuccess;
        final /* synthetic */ Function2 $suspendFunction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08321(Function2 function2, Object obj, Function1 function1, Function1 function12, Function1 function13, Continuation continuation) {
            super(2, continuation);
            this.$suspendFunction = function2;
            this.$arg = obj;
            this.$onCancel = function1;
            this.$onFailure = function12;
            this.$onSuccess = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C08321(this.$suspendFunction, this.$arg, this.$onCancel, this.$onFailure, this.$onSuccess, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08321) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.jvm.functions.Function1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$suspendFunction;
                    Object obj2 = this.$arg;
                    this.label = 1;
                    obj = function2.invoke(obj2, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this = this.$onSuccess;
                this.invoke(obj);
                return unit;
            } catch (CancellationException e) {
                this.$onCancel.invoke(e);
                return unit;
            } catch (Throwable th) {
                this.$onFailure.invoke(th);
                return unit;
            }
        }
    }

    public JavaAdapter(CoroutineScope coroutineScope, CoroutineScope coroutineScope2) {
        this.applicationScope = coroutineScope;
        this.backgroundScope = coroutineScope2;
    }

    public final void alwaysCollectFlow(Flow flow, Consumer consumer) {
        alwaysCollectFlow(this.applicationScope, flow, consumer);
    }

    public final void callSuspend(Function2 function2, Object obj, Function1 function1, Function1 function12, Function1 function13) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C08321(function2, obj, function12, function13, function1, null), 7);
    }

    public static Job alwaysCollectFlow(CoroutineScope coroutineScope, Flow flow, Consumer consumer) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(flow, consumer, null), 7);
    }
}
