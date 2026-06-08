package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 {
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ LazyGridSlots $resolvedSlots;
    public int gridItemsCount;
    public boolean isVertical;
    public LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 measuredItemProvider;
    public LazyGridSlots slots;
    public int spaceBetweenLines;
    public LazyGridSpanLayoutProvider spanLayoutProvider;

    /* JADX INFO: renamed from: childConstraints-JhjzzOo$foundation, reason: not valid java name */
    public final long m158childConstraintsJhjzzOo$foundation(int i, int i2) {
        int i3;
        LazyGridSlots lazyGridSlots = this.slots;
        int[] iArr = lazyGridSlots.sizes;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = lazyGridSlots.positions;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (this.isVertical) {
            if (i3 < 0) {
                InlineClassHelperKt.throwIllegalArgumentException("width must be >= 0");
            }
            return ConstraintsKt.createConstraints(i3, i3, 0, Integer.MAX_VALUE);
        }
        if (i3 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("height must be >= 0");
        }
        return ConstraintsKt.createConstraints(0, Integer.MAX_VALUE, i3, i3);
    }

    public final LazyGridMeasuredLine getAndMeasure(int i) {
        LazyGridSpanLayoutProvider.LineConfiguration lineConfiguration = this.spanLayoutProvider.getLineConfiguration(i);
        int i2 = lineConfiguration.firstItemIndex;
        int size = lineConfiguration.spans.size();
        int i3 = (size == 0 || i2 + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = new LazyGridMeasuredItem[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = (int) ((GridItemSpan) lineConfiguration.spans.get(i5)).packedValue;
            LazyGridMeasuredItem lazyGridMeasuredItemM157getAndMeasurem8Kt_7k = this.measuredItemProvider.m157getAndMeasurem8Kt_7k(i2 + i5, m158childConstraintsJhjzzOo$foundation(i4, i6), i4, i6, i3);
            i4 += i6;
            lazyGridMeasuredItemArr[i5] = lazyGridMeasuredItemM157getAndMeasurem8Kt_7k;
        }
        List list = lineConfiguration.spans;
        LazyGridSlots lazyGridSlots = this.$resolvedSlots;
        boolean z = this.$isVertical;
        LazyGridMeasuredLine lazyGridMeasuredLine = new LazyGridMeasuredLine();
        lazyGridMeasuredLine.index = i;
        lazyGridMeasuredLine.items = lazyGridMeasuredItemArr;
        lazyGridMeasuredLine.slots = lazyGridSlots;
        lazyGridMeasuredLine.spans = list;
        lazyGridMeasuredLine.isVertical = z;
        lazyGridMeasuredLine.mainAxisSpacing = i3;
        int iMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iMax = Math.max(iMax, lazyGridMeasuredItemArr[i7].mainAxisSize);
        }
        lazyGridMeasuredLine.mainAxisSize = iMax;
        int i8 = iMax + lazyGridMeasuredLine.mainAxisSpacing;
        lazyGridMeasuredLine.mainAxisSizeWithSpacings = i8 >= 0 ? i8 : 0;
        VarHandle.storeStoreFence();
        return lazyGridMeasuredLine;
    }
}
