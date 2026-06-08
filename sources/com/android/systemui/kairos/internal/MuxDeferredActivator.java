package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxDeferredActivator implements MuxActivator {
    public Function1 getPatches;
    public Function1 getStorage;
    public NameData nameData;
    public MutableMapK.Factory storeFactory;

    @Override // com.android.systemui.kairos.internal.MuxActivator
    public final Pair activate(EvalScope evalScope, MuxLifecycle muxLifecycle) {
        MuxDeferredNode muxDeferredNode = new MuxDeferredNode(this.nameData, muxLifecycle);
        muxDeferredNode.spec = this;
        Schedulable.M m = new Schedulable.M();
        m.muxMover = muxDeferredNode;
        VarHandle.storeStoreFence();
        muxDeferredNode.schedulable = m;
        VarHandle.storeStoreFence();
        MuxKt.initializeUpstream(muxDeferredNode, evalScope, this.getStorage, this.storeFactory);
        MutableMapK mutableMapK = muxDeferredNode.switchedIn;
        if (mutableMapK == null) {
            mutableMapK = null;
        }
        MuxKt$initializeDepth$1 muxKt$initializeDepth$1 = new MuxKt$initializeDepth$1();
        muxKt$initializeDepth$1.$this_initializeDepth = muxDeferredNode;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(muxKt$initializeDepth$1);
        DepthTracker depthTracker = muxDeferredNode.depthTracker;
        depthTracker.setIsIndirectRoot(true);
        depthTracker.reset(muxDeferredNode);
        MutableMapK mutableMapK2 = muxDeferredNode.upstreamData;
        if (!(mutableMapK2 != null ? mutableMapK2 : null).isEmpty()) {
            depthTracker.schedule(evalScope.getScheduler(), muxDeferredNode);
        }
        MuxDeferredActivator$$ExternalSyntheticLambda0 muxDeferredActivator$$ExternalSyntheticLambda0 = new MuxDeferredActivator$$ExternalSyntheticLambda0();
        muxDeferredActivator$$ExternalSyntheticLambda0.f$0 = this;
        muxDeferredActivator$$ExternalSyntheticLambda0.f$1 = evalScope;
        muxDeferredActivator$$ExternalSyntheticLambda0.f$2 = muxDeferredNode;
        VarHandle.storeStoreFence();
        return new Pair(muxDeferredNode, muxDeferredActivator$$ExternalSyntheticLambda0);
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
