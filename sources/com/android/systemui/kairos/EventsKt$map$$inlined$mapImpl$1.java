package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.ActivationResult;
import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.MapNode;
import com.android.systemui.kairos.internal.NodeConnection;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EventsKt$map$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Events $this_map$inlined;
    public /* synthetic */ Function3 $transform$inlined;

    public /* synthetic */ EventsKt$map$$inlined$mapImpl$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(this.$this_map$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnection = activationResultActivate.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, (EventsKt$$ExternalSyntheticLambda1) this.$transform$inlined), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = ((EventsImpl) EventsKt.getInit(this.$this_map$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnection2 = activationResultActivate2.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection2.directUpstream, (EventsKt$$ExternalSyntheticLambda1) this.$transform$inlined), nodeConnection2.schedulerUpstream), activationResultActivate2.needsEval);
        }
    }
}
