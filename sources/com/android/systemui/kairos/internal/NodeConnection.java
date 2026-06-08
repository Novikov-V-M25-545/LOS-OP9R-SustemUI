package com.android.systemui.kairos.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NodeConnection {
    public final PullNode directUpstream;
    public final PushNode schedulerUpstream;

    public NodeConnection(PullNode pullNode, PushNode pushNode) {
        this.directUpstream = pullNode;
        this.schedulerUpstream = pushNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NodeConnection)) {
            return false;
        }
        NodeConnection nodeConnection = (NodeConnection) obj;
        return Intrinsics.areEqual(this.directUpstream, nodeConnection.directUpstream) && Intrinsics.areEqual(this.schedulerUpstream, nodeConnection.schedulerUpstream);
    }

    public final int hashCode() {
        return this.schedulerUpstream.hashCode() + (this.directUpstream.hashCode() * 31);
    }

    public final String toString() {
        return "NodeConnection(directUpstream=" + this.directUpstream + ", schedulerUpstream=" + this.schedulerUpstream + ")";
    }
}
