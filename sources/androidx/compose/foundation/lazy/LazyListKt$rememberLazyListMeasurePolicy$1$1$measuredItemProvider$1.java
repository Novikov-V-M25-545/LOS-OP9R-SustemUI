package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 extends LazyLayoutMeasuredItemProvider {
    public final /* synthetic */ int $afterContentPadding;
    public final /* synthetic */ int $beforeContentPadding;
    public final /* synthetic */ Alignment.Horizontal $horizontalAlignment;
    public final /* synthetic */ int $itemsCount;
    public final /* synthetic */ int $spaceBetweenItems;
    public final /* synthetic */ LazyListState $state;
    public final /* synthetic */ LazyLayoutMeasureScopeImpl $this_LazyLayoutMeasurePolicy;
    public final /* synthetic */ long $visualItemOffset;
    public final long childConstraints;
    public final LazyListItemProviderImpl itemProvider;
    public final LazyLayoutMeasureScopeImpl measureScope;

    public LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1(long j, LazyListItemProviderImpl lazyListItemProviderImpl, LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, int i, int i2, Alignment.Horizontal horizontal, int i3, int i4, long j2, LazyListState lazyListState) {
        this.$this_LazyLayoutMeasurePolicy = lazyLayoutMeasureScopeImpl;
        this.$itemsCount = i;
        this.$spaceBetweenItems = i2;
        this.$horizontalAlignment = horizontal;
        this.$beforeContentPadding = i3;
        this.$afterContentPadding = i4;
        this.$visualItemOffset = j2;
        this.$state = lazyListState;
        this.itemProvider = lazyListItemProviderImpl;
        this.measureScope = lazyLayoutMeasureScopeImpl;
        this.childConstraints = ConstraintsKt.Constraints$default(0, Constraints.m726getMaxWidthimpl(j), 0, Integer.MAX_VALUE, 5);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* JADX INFO: renamed from: getAndMeasure--hBUhpc, reason: not valid java name */
    public final LazyLayoutMeasuredItem mo150getAndMeasurehBUhpc(int i, int i2, long j, int i3) {
        return m151getAndMeasure0kLqBqw(i, j);
    }

    /* JADX INFO: renamed from: getAndMeasure-0kLqBqw, reason: not valid java name */
    public final LazyListMeasuredItem m151getAndMeasure0kLqBqw(int i, long j) {
        LazyListItemProviderImpl lazyListItemProviderImpl = this.itemProvider;
        Object key = lazyListItemProviderImpl.getKey(i);
        Object contentType = lazyListItemProviderImpl.intervalContent.getContentType(i);
        List listM166getPlaceables3p2s80s = m166getPlaceables3p2s80s(this.measureScope, i, j);
        int i2 = i == this.$itemsCount + (-1) ? 0 : this.$spaceBetweenItems;
        LayoutDirection layoutDirection = this.$this_LazyLayoutMeasurePolicy.subcomposeMeasureScope.getLayoutDirection();
        LazyLayoutItemAnimator lazyLayoutItemAnimator = this.$state.itemAnimator;
        LazyListMeasuredItem lazyListMeasuredItem = new LazyListMeasuredItem();
        lazyListMeasuredItem.index = i;
        lazyListMeasuredItem.placeables = listM166getPlaceables3p2s80s;
        lazyListMeasuredItem.horizontalAlignment = this.$horizontalAlignment;
        lazyListMeasuredItem.layoutDirection = layoutDirection;
        lazyListMeasuredItem.beforeContentPadding = this.$beforeContentPadding;
        lazyListMeasuredItem.afterContentPadding = this.$afterContentPadding;
        lazyListMeasuredItem.spacing = i2;
        lazyListMeasuredItem.visualOffset = this.$visualItemOffset;
        lazyListMeasuredItem.key = key;
        lazyListMeasuredItem.contentType = contentType;
        lazyListMeasuredItem.animator = lazyLayoutItemAnimator;
        lazyListMeasuredItem.constraints = j;
        lazyListMeasuredItem.mainAxisLayoutSize = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        int size = listM166getPlaceables3p2s80s.size();
        int i3 = 0;
        int iMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Placeable placeable = (Placeable) listM166getPlaceables3p2s80s.get(i4);
            i3 += placeable.height;
            iMax = Math.max(iMax, placeable.width);
        }
        lazyListMeasuredItem.size = i3;
        int i5 = i3 + lazyListMeasuredItem.spacing;
        lazyListMeasuredItem.mainAxisSizeWithSpacings = i5 >= 0 ? i5 : 0;
        lazyListMeasuredItem.crossAxisSize = iMax;
        lazyListMeasuredItem.placeableOffsets = new int[lazyListMeasuredItem.placeables.size() * 2];
        VarHandle.storeStoreFence();
        return lazyListMeasuredItem;
    }
}
