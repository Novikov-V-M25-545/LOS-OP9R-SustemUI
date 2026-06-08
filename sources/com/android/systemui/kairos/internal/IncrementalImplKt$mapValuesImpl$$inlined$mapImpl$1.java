package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.IncrementalKt$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ Object $incrementalImpl$inlined;
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 $transform$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((IncrementalImpl) ((IncrementalKt$$ExternalSyntheticLambda4) this.$incrementalImpl$inlined).invoke(evalScope)).patches.activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnection = activationResultActivate.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, (IncrementalImplKt$$ExternalSyntheticLambda1) this.$transform$inlined), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = ((PullNodesKt$cached$$inlined$EventsImplCheap$1) this.$incrementalImpl$inlined).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnection2 = activationResultActivate2.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection2.directUpstream, (IncrementalImplKt$calmUpdates$maybeChanges$1) this.$transform$inlined), nodeConnection2.schedulerUpstream), activationResultActivate2.needsEval);
        }
    }
}
