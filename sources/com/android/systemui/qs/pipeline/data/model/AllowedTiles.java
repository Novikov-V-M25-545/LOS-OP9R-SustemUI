package com.android.systemui.qs.pipeline.data.model;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface AllowedTiles {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AllTiles implements AllowedTiles {
        public static final AllTiles INSTANCE = new AllTiles();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AllTiles);
        }

        public final int hashCode() {
            return 1939999563;
        }

        @Override // com.android.systemui.qs.pipeline.data.model.AllowedTiles
        public final boolean isTileAllowed(TileSpec tileSpec) {
            return true;
        }

        public final String toString() {
            return "AllTiles";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SpecificTiles implements AllowedTiles {
        public List tiles;

        @Override // com.android.systemui.qs.pipeline.data.model.AllowedTiles
        public final boolean isTileAllowed(TileSpec tileSpec) {
            return this.tiles.contains(tileSpec);
        }
    }

    boolean isTileAllowed(TileSpec tileSpec);
}
