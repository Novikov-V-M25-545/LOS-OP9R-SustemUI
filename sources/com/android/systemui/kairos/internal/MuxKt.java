package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxNode;
import com.android.systemui.kairos.internal.MuxNode.BranchNode;
import com.android.systemui.kairos.internal.store.MutableMapK;
import java.util.Iterator;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MuxKt {
    public static final void initializeUpstream(MuxNode muxNode, EvalScope evalScope, Function1 function1, MutableMapK.Factory factory) {
        Iterable iterable = (Iterable) function1.invoke(evalScope);
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            EventsImpl eventsImpl = (EventsImpl) entry.getValue();
            MuxNode.BranchNode branchNode = muxNode.new BranchNode(key);
            ActivationResult activationResultActivate = eventsImpl.activate(evalScope, branchNode.schedulable);
            if (activationResultActivate != null) {
                NodeConnection nodeConnection = activationResultActivate.connection;
                boolean z = activationResultActivate.needsEval;
                branchNode.upstream = nodeConnection;
                triple = new Triple(key, branchNode, z ? nodeConnection.directUpstream : null);
            }
            listBuilderCreateListBuilder.add(triple);
        }
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        muxNode.switchedIn = factory.create(Integer.valueOf(listBuilderBuild.getSize()));
        muxNode.upstreamData = factory.create(Integer.valueOf(listBuilderBuild.getSize()));
        int size = listBuilderBuild.getSize();
        for (int i = 0; i < size; i++) {
            Triple triple = (Triple) listBuilderBuild.get(i);
            if (triple != null) {
                Object objComponent1 = triple.component1();
                MuxNode.BranchNode branchNode2 = (MuxNode.BranchNode) triple.component2();
                PullNode pullNode = (PullNode) triple.component3();
                MutableMapK mutableMapK = muxNode.switchedIn;
                if (mutableMapK == null) {
                    mutableMapK = null;
                }
                mutableMapK.put(objComponent1, branchNode2);
                if (pullNode != null) {
                    MutableMapK mutableMapK2 = muxNode.upstreamData;
                    if (mutableMapK2 == null) {
                        mutableMapK2 = null;
                    }
                    mutableMapK2.put(objComponent1, pullNode);
                }
            }
        }
    }
}
