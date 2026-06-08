package com.android.systemui.kairos.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputsKt$activated$$inlined$EventsImplCheap$1 implements EventsImpl {
    public /* synthetic */ InputNode $this_activated$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        InputNode inputNode = this.$this_activated$inlined;
        DownstreamSet downstreamSet = inputNode.downstreamSet;
        boolean zIsEmpty = GraphKt.isEmpty(downstreamSet);
        downstreamSet.add(schedulable);
        if (zIsEmpty && !inputNode.activated.getAndSet(true)) {
            inputNode.activate.invoke(evalScope);
        }
        return new ActivationResult(new NodeConnection(inputNode, inputNode), inputNode.transactionCache.epoch == evalScope.getEpoch());
    }
}
