package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxDeferredKt$mergeNodes$$inlined$mapImpl$2 implements EventsImpl {
    public final /* synthetic */ PullNodesKt$cached$$inlined$EventsImplCheap$1 $mergedThese$inlined;
    public final /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ Function3 $transform$inlined;

    public MuxDeferredKt$mergeNodes$$inlined$mapImpl$2(NameData nameData, Function3 function3, PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1) {
        this.$nameData$inlined = nameData;
        this.$transform$inlined = function3;
        this.$mergedThese$inlined = pullNodesKt$cached$$inlined$EventsImplCheap$1;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = this.$mergedThese$inlined.activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnection = activationResultActivate.connection;
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, this.$transform$inlined), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
    }
}
