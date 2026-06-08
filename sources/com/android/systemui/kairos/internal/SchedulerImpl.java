package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.LogIndent;
import java.lang.invoke.VarHandle;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SchedulerImpl {
    public final Function1 enqueue;
    public final PriorityQueue scheduledQ = new PriorityQueue(new SchedulerImpl$special$$inlined$compareBy$1());

    public SchedulerImpl(Function1 function1) {
        this.enqueue = function1;
    }

    public final void drainCompact$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos() {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        while (!this.scheduledQ.isEmpty()) {
            Pair pair = (Pair) this.scheduledQ.peek();
            if (pair == null) {
                throw new IllegalStateException("Unexpected empty scheduler");
            }
            SchedulerImpl$drain$1 schedulerImpl$drain$1 = new SchedulerImpl$drain$1(((Number) pair.getFirst()).intValue(), this, ref$IntRef);
            LogIndent logIndent = new LogIndent();
            VarHandle.storeStoreFence();
            SchedulerImpl$drainCompact$1$1 schedulerImpl$drainCompact$1$1 = new SchedulerImpl$drainCompact$1$1();
            schedulerImpl$drainCompact$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            schedulerImpl$drain$1.invoke(logIndent, schedulerImpl$drainCompact$1$1);
        }
    }

    public final void drainEval$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos(Network network, EvalScope evalScope) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        while (!this.scheduledQ.isEmpty()) {
            Pair pair = (Pair) this.scheduledQ.peek();
            if (pair == null) {
                throw new IllegalStateException("Unexpected empty scheduler");
            }
            SchedulerImpl$drain$1 schedulerImpl$drain$1 = new SchedulerImpl$drain$1(((Number) pair.getFirst()).intValue(), this, ref$IntRef);
            LogIndent logIndent = new LogIndent();
            VarHandle.storeStoreFence();
            SchedulerImpl$drainEval$1$1 schedulerImpl$drainEval$1$1 = new SchedulerImpl$drainEval$1$1();
            schedulerImpl$drainEval$1$1.$network = network;
            schedulerImpl$drainEval$1$1.$evalScope = evalScope;
            VarHandle.storeStoreFence();
            schedulerImpl$drain$1.invoke(logIndent, schedulerImpl$drainEval$1$1);
            network.compactor.drainCompact$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos();
        }
    }
}
