package com.android.systemui.kairos.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EvalScopeImplKt$special$$inlined$EventsImplCheap$1 implements EventsImpl {
    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        AlwaysNode alwaysNode = AlwaysNode.INSTANCE;
        return new ActivationResult(new NodeConnection(alwaysNode, alwaysNode), true);
    }
}
