package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.semantics.CollectionInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazySemanticsKt$rememberLazyGridSemanticState$1$1 implements LazyLayoutSemanticState {
    public /* synthetic */ LazyGridState $state;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final CollectionInfo collectionInfo() {
        return new CollectionInfo(-1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final int getContentPadding() {
        LazyGridState lazyGridState = this.$state;
        return (-lazyGridState.getLayoutInfo().viewportStartOffset) + lazyGridState.getLayoutInfo().afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final float getMaxScrollOffset() {
        LazyGridState lazyGridState = this.$state;
        int intValue = lazyGridState.scrollPosition.index$delegate.getIntValue();
        int intValue2 = lazyGridState.scrollPosition.scrollOffset$delegate.getIntValue();
        return lazyGridState.getCanScrollForward() ? (intValue * 500) + intValue2 + 100 : (intValue * 500) + intValue2;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final float getScrollOffset() {
        LazyGridState lazyGridState = this.$state;
        return (lazyGridState.scrollPosition.index$delegate.getIntValue() * 500) + lazyGridState.scrollPosition.scrollOffset$delegate.getIntValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final int getViewport() {
        LazyGridState lazyGridState = this.$state;
        return (int) (lazyGridState.getLayoutInfo().orientation == Orientation.Vertical ? lazyGridState.getLayoutInfo().m159getViewportSizeYbymL2g() & 4294967295L : lazyGridState.getLayoutInfo().m159getViewportSizeYbymL2g() >> 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
    public final Object scrollToItem(int i, Continuation continuation) {
        SaverKt.AnonymousClass1 anonymousClass1 = LazyGridState.Saver;
        Object objScrollToItem = this.$state.scrollToItem(i, 0, (SuspendLambda) continuation);
        return objScrollToItem == CoroutineSingletons.COROUTINE_SUSPENDED ? objScrollToItem : Unit.INSTANCE;
    }
}
