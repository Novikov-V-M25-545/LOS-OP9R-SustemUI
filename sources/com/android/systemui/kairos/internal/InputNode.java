package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputNode implements PushNode {
    public final Function1 activate;
    public final AtomicBoolean activated;
    public final Function0 deactivate;
    public final DownstreamSet downstreamSet;
    public final NameData nameData;
    public final TransactionCache transactionCache;

    public InputNode(NameData nameData, Function1 function1, Function0 function0) {
        this.nameData = nameData;
        this.activate = function1;
        this.deactivate = function0;
        TaggingKt.forceInit(nameData);
        this.downstreamSet = new DownstreamSet();
        this.activated = new AtomicBoolean(false);
        this.transactionCache = new TransactionCache();
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void deactivateIfNeeded() {
        if (GraphKt.isEmpty(this.downstreamSet) && this.activated.getAndSet(false)) {
            this.deactivate.invoke();
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final DepthTracker getDepthTracker() {
        return GraphKt.InputTracker;
    }

    @Override // com.android.systemui.kairos.internal.PullNode
    public final Object getPushEvent(EvalScope evalScope) {
        return this.transactionCache.getCurrentValue(evalScope);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstream(Schedulable.N n) {
        this.downstreamSet.remove(n);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable) {
        DownstreamSet downstreamSet = this.downstreamSet;
        downstreamSet.remove(schedulable);
        if (GraphKt.isEmpty(downstreamSet) && this.activated.getAndSet(false)) {
            this.deactivate.invoke();
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void scheduleDeactivationIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            evalScope.scheduleDeactivation(this);
        }
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
