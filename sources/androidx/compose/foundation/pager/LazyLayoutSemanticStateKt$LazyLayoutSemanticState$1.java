package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.ui.semantics.CollectionInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1 implements LazyLayoutSemanticState {
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ PagerState $state;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final CollectionInfo collectionInfo() {
        PagerState pagerState = this.$state;
        return this.$isVertical ? new CollectionInfo(pagerState.getPageCount(), 1) : new CollectionInfo(1, pagerState.getPageCount());
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final int getContentPadding() {
        PagerState pagerState = this.$state;
        return (-pagerState.getLayoutInfo().viewportStartOffset) + pagerState.getLayoutInfo().afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final float getMaxScrollOffset() {
        PagerState pagerState = this.$state;
        return PagerStateKt.calculateNewMaxScrollOffset(pagerState.getLayoutInfo(), pagerState.getPageCount());
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final float getScrollOffset() {
        return PagerScrollPositionKt.currentAbsoluteScrollOffset(this.$state);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final int getViewport() {
        PagerState pagerState = this.$state;
        return (int) (pagerState.getLayoutInfo().orientation == Orientation.Vertical ? pagerState.getLayoutInfo().m175getViewportSizeYbymL2g() & 4294967295L : pagerState.getLayoutInfo().m175getViewportSizeYbymL2g() >> 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final Object scrollToItem(int i, Continuation continuation) {
        Object objScrollToPage$default = PagerState.scrollToPage$default(this.$state, i, continuation);
        return objScrollToPage$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objScrollToPage$default : Unit.INSTANCE;
    }
}
