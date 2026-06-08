package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import com.android.systemui.kairos.internal.MuxNode;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxKt$initializeDepth$1 implements BiConsumer {
    public /* synthetic */ MuxNode $this_initializeDepth;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        NodeConnection nodeConnection = ((MuxNode.BranchNode) obj2).upstream;
        if (nodeConnection == null) {
            nodeConnection = null;
        }
        PushNode pushNode = nodeConnection.schedulerUpstream;
        if (pushNode.getDepthTracker().snapshotIsDirect) {
            this.$this_initializeDepth.depthTracker.addDirectUpstream(pushNode.getDepthTracker().snapshotDirectDepth, null);
            return;
        }
        this.$this_initializeDepth.depthTracker.addIndirectUpstream(pushNode.getDepthTracker().snapshotIndirectDepth, null);
        DepthTracker depthTracker = this.$this_initializeDepth.depthTracker;
        MutableScatterSet snapshotIndirectRoots = pushNode.getDepthTracker().getSnapshotIndirectRoots();
        MuxNode muxNode = this.$this_initializeDepth;
        DepthTracker.updateIndirectRoots$default(depthTracker, snapshotIndirectRoots, null, muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null, 2);
    }
}
