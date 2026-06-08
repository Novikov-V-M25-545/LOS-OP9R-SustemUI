package com.android.systemui.qs.pipeline.data.restoreprocessors;

import android.util.SparseIntArray;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkTileRestoreProcessor {
    public static final TileSpec TILE_SPEC = TileSpec.Companion.create("work");
    public final SparseIntArray lastRestorePosition = new SparseIntArray();
    public final SharedFlowImpl _removeTrackingForUser = SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5);
}
