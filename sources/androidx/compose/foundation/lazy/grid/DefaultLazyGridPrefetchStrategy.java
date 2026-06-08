package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultLazyGridPrefetchStrategy {
    public MutableVector currentLinePrefetchHandles;
    public int lineToPrefetch;
    public float previousPassDelta;
    public int previousPassItemCount;
    public boolean wasScrollingForward;

    public static int calculateClosestNextItemToPrefetch(LazyGridMeasureResult lazyGridMeasureResult, boolean z) {
        return z ? ((LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt.last(lazyGridMeasureResult.visibleItemsInfo))).index + 1 : ((LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt.first(lazyGridMeasureResult.visibleItemsInfo))).index - 1;
    }

    public static int calculateLineIndexToPrefetch(LazyGridMeasureResult lazyGridMeasureResult, boolean z) {
        if (z) {
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt.last(lazyGridMeasureResult.visibleItemsInfo));
            return (lazyGridMeasureResult.orientation == Orientation.Vertical ? lazyGridMeasuredItem.row : lazyGridMeasuredItem.column) + 1;
        }
        LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ((LazyGridItemInfo) CollectionsKt.first(lazyGridMeasureResult.visibleItemsInfo));
        return (lazyGridMeasureResult.orientation == Orientation.Vertical ? lazyGridMeasuredItem2.row : lazyGridMeasuredItem2.column) - 1;
    }
}
