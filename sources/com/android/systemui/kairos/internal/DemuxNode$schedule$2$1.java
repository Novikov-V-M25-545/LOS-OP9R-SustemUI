package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.DemuxNode;
import java.util.function.BiConsumer;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DemuxNode$schedule$2$1 implements BiConsumer {
    public /* synthetic */ EvalScope $evalScope;
    public /* synthetic */ DemuxNode this$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        if (this.this$0.branchNodeByKey.containsKey(obj)) {
            DemuxNode.BranchNode branchNode = (DemuxNode.BranchNode) MapsKt.getValue(this.this$0.branchNodeByKey, obj);
            EvalScope evalScope = this.$evalScope;
            if (GraphKt.scheduleAll(branchNode.downstreamSet, evalScope)) {
                return;
            }
            evalScope.scheduleDeactivation(branchNode);
        }
    }
}
