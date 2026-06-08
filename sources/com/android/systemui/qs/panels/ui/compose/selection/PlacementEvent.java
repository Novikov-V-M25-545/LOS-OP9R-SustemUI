package com.android.systemui.qs.panels.ui.compose.selection;

import com.android.systemui.qs.pipeline.shared.TileSpec;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PlacementEvent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PlaceToIndex implements PlacementEvent {
        public TileSpec movingSpec;
        public int targetIndex;

        @Override // com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent
        public final TileSpec getMovingSpec() {
            return this.movingSpec;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PlaceToTileSpec implements PlacementEvent {
        public TileSpec movingSpec;
        public TileSpec targetSpec;

        @Override // com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent
        public final TileSpec getMovingSpec() {
            return this.movingSpec;
        }
    }

    TileSpec getMovingSpec();
}
