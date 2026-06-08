package com.android.systemui.qs.tiles.base.ui.viewmodel;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1 implements FlowCollector {
    public int index;
    public /* synthetic */ QSTileViewModelAdapter this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        QSTileViewModelAdapter qSTileViewModelAdapter = this.this$0;
        int i = this.index;
        this.index = i + 1;
        if (i < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue && qSTileViewModelAdapter.qsTileViewModel.getConfig().autoRemoveOnUnavailable) {
            qSTileViewModelAdapter.qsHost.removeTile(qSTileViewModelAdapter.getTileSpec());
        }
        if (i <= 0 || !zBooleanValue) {
            return Unit.INSTANCE;
        }
        throw new UnsupportedOperationException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Turning on tile is not supported now. Tile spec: ", qSTileViewModelAdapter.getTileSpec()));
    }
}
