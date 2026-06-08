package com.android.systemui.kairos.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GraphKt {
    public static final DepthTracker InputTracker;

    static {
        DepthTracker depthTracker = new DepthTracker();
        depthTracker.snapshotIsDirect = true;
        InputTracker = depthTracker;
    }

    public static final boolean isEmpty(DownstreamSet downstreamSet) {
        return downstreamSet.nodes.isEmpty() && downstreamSet.outputs.isEmpty() && downstreamSet.muxMovers.isEmpty() && downstreamSet.stateWriters.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean scheduleAll(com.android.systemui.kairos.internal.DownstreamSet r23, com.android.systemui.kairos.internal.EvalScope r24) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.GraphKt.scheduleAll(com.android.systemui.kairos.internal.DownstreamSet, com.android.systemui.kairos.internal.EvalScope):boolean");
    }
}
