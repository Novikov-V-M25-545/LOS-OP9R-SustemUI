package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.ActivationResult;
import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.FilterNodeKt$filterPresentImpl$1;
import com.android.systemui.kairos.internal.MapNode;
import com.android.systemui.kairos.internal.NodeConnection;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FilterKt$filterPresent$$inlined$filterPresentImpl$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public /* synthetic */ EventsInit $this_filterPresent$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(this.$this_filterPresent$inlined).connect(evalScope)).activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnection = activationResultActivate.connection;
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, FilterNodeKt$filterPresentImpl$1.INSTANCE), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
    }
}
