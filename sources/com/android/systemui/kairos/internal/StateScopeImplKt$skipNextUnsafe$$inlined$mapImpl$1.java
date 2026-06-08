package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public /* synthetic */ Events $onlyOne$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 $transform$inlined;

    public /* synthetic */ StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(this.$onlyOne$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnection = activationResultActivate.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, (StateScopeImplKt$$ExternalSyntheticLambda0) this.$transform$inlined), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = ((EventsImpl) EventsKt.getInit((EventsInit) this.$onlyOne$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnection2 = activationResultActivate2.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection2.directUpstream, (StateImplKt$distinctChanges$newValues$1) this.$transform$inlined), nodeConnection2.schedulerUpstream), activationResultActivate2.needsEval);
        }
    }
}
