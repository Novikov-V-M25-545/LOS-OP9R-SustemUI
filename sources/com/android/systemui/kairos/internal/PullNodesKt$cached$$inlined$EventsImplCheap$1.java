package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PullNodesKt$cached$$inlined$EventsImplCheap$1 implements EventsImpl {
    public /* synthetic */ TransactionCache $key$inlined;
    public /* synthetic */ NameData $nameData$inlined;
    public /* synthetic */ EventsImpl $this_cached$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = this.$this_cached$inlined.activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnection = activationResultActivate.connection;
        boolean z = activationResultActivate.needsEval;
        NameData nameData = this.$nameData$inlined;
        TransactionCache transactionCache = this.$key$inlined;
        PullNode pullNode = nodeConnection.directUpstream;
        CachedNode cachedNode = new CachedNode();
        cachedNode.nameData = nameData;
        cachedNode.transactionCache = transactionCache;
        cachedNode.upstream = pullNode;
        TaggingKt.forceInit(nameData);
        VarHandle.storeStoreFence();
        return new ActivationResult(new NodeConnection(cachedNode, nodeConnection.schedulerUpstream), z);
    }
}
