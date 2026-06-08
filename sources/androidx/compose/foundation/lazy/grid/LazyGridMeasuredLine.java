package androidx.compose.foundation.lazy.grid;

import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridMeasuredLine {
    public int index;
    public boolean isVertical;
    public LazyGridMeasuredItem[] items;
    public int mainAxisSize;
    public int mainAxisSizeWithSpacings;
    public int mainAxisSpacing;
    public LazyGridSlots slots;
    public List spans;

    public final LazyGridMeasuredItem[] position(int i, int i2, int i3) {
        int i4 = this.index;
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = this.items;
        int length = lazyGridMeasuredItemArr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            LazyGridMeasuredItem lazyGridMeasuredItem = lazyGridMeasuredItemArr[i5];
            int i8 = i6 + 1;
            int i9 = (int) ((GridItemSpan) this.spans.get(i6)).packedValue;
            int i10 = this.slots.positions[i7];
            boolean z = this.isVertical;
            lazyGridMeasuredItem.position(i, i10, i2, i3, z ? i4 : i7, z ? i7 : i4);
            i7 += i9;
            i5++;
            i6 = i8;
        }
        return lazyGridMeasuredItemArr;
    }
}
