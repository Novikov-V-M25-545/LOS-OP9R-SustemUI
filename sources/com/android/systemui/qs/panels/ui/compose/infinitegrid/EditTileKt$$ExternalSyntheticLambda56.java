package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda56 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableSelectionState f$0;
    public /* synthetic */ TileGridCell f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.onTap(this.f$1.tile.tileSpec);
                break;
            case 1:
                MutableSelectionState mutableSelectionState = this.f$0;
                TileSpec tileSpec = this.f$1.tile.tileSpec;
                if (mutableSelectionState.getPlacementEnabled()) {
                    mutableSelectionState.setPlacementEnabled(false);
                } else {
                    mutableSelectionState.setSelection(tileSpec);
                    mutableSelectionState.setPlacementEnabled(true);
                }
                break;
            case 2:
                this.f$0.placeTileAt(this.f$1.tile.tileSpec);
                break;
            default:
                MutableSelectionState mutableSelectionState2 = this.f$0;
                TileSpec tileSpec2 = this.f$1.tile.tileSpec;
                if (Intrinsics.areEqual(mutableSelectionState2.getSelection(), tileSpec2)) {
                    mutableSelectionState2.unSelect();
                } else {
                    mutableSelectionState2.setSelection(tileSpec2);
                }
                break;
        }
        return Boolean.TRUE;
    }
}
