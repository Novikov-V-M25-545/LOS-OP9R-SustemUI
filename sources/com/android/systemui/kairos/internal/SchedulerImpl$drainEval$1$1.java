package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.LogIndent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SchedulerImpl$drainEval$1$1 implements Function2 {
    public /* synthetic */ EvalScope $evalScope;
    public /* synthetic */ Network $network;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((LogIndent) obj).getClass();
        MuxNode muxNode = (MuxNode) obj2;
        Network network = this.$network;
        EvalScope evalScope = this.$evalScope;
        muxNode.markedForEvaluation = false;
        muxNode.visit(evalScope);
        network.deferScopeImpl.drainDeferrals();
        return Unit.INSTANCE;
    }
}
