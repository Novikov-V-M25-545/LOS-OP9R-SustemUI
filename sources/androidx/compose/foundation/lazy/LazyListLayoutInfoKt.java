package androidx.compose.foundation.lazy;

import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyListLayoutInfoKt {
    public static final int visibleItemsAverageSize(LazyListMeasureResult lazyListMeasureResult) {
        List list = lazyListMeasureResult.visibleItemsInfo;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((LazyListMeasuredItem) list.get(i2)).size;
        }
        return (i / list.size()) + lazyListMeasureResult.mainAxisItemSpacing;
    }
}
