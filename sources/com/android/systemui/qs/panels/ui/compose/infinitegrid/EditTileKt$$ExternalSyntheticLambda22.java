package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda22 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MutableSelectionState mutableSelectionState = (MutableSelectionState) this.f$0;
                InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = (InfiniteGridSnapshotViewModel) this.f$1;
                mutableSelectionState.unSelect();
                SnapshotStateList snapshotStateList = infiniteGridSnapshotViewModel.snapshots;
                InfiniteGridSnapshotViewModel.InfiniteGridSnapshot infiniteGridSnapshot = (InfiniteGridSnapshotViewModel.InfiniteGridSnapshot) (snapshotStateList.isEmpty() ? null : snapshotStateList.remove(snapshotStateList.size() - 1));
                if (infiniteGridSnapshot != null) {
                    ((CurrentTilesInteractorImpl) infiniteGridSnapshotViewModel.currentTilesInteractor).setTiles(infiniteGridSnapshot.tiles);
                    infiniteGridSnapshotViewModel.iconTilesInteractor.preferencesInteractor.setLargeTilesSpecs(infiniteGridSnapshot.largeTiles);
                }
                return Unit.INSTANCE;
            case 1:
                MutableSelectionState mutableSelectionState2 = (MutableSelectionState) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                mutableSelectionState2.unSelect();
                function1.invoke(EditAction.ResetGrid.INSTANCE);
                return Unit.INSTANCE;
            default:
                ((EditTileKt$$ExternalSyntheticLambda11) this.f$0).invoke(new ResizingState.ResizeOperation.FinalResizeOperation(((TileGridCell) this.f$1).tile.tileSpec, !r3.isIcon()));
                return Boolean.TRUE;
        }
    }
}
