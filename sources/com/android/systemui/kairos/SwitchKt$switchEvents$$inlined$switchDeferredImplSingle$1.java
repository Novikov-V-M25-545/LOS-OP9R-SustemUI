package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.ActivationResult;
import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.MapNode;
import com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$merged$4;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$2;
import com.android.systemui.kairos.internal.NodeConnection;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public /* synthetic */ EventsImpl $patches$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((SwitchKt$switchEvents$$inlined$mapImpl$1) this.$patches$inlined).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnection = activationResultActivate.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, MuxDeferredKt$mergeNodes$merged$4.INSTANCE$6), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = ((SwitchKt$switchEvents$$inlined$mapImpl$1) this.$patches$inlined).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnection2 = activationResultActivate2.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection2.directUpstream, MuxPromptKt$switchPromptImplSingle$2.INSTANCE$1), nodeConnection2.schedulerUpstream), activationResultActivate2.needsEval);
        }
    }
}
