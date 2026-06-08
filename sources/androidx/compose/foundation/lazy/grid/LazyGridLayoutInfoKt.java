package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyGridLayoutInfoKt {
    public static final int visibleLinesAverageMainAxisSize(LazyGridMeasureResult lazyGridMeasureResult) {
        boolean z = lazyGridMeasureResult.orientation == Orientation.Vertical;
        List list = lazyGridMeasureResult.visibleItemsInfo;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < list.size()) {
            int i4 = z ? ((LazyGridMeasuredItem) ((LazyGridItemInfo) lazyGridMeasureResult.visibleItemsInfo.get(i))).row : ((LazyGridMeasuredItem) ((LazyGridItemInfo) lazyGridMeasureResult.visibleItemsInfo.get(i))).column;
            if (i4 == -1) {
                i++;
            } else {
                int iMax = 0;
                while (i < list.size()) {
                    if ((z ? ((LazyGridMeasuredItem) ((LazyGridItemInfo) lazyGridMeasureResult.visibleItemsInfo.get(i))).row : ((LazyGridMeasuredItem) ((LazyGridItemInfo) lazyGridMeasureResult.visibleItemsInfo.get(i))).column) != i4) {
                        break;
                    }
                    iMax = Math.max(iMax, (int) (z ? ((LazyGridMeasuredItem) ((LazyGridItemInfo) list.get(i))).size & 4294967295L : ((LazyGridMeasuredItem) ((LazyGridItemInfo) list.get(i))).size >> 32));
                    i++;
                }
                i2 += iMax;
                i3++;
            }
        }
        return (i2 / i3) + lazyGridMeasureResult.mainAxisItemSpacing;
    }
}
