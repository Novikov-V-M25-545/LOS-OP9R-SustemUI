package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateImplKt$zipStates$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ Object $mergedChanges$inlined;
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 $transform$inlined;

    public /* synthetic */ StateImplKt$zipStates$$inlined$mapImpl$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((MuxLifecycle) this.$mergedChanges$inlined).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnection = activationResultActivate.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, (StateImplKt$$ExternalSyntheticLambda13) this.$transform$inlined), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
            case 1:
                ActivationResult activationResultActivate2 = ((MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1) this.$mergedChanges$inlined).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnection2 = activationResultActivate2.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection2.directUpstream, (StateImplKt$distinctChanges$newValues$1) this.$transform$inlined), nodeConnection2.schedulerUpstream), activationResultActivate2.needsEval);
            case 2:
                ActivationResult activationResultActivate3 = ((StateImpl) ((StateImplKt$$ExternalSyntheticLambda6) this.$mergedChanges$inlined).f$0).changes.activate(evalScope, schedulable);
                if (activationResultActivate3 == null) {
                    return null;
                }
                NodeConnection nodeConnection3 = activationResultActivate3.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection3.directUpstream, (StateImplKt$$ExternalSyntheticLambda7) this.$transform$inlined), nodeConnection3.schedulerUpstream), activationResultActivate3.needsEval);
            case 3:
                ActivationResult activationResultActivate4 = ((StateImpl) ((StateImplKt$$ExternalSyntheticLambda6) this.$mergedChanges$inlined).f$0).changes.activate(evalScope, schedulable);
                if (activationResultActivate4 == null) {
                    return null;
                }
                NodeConnection nodeConnection4 = activationResultActivate4.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection4.directUpstream, (StateImplKt$$ExternalSyntheticLambda10) this.$transform$inlined), nodeConnection4.schedulerUpstream), activationResultActivate4.needsEval);
            case 4:
                ActivationResult activationResultActivate5 = ((PullNodesKt$cached$$inlined$EventsImplCheap$1) this.$mergedChanges$inlined).activate(evalScope, schedulable);
                if (activationResultActivate5 == null) {
                    return null;
                }
                NodeConnection nodeConnection5 = activationResultActivate5.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection5.directUpstream, (StateImplKt$distinctChanges$newValues$1) this.$transform$inlined), nodeConnection5.schedulerUpstream), activationResultActivate5.needsEval);
            case 5:
                ActivationResult activationResultActivate6 = ((StateImpl) ((Function1) this.$mergedChanges$inlined).invoke(evalScope)).changes.activate(evalScope, schedulable);
                if (activationResultActivate6 == null) {
                    return null;
                }
                NodeConnection nodeConnection6 = activationResultActivate6.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection6.directUpstream, (StateImplKt$$ExternalSyntheticLambda3) this.$transform$inlined), nodeConnection6.schedulerUpstream), activationResultActivate6.needsEval);
            case 6:
                ActivationResult activationResultActivate7 = ((StateImpl) ((Init) this.$mergedChanges$inlined).connect(evalScope)).changes.activate(evalScope, schedulable);
                if (activationResultActivate7 == null) {
                    return null;
                }
                NodeConnection nodeConnection7 = activationResultActivate7.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection7.directUpstream, (StateImplKt$$ExternalSyntheticLambda3) this.$transform$inlined), nodeConnection7.schedulerUpstream), activationResultActivate7.needsEval);
            default:
                ActivationResult activationResultActivate8 = ((StateImpl) this.$mergedChanges$inlined).changes.activate(evalScope, schedulable);
                if (activationResultActivate8 == null) {
                    return null;
                }
                NodeConnection nodeConnection8 = activationResultActivate8.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection8.directUpstream, (StateImplKt$$ExternalSyntheticLambda7) this.$transform$inlined), nodeConnection8.schedulerUpstream), activationResultActivate8.needsEval);
        }
    }
}
