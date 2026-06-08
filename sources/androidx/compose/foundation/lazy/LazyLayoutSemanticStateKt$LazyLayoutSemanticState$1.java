package androidx.compose.foundation.lazy;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.semantics.CollectionInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1 implements LazyLayoutSemanticState {
    public /* synthetic */ LazyListState $state;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final CollectionInfo collectionInfo() {
        return new CollectionInfo(this.$state.getLayoutInfo().totalItemsCount, 1);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final int getContentPadding() {
        LazyListState lazyListState = this.$state;
        return (-lazyListState.getLayoutInfo().viewportStartOffset) + lazyListState.getLayoutInfo().afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final float getMaxScrollOffset() {
        LazyListState lazyListState = this.$state;
        int intValue = lazyListState.scrollPosition.index$delegate.getIntValue();
        int intValue2 = lazyListState.scrollPosition.scrollOffset$delegate.getIntValue();
        return lazyListState.getCanScrollForward() ? (intValue * 500) + intValue2 + 100 : (intValue * 500) + intValue2;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final float getScrollOffset() {
        LazyListState lazyListState = this.$state;
        return (lazyListState.scrollPosition.index$delegate.getIntValue() * 500) + lazyListState.scrollPosition.scrollOffset$delegate.getIntValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final int getViewport() {
        LazyListState lazyListState = this.$state;
        return (int) (lazyListState.getLayoutInfo().orientation == Orientation.Vertical ? lazyListState.getLayoutInfo().m152getViewportSizeYbymL2g() & 4294967295L : lazyListState.getLayoutInfo().m152getViewportSizeYbymL2g() >> 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final Object scrollToItem(int i, Continuation continuation) {
        LazyListState lazyListState = this.$state;
        SaverKt.AnonymousClass1 anonymousClass1 = LazyListState.Saver;
        lazyListState.getClass();
        Object objScroll = lazyListState.scroll(MutatePriority.Default, new LazyListState$scrollToItem$2(lazyListState, i, 0, null), continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objScroll != coroutineSingletons) {
            objScroll = unit;
        }
        return objScroll == coroutineSingletons ? objScroll : unit;
    }
}
