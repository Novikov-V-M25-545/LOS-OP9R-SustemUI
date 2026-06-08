package com.android.systemui.qs.external.ui.viewmodel;

import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileRequestDialogViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TileRequestDialogViewModel f$0;

    public /* synthetic */ TileRequestDialogViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TileRequestDialogViewModel tileRequestDialogViewModel = this.f$0;
        switch (i) {
            case 0:
                QSTile.State state = new QSTile.State();
                state.label = tileRequestDialogViewModel.tileData.label;
                state.handlesLongClick = false;
                state.icon = (QSTile.Icon) tileRequestDialogViewModel._icon$delegate.getValue();
                return TileUiStateKt.toUiState(state, tileRequestDialogViewModel.dialogContext.getResources());
            default:
                QSTile.State state2 = new QSTile.State();
                state2.label = tileRequestDialogViewModel.tileData.label;
                state2.handlesLongClick = false;
                state2.icon = (QSTile.Icon) tileRequestDialogViewModel._icon$delegate.getValue();
                return TileUiStateKt.toIconProvider(state2);
        }
    }
}
