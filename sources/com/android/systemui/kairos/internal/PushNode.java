package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.Schedulable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PushNode extends PullNode {
    void deactivateIfNeeded();

    DepthTracker getDepthTracker();

    void removeDownstream(Schedulable.N n);

    void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable);

    void scheduleDeactivationIfNeeded(EvalScope evalScope);
}
