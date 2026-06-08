package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TileSpecKt;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditModeViewModel$calculateDiffsAndEmitUiEvents$1 implements ListUpdateCallback {
    public /* synthetic */ List $currentTiles;
    public /* synthetic */ List $newTiles;
    public /* synthetic */ EditModeViewModel this$0;

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        TileSpec tileSpec = (TileSpec) CollectionsKt.getOrNull(i, this.$newTiles);
        if (tileSpec != null) {
            this.this$0.uiEventLogger.logWithPosition(QSEditEvent.QS_EDIT_ADD, 0, TileSpecKt.getMetricSpec(tileSpec), i);
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        TileSpec tileSpec = (TileSpec) CollectionsKt.getOrNull(i, this.$currentTiles);
        if (tileSpec != null) {
            this.this$0.uiEventLogger.logWithPosition(QSEditEvent.QS_EDIT_MOVE, 0, TileSpecKt.getMetricSpec(tileSpec), i2);
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        TileSpec tileSpec = (TileSpec) CollectionsKt.getOrNull(i, this.$currentTiles);
        if (tileSpec != null) {
            this.this$0.uiEventLogger.log(QSEditEvent.QS_EDIT_REMOVE, 0, TileSpecKt.getMetricSpec(tileSpec));
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
    }
}
