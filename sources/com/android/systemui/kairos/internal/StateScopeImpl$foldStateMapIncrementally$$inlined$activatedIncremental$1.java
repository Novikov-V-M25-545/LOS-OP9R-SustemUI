package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public /* synthetic */ Events $this_foldStateMapIncrementally$inlined;
    public /* synthetic */ IncrementalImplKt$calmUpdates$maybeChanges$1 $transform$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(this.$this_foldStateMapIncrementally$inlined).connect(evalScope)).activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnection = activationResultActivate.connection;
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, this.$transform$inlined), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
    }
}
