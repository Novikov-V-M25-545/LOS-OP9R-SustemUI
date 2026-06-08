package com.android.systemui.kairos.internal;

import android.os.Trace;
import com.android.systemui.kairos.internal.Output;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class Network$runInputScheduler$3$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ EvalScopeImpl $evalScope;
    final /* synthetic */ int $this_logDurationCoroutine;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Network this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Network$runInputScheduler$3$3(Network network, int i, EvalScopeImpl evalScopeImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = network;
        this.$this_logDurationCoroutine = i;
        this.$evalScope = evalScopeImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Network$runInputScheduler$3$3 network$runInputScheduler$3$3 = new Network$runInputScheduler$3$3(this.this$0, this.$this_logDurationCoroutine, this.$evalScope, continuation);
        network$runInputScheduler$3$3.L$0 = obj;
        return network$runInputScheduler$3$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Network$runInputScheduler$3$3 network$runInputScheduler$3$3 = (Network$runInputScheduler$3$3) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        network$runInputScheduler$3$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Network network = this.this$0;
        EvalScopeImpl evalScopeImpl = this.$evalScope;
        network.getClass();
        String str = Trace.isTagEnabled(4096L) ? "traverse network" : null;
        boolean z4 = str != null;
        if (z4) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        do {
            try {
                String str2 = Trace.isTagEnabled(4096L) ? "drain scheduler" : null;
                z = str2 != null;
                if (z) {
                    str2.getClass();
                    Trace.traceBegin(4096L, str2);
                }
                try {
                    network.scheduler.drainEval$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos(network, evalScopeImpl);
                    String str3 = Trace.isTagEnabled(4096L) ? "drain sync outputs" : null;
                    z2 = str3 != null;
                    if (z2) {
                        str3.getClass();
                        Trace.traceBegin(4096L, str3);
                    }
                    try {
                        ArrayDeque arrayDeque = network.fastOutputs;
                        if (!arrayDeque.isEmpty()) {
                            while (true) {
                                Output output = (Output) (arrayDeque.isEmpty() ? null : arrayDeque.removeFirst());
                                if (output == null) {
                                    z3 = true;
                                    break;
                                }
                                Object obj2 = output.result;
                                Output.NoResult noResult = Output.NoResult.INSTANCE;
                                if (obj2 == noResult) {
                                    throw new IllegalStateException("output visited with null upstream result");
                                }
                                output.result = noResult;
                                output.onEmit.invoke(evalScopeImpl, obj2);
                            }
                        } else {
                            z3 = false;
                        }
                        network.deferScopeImpl.drainDeferrals();
                        if (z2) {
                            Trace.traceEnd(4096L);
                        }
                    } finally {
                        if (z2) {
                            Trace.traceEnd(4096L);
                        }
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            } catch (Throwable th) {
                if (z4) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        } while (z3);
        if (z4) {
            Trace.traceEnd(4096L);
        }
        if (!network.outputsByDispatcher.isEmpty()) {
            HashMap map = network.outputsByDispatcher;
            Network$evalLaunchedOutputs$1 network$evalLaunchedOutputs$1 = new Network$evalLaunchedOutputs$1();
            network$evalLaunchedOutputs$1.$coroutineScope = coroutineScope;
            VarHandle.storeStoreFence();
            map.forEach(network$evalLaunchedOutputs$1);
            network.outputsByDispatcher.clear();
        }
        network.transactionStore.storage.clear();
        network.epoch++;
        String str4 = Trace.isTagEnabled(4096L) ? "deferred moves" : null;
        boolean z5 = str4 != null;
        if (z5) {
            str4.getClass();
            Trace.traceBegin(4096L, str4);
        }
        try {
            Network.access$evalMuxMovers(network, evalScopeImpl);
            network.deferScopeImpl.drainDeferrals();
            if (z5) {
                Trace.traceEnd(4096L);
            }
            String str5 = Trace.isTagEnabled(4096L) ? "compact depths" : null;
            z = str5 != null;
            if (z) {
                str5.getClass();
                Trace.traceBegin(4096L, str5);
            }
            try {
                network.scheduler.drainCompact$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
                network.compactor.drainCompact$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
                if (z) {
                    Trace.traceEnd(4096L);
                }
                String str6 = Trace.isTagEnabled(4096L) ? "deactivations" : null;
                z2 = str6 != null;
                if (z2) {
                    str6.getClass();
                    Trace.traceBegin(4096L, str6);
                }
                try {
                    Network.access$evalDeactivations(network);
                    return Unit.INSTANCE;
                } finally {
                    if (z2) {
                        Trace.traceEnd(4096L);
                    }
                }
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        } finally {
            if (z5) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
