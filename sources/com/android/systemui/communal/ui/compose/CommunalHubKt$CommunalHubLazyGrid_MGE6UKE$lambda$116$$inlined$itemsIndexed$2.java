package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$2 implements Function2 {
    public /* synthetic */ List $items;
    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda32 $span;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        return GridItemSpan.m155boximpl(((GridItemSpan) this.$span.invoke((LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl) obj, Integer.valueOf(iIntValue), this.$items.get(iIntValue))).packedValue);
    }
}
