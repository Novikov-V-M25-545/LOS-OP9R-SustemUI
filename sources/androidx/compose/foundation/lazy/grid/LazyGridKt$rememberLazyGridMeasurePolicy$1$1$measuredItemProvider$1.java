package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 extends LazyLayoutMeasuredItemProvider {
    public final /* synthetic */ int $afterContentPadding;
    public final /* synthetic */ int $beforeContentPadding;
    public final /* synthetic */ boolean $isVertical;
    public final /* synthetic */ LazyGridState $state;
    public final /* synthetic */ LazyLayoutMeasureScopeImpl $this_LazyLayoutMeasurePolicy;
    public final /* synthetic */ long $visualItemOffset;
    public final int defaultMainAxisSpacing;
    public final LazyGridItemProviderImpl itemProvider;
    public final LazyLayoutMeasureScopeImpl measureScope;

    public LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1(LazyGridItemProviderImpl lazyGridItemProviderImpl, LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, int i, LazyGridState lazyGridState, boolean z, int i2, int i3, long j) {
        this.$this_LazyLayoutMeasurePolicy = lazyLayoutMeasureScopeImpl;
        this.$state = lazyGridState;
        this.$isVertical = z;
        this.$beforeContentPadding = i2;
        this.$afterContentPadding = i3;
        this.$visualItemOffset = j;
        this.itemProvider = lazyGridItemProviderImpl;
        this.measureScope = lazyLayoutMeasureScopeImpl;
        this.defaultMainAxisSpacing = i;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* JADX INFO: renamed from: getAndMeasure--hBUhpc */
    public final LazyLayoutMeasuredItem mo150getAndMeasurehBUhpc(int i, int i2, long j, int i3) {
        return m157getAndMeasurem8Kt_7k(i, j, i2, i3, this.defaultMainAxisSpacing);
    }

    /* JADX INFO: renamed from: getAndMeasure-m8Kt_7k, reason: not valid java name */
    public final LazyGridMeasuredItem m157getAndMeasurem8Kt_7k(int i, long j, int i2, int i3, int i4) {
        int iM727getMinHeightimpl;
        long j2;
        long j3;
        LazyGridItemProviderImpl lazyGridItemProviderImpl = this.itemProvider;
        Object key = lazyGridItemProviderImpl.getKey(i);
        Object contentType = lazyGridItemProviderImpl.intervalContent.getContentType(i);
        List listM166getPlaceables3p2s80s = m166getPlaceables3p2s80s(this.measureScope, i, j);
        if (Constraints.m724getHasFixedWidthimpl(j)) {
            iM727getMinHeightimpl = Constraints.m728getMinWidthimpl(j);
        } else {
            if (!Constraints.m723getHasFixedHeightimpl(j)) {
                InlineClassHelperKt.throwIllegalArgumentException("does not have fixed height");
            }
            iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(j);
        }
        LayoutDirection layoutDirection = this.$this_LazyLayoutMeasurePolicy.subcomposeMeasureScope.getLayoutDirection();
        LazyLayoutItemAnimator lazyLayoutItemAnimator = this.$state.itemAnimator;
        LazyGridMeasuredItem lazyGridMeasuredItem = new LazyGridMeasuredItem();
        lazyGridMeasuredItem.index = i;
        lazyGridMeasuredItem.key = key;
        boolean z = this.$isVertical;
        lazyGridMeasuredItem.isVertical = z;
        lazyGridMeasuredItem.crossAxisSize = iM727getMinHeightimpl;
        lazyGridMeasuredItem.layoutDirection = layoutDirection;
        lazyGridMeasuredItem.beforeContentPadding = this.$beforeContentPadding;
        lazyGridMeasuredItem.afterContentPadding = this.$afterContentPadding;
        lazyGridMeasuredItem.placeables = listM166getPlaceables3p2s80s;
        lazyGridMeasuredItem.visualOffset = this.$visualItemOffset;
        lazyGridMeasuredItem.contentType = contentType;
        lazyGridMeasuredItem.animator = lazyLayoutItemAnimator;
        lazyGridMeasuredItem.constraints = j;
        lazyGridMeasuredItem.lane = i2;
        lazyGridMeasuredItem.span = i3;
        lazyGridMeasuredItem.mainAxisLayoutSize = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        int size = listM166getPlaceables3p2s80s.size();
        int iMax = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Placeable placeable = (Placeable) listM166getPlaceables3p2s80s.get(i5);
            iMax = Math.max(iMax, z ? placeable.height : placeable.width);
        }
        lazyGridMeasuredItem.mainAxisSize = iMax;
        int i6 = i4 + iMax;
        lazyGridMeasuredItem.mainAxisSizeWithSpacings = i6 >= 0 ? i6 : 0;
        if (z) {
            j2 = ((long) iM727getMinHeightimpl) << 32;
            j3 = iMax;
        } else {
            j2 = ((long) iMax) << 32;
            j3 = iM727getMinHeightimpl;
        }
        lazyGridMeasuredItem.size = j2 | (4294967295L & j3);
        lazyGridMeasuredItem.offset = 0L;
        lazyGridMeasuredItem.row = -1;
        lazyGridMeasuredItem.column = -1;
        VarHandle.storeStoreFence();
        return lazyGridMeasuredItem;
    }
}
