package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileViewModel {
    public final TileSpec spec;
    public final Flow state = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new TileViewModel$state$1(this, null)), new TileViewModel$state$2(this, null))));
    public final QSTile tile;

    public TileViewModel(QSTile qSTile, TileSpec tileSpec) {
        this.tile = qSTile;
        this.spec = tileSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileViewModel)) {
            return false;
        }
        TileViewModel tileViewModel = (TileViewModel) obj;
        return Intrinsics.areEqual(this.tile, tileViewModel.tile) && Intrinsics.areEqual(this.spec, tileViewModel.spec);
    }

    public final int hashCode() {
        return this.spec.hashCode() + (this.tile.hashCode() * 31);
    }

    public final String toString() {
        return "TileViewModel(tile=" + this.tile + ", spec=" + this.spec + ")";
    }
}
