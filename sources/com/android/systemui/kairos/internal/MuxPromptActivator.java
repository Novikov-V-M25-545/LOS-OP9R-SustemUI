package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxPromptActivator implements MuxActivator {
    public Function1 getPatches;
    public Function1 getStorage;
    public NameData nameData;
    public MutableMapK.Factory storeFactory;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    @Override // com.android.systemui.kairos.internal.MuxActivator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair activate(com.android.systemui.kairos.internal.EvalScope r4, com.android.systemui.kairos.internal.MuxLifecycle r5) {
        /*
            r3 = this;
            com.android.systemui.kairos.internal.MuxPromptNode r0 = new com.android.systemui.kairos.internal.MuxPromptNode
            com.android.systemui.kairos.util.NameData r1 = r3.nameData
            r0.<init>(r1, r5)
            r0.spec = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlin.jvm.functions.Function1 r5 = r3.getStorage
            com.android.systemui.kairos.internal.store.MutableMapK$Factory r1 = r3.storeFactory
            com.android.systemui.kairos.internal.MuxKt.initializeUpstream(r0, r4, r5, r1)
            com.android.systemui.kairos.internal.MuxPromptNode$PatchNode r5 = new com.android.systemui.kairos.internal.MuxPromptNode$PatchNode
            r5.<init>()
            r5.this$0 = r0
            com.android.systemui.kairos.internal.Schedulable$N r1 = new com.android.systemui.kairos.internal.Schedulable$N
            r1.<init>(r5)
            r5.schedulable = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlin.jvm.functions.Function1 r3 = r3.getPatches
            java.lang.Object r3 = r3.invoke(r4)
            com.android.systemui.kairos.internal.EventsImpl r3 = (com.android.systemui.kairos.internal.EventsImpl) r3
            com.android.systemui.kairos.internal.ActivationResult r3 = r3.activate(r4, r1)
            if (r3 == 0) goto L46
            com.android.systemui.kairos.internal.NodeConnection r1 = r3.connection
            boolean r3 = r3.needsEval
            r5.upstream = r1
            r0.patches = r5
            if (r3 == 0) goto L46
            com.android.systemui.kairos.internal.PullNode r3 = r1.directUpstream
            java.lang.Object r3 = r3.getPushEvent(r4)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r0.patchData = r3
        L46:
            com.android.systemui.kairos.internal.store.MutableMapK r3 = r0.switchedIn
            r5 = 0
            if (r3 == 0) goto L4c
            goto L4d
        L4c:
            r3 = r5
        L4d:
            com.android.systemui.kairos.internal.MuxKt$initializeDepth$1 r1 = new com.android.systemui.kairos.internal.MuxKt$initializeDepth$1
            r1.<init>()
            r1.$this_initializeDepth = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.forEach(r1)
            com.android.systemui.kairos.internal.MuxPromptNode$PatchNode r3 = r0.patches
            com.android.systemui.kairos.internal.DepthTracker r1 = r0.depthTracker
            if (r3 == 0) goto L91
            com.android.systemui.kairos.internal.NodeConnection r3 = r3.upstream
            if (r3 == 0) goto L65
            goto L66
        L65:
            r3 = r5
        L66:
            if (r3 == 0) goto L91
            com.android.systemui.kairos.internal.PushNode r3 = r3.schedulerUpstream
            com.android.systemui.kairos.internal.DepthTracker r2 = r3.getDepthTracker()
            boolean r2 = r2.snapshotIsDirect
            if (r2 == 0) goto L7c
            com.android.systemui.kairos.internal.DepthTracker r3 = r3.getDepthTracker()
            int r3 = r3.snapshotDirectDepth
            r1.addDirectUpstream(r3, r5)
            goto L91
        L7c:
            com.android.systemui.kairos.internal.DepthTracker r2 = r3.getDepthTracker()
            int r2 = r2.snapshotIndirectDepth
            r1.addIndirectUpstream(r2, r5)
            com.android.systemui.kairos.internal.DepthTracker r3 = r3.getDepthTracker()
            androidx.collection.MutableScatterSet r3 = r3.getSnapshotIndirectRoots()
            r2 = 2
            com.android.systemui.kairos.internal.DepthTracker.updateIndirectRoots$default(r1, r3, r5, r5, r2)
        L91:
            r1.reset(r5)
            java.lang.Iterable r3 = r0.patchData
            if (r3 != 0) goto La4
            com.android.systemui.kairos.internal.store.MutableMapK r3 = r0.upstreamData
            if (r3 == 0) goto L9d
            goto L9e
        L9d:
            r3 = r5
        L9e:
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto Lab
        La4:
            com.android.systemui.kairos.internal.SchedulerImpl r3 = r4.getScheduler()
            r1.schedule(r3, r0)
        Lab:
            com.android.systemui.kairos.internal.MuxPromptNode$PatchNode r3 = r0.patches
            if (r3 != 0) goto Lbc
            com.android.systemui.kairos.internal.store.MutableMapK r3 = r0.switchedIn
            if (r3 == 0) goto Lb4
            goto Lb5
        Lb4:
            r3 = r5
        Lb5:
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto Lbc
            return r5
        Lbc:
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.MuxPromptActivator.activate(com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.MuxLifecycle):kotlin.Pair");
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
