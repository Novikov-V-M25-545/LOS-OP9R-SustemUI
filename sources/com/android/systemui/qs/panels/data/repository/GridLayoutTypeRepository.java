package com.android.systemui.qs.panels.data.repository;

import com.android.systemui.qs.panels.shared.model.InfiniteGridLayoutType;
import com.android.systemui.qs.panels.shared.model.PaginatedGridLayoutType;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GridLayoutTypeRepository {
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 defaultLayoutType = FlowKt.flowOf(PaginatedGridLayoutType.INSTANCE);
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 dualShadeLayoutType = FlowKt.flowOf(InfiniteGridLayoutType.INSTANCE);
}
