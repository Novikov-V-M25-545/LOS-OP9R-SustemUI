package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.compose.selection.TileState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.CategoryAndName;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda42 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ CategoryAndName f$1;
    public /* synthetic */ Object f$3;

    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda42(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = (Function1) this.f$0;
                EditTileViewModel editTileViewModel = (EditTileViewModel) this.f$1;
                MutableSelectionState mutableSelectionState = (MutableSelectionState) this.f$3;
                TileSpec tileSpec = editTileViewModel.tileSpec;
                function1.invoke(tileSpec);
                mutableSelectionState.setSelection(tileSpec);
                break;
            case 1:
                return Float.valueOf(((TileState) ((MutableState) this.f$3).getValue()) == TileState.Selected ? ((ResizingState) this.f$0).progress() : ((TileGridCell) this.f$1).isIcon() ? 0.0f : 1.0f);
            default:
                MutableSelectionState mutableSelectionState2 = (MutableSelectionState) this.f$3;
                EditTileKt$$ExternalSyntheticLambda31 editTileKt$$ExternalSyntheticLambda31 = (EditTileKt$$ExternalSyntheticLambda31) this.f$0;
                TileGridCell tileGridCell = (TileGridCell) this.f$1;
                mutableSelectionState2.unSelect();
                editTileKt$$ExternalSyntheticLambda31.invoke(tileGridCell.tile.tileSpec);
                break;
        }
        return Unit.INSTANCE;
    }
}
