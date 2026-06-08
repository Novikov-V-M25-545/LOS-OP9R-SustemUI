package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InfiniteGridSnapshotViewModel {
    public DerivedSnapshotState canUndo$delegate;
    public CurrentTilesInteractor currentTilesInteractor;
    public IconTilesInteractor iconTilesInteractor;
    public SnapshotStateList snapshots;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InfiniteGridSnapshot {
        public Set largeTiles;
        public List tiles;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InfiniteGridSnapshot)) {
                return false;
            }
            InfiniteGridSnapshot infiniteGridSnapshot = (InfiniteGridSnapshot) obj;
            return Intrinsics.areEqual(this.tiles, infiniteGridSnapshot.tiles) && Intrinsics.areEqual(this.largeTiles, infiniteGridSnapshot.largeTiles);
        }

        public final int hashCode() {
            return this.largeTiles.hashCode() + (this.tiles.hashCode() * 31);
        }

        public final String toString() {
            return "InfiniteGridSnapshot(tiles=" + this.tiles + ", largeTiles=" + this.largeTiles + ")";
        }
    }
}
