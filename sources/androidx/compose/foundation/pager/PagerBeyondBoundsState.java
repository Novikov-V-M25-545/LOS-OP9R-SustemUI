package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PagerBeyondBoundsState implements LazyLayoutBeyondBoundsState {
    public int beyondViewportPageCount;
    public PagerState state;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int getFirstPlacedIndex() {
        return Math.max(0, this.state.firstVisiblePage - this.beyondViewportPageCount);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final boolean getHasVisibleItems() {
        return !this.state.getLayoutInfo().visiblePagesInfo.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int getItemCount() {
        return this.state.getPageCount();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int getLastPlacedIndex() {
        return Math.min(r0.getPageCount() - 1, ((MeasuredPage) CollectionsKt.last(this.state.getLayoutInfo().visiblePagesInfo)).index + this.beyondViewportPageCount);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int itemsPerViewport() {
        int i;
        PagerState pagerState = this.state;
        if (pagerState.getLayoutInfo().visiblePagesInfo.size() == 0) {
            return 0;
        }
        PagerMeasureResult layoutInfo = pagerState.getLayoutInfo();
        int iM175getViewportSizeYbymL2g = (int) (layoutInfo.orientation == Orientation.Vertical ? layoutInfo.m175getViewportSizeYbymL2g() & 4294967295L : layoutInfo.m175getViewportSizeYbymL2g() >> 32);
        int i2 = pagerState.getLayoutInfo().pageSize + pagerState.getLayoutInfo().pageSpacing;
        if (i2 != 0 && (i = iM175getViewportSizeYbymL2g / i2) >= 1) {
            return i;
        }
        return 1;
    }
}
