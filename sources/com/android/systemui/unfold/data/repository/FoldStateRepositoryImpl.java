package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.updates.FoldStateProvider;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldStateRepositoryImpl {
    public FoldStateProvider foldStateProvider;

    public final Flow getFoldUpdate() {
        return FlowKt.buffer$default(FlowKt.callbackFlow(new FoldStateRepositoryImpl$foldUpdate$1(this, null)), -1, 2);
    }

    public final Flow getHingeAngle() {
        return FlowKt.buffer$default(FlowKt.callbackFlow(new FoldStateRepositoryImpl$hingeAngle$1(this, null)), -1, 2);
    }
}
