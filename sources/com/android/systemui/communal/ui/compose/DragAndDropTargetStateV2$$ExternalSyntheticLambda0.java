package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragAndDropTargetStateV2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DragAndDropTargetStateV2 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f$0.contentListState.isItemEditable(((LazyGridMeasuredItem) ((LazyGridItemInfo) obj)).key));
    }
}
