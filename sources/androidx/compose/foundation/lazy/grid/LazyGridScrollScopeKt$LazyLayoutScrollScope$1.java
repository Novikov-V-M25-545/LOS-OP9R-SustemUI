package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridScrollScopeKt$LazyLayoutScrollScope$1 implements LazyLayoutScrollScope, ScrollScope {
    public /* synthetic */ ScrollScope $$delegate_0;
    public /* synthetic */ LazyGridState $state;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
    public final int calculateDistanceTo(int i) {
        Integer numValueOf;
        Object obj;
        LazyGridState lazyGridState = this.$state;
        LazyGridMeasureResult layoutInfo = lazyGridState.getLayoutInfo();
        if (!layoutInfo.visibleItemsInfo.isEmpty()) {
            int firstVisibleItemIndex = getFirstVisibleItemIndex();
            if (i > getLastVisibleItemIndex() || firstVisibleItemIndex > i) {
                int i2 = ((LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue()).slotsPerLine;
                return (((((i2 - 1) * (i < getFirstVisibleItemIndex() ? -1 : 1)) + (i - getFirstVisibleItemIndex())) / i2) * LazyGridLayoutInfoKt.visibleLinesAverageMainAxisSize(layoutInfo)) - getFirstVisibleItemScrollOffset();
            }
            List list = layoutInfo.visibleItemsInfo;
            int size = list.size();
            int i3 = 0;
            while (true) {
                numValueOf = null;
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = list.get(i3);
                if (((LazyGridMeasuredItem) ((LazyGridItemInfo) obj)).index == i) {
                    break;
                }
                i3++;
            }
            LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) obj;
            if (layoutInfo.orientation == Orientation.Vertical) {
                if (lazyGridItemInfo != null) {
                    numValueOf = Integer.valueOf((int) (((LazyGridMeasuredItem) lazyGridItemInfo).offset & 4294967295L));
                }
            } else if (lazyGridItemInfo != null) {
                numValueOf = Integer.valueOf((int) (((LazyGridMeasuredItem) lazyGridItemInfo).offset >> 32));
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
    public final int getFirstVisibleItemIndex() {
        return this.$state.scrollPosition.index$delegate.getIntValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
    public final int getFirstVisibleItemScrollOffset() {
        return this.$state.scrollPosition.scrollOffset$delegate.getIntValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
    public final int getItemCount() {
        return this.$state.getLayoutInfo().totalItemsCount;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
    public final int getLastVisibleItemIndex() {
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.lastOrNull(this.$state.getLayoutInfo().visibleItemsInfo);
        if (lazyGridItemInfo != null) {
            return ((LazyGridMeasuredItem) lazyGridItemInfo).index;
        }
        return 0;
    }

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        return this.$$delegate_0.scrollBy(f);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
    public final void snapToItem(int i, int i2) {
        this.$state.snapToItemIndexInternal$foundation(i, i2);
    }
}
