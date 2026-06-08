package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface SchedulableNode {
    void adjustDirectUpstream(SchedulerImpl schedulerImpl, int i, int i2);

    void adjustIndirectUpstream(SchedulerImpl schedulerImpl, int i, int i2, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2);

    void moveDirectUpstreamToIndirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl);

    void moveIndirectUpstreamToDirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl);

    void removeDirectUpstream(SchedulerImpl schedulerImpl, int i);

    void removeIndirectUpstream(SchedulerImpl schedulerImpl, int i, MutableScatterSet mutableScatterSet);

    void schedule(EvalScope evalScope);
}
