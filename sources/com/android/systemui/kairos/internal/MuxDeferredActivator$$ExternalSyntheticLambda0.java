package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.Schedulable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MuxDeferredActivator$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MuxDeferredActivator f$0;
    public /* synthetic */ EvalScope f$1;
    public /* synthetic */ MuxDeferredNode f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MuxDeferredActivator muxDeferredActivator = this.f$0;
        EvalScope evalScope = this.f$1;
        MuxDeferredNode muxDeferredNode = this.f$2;
        EventsImpl eventsImpl = (EventsImpl) muxDeferredActivator.getPatches.invoke(evalScope);
        Schedulable.M m = muxDeferredNode.schedulable;
        DepthTracker depthTracker = muxDeferredNode.depthTracker;
        ActivationResult activationResultActivate = eventsImpl.activate(evalScope, m);
        boolean z = false;
        if (activationResultActivate == null) {
            depthTracker.setIsIndirectRoot(false);
            depthTracker.reset(muxDeferredNode);
        } else {
            NodeConnection nodeConnection = activationResultActivate.connection;
            boolean z2 = activationResultActivate.needsEval;
            muxDeferredNode.patches = nodeConnection;
            PushNode pushNode = nodeConnection.schedulerUpstream;
            if (!pushNode.getDepthTracker().snapshotIsDirect && (depthTracker.setIsIndirectRoot(false) | depthTracker.addIndirectUpstream(pushNode.getDepthTracker().snapshotIndirectDepth, null) | DepthTracker.updateIndirectRoots$default(depthTracker, pushNode.getDepthTracker().getSnapshotIndirectRoots(), null, muxDeferredNode, 2))) {
                depthTracker.schedule(evalScope.getScheduler(), muxDeferredNode);
            }
            if (z2) {
                muxDeferredNode.patchData = (Iterable) nodeConnection.directUpstream.getPushEvent(evalScope);
                evalScope.scheduleMuxMover(muxDeferredNode);
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
