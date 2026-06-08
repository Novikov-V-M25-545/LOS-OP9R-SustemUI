package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ LazyGridState f$0;
    public /* synthetic */ String f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        LazyGridState lazyGridState = this.f$0;
        String str = this.f$1;
        Iterator it = lazyGridState.getLayoutInfo().visibleItemsInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((LazyGridMeasuredItem) ((LazyGridItemInfo) next)).key, str)) {
                break;
            }
        }
        return (LazyGridItemInfo) next;
    }
}
