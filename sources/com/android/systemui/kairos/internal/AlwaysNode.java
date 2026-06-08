package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.Schedulable;
import kotlin.Unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlwaysNode implements PushNode {
    public static final AlwaysNode INSTANCE = new AlwaysNode();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof AlwaysNode);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final DepthTracker getDepthTracker() {
        return GraphKt.InputTracker;
    }

    @Override // com.android.systemui.kairos.internal.PullNode
    public final /* bridge */ /* synthetic */ Object getPushEvent(EvalScope evalScope) {
        return Unit.INSTANCE;
    }

    public final int hashCode() {
        return 1518855222;
    }

    public final String toString() {
        return "AlwaysNode";
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void deactivateIfNeeded() {
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstream(Schedulable.N n) {
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable) {
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void scheduleDeactivationIfNeeded(EvalScope evalScope) {
    }
}
