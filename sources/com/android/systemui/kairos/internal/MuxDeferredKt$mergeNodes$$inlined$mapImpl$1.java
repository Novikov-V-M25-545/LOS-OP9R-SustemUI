package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxDeferredKt$mergeNodes$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MuxLifecycle $switchNode$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = this.$switchNode$inlined.activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnection = activationResultActivate.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, MuxDeferredKt$mergeNodes$merged$4.INSTANCE), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
            case 1:
                ActivationResult activationResultActivate2 = this.$switchNode$inlined.activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnection2 = activationResultActivate2.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection2.directUpstream, MuxDeferredKt$mergeNodes$merged$4.INSTANCE$1), nodeConnection2.schedulerUpstream), activationResultActivate2.needsEval);
            case 2:
                ActivationResult activationResultActivate3 = this.$switchNode$inlined.activate(evalScope, schedulable);
                if (activationResultActivate3 == null) {
                    return null;
                }
                NodeConnection nodeConnection3 = activationResultActivate3.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection3.directUpstream, MuxDeferredKt$mergeNodes$merged$4.INSTANCE$4), nodeConnection3.schedulerUpstream), activationResultActivate3.needsEval);
            default:
                ActivationResult activationResultActivate4 = this.$switchNode$inlined.activate(evalScope, schedulable);
                if (activationResultActivate4 == null) {
                    return null;
                }
                NodeConnection nodeConnection4 = activationResultActivate4.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection4.directUpstream, MuxDeferredKt$mergeNodes$merged$4.INSTANCE$5), nodeConnection4.schedulerUpstream), activationResultActivate4.needsEval);
        }
    }

    public /* synthetic */ MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(NameData nameData, MuxLifecycle muxLifecycle, int i) {
        this.$r8$classId = i;
        this.$nameData$inlined = nameData;
        this.$switchNode$inlined = muxLifecycle;
    }
}
