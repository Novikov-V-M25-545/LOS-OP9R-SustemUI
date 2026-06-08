package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntList;
import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyLayoutStickyItemsKt {
    public static final List applyStickyItems(StickyItemsPlacement$Companion$StickToTopPlacement$1 stickyItemsPlacement$Companion$StickToTopPlacement$1, int i, int i2, List list, IntList intList, int i3, int i4, int i5, Function1 function1) {
        int i6;
        MutableIntList mutableIntList;
        int i7;
        long j;
        int i8;
        Object obj;
        int i9;
        if (stickyItemsPlacement$Companion$StickToTopPlacement$1 == null || list.isEmpty() || (i6 = intList._size) == 0) {
            return EmptyList.INSTANCE;
        }
        int i10 = -1;
        int i11 = 0;
        if (i2 - i < 0 || i6 == 0) {
            mutableIntList = IntListKt.EmptyIntList;
        } else {
            IntRange intRangeUntil = RangesKt.until(0, i6);
            int i12 = intRangeUntil.first;
            int i13 = intRangeUntil.last;
            int i14 = -1;
            if (i12 <= i13) {
                while (intList.get(i12) <= i) {
                    i14 = intList.get(i12);
                    if (i12 == i13) {
                        break;
                    }
                    i12++;
                }
            }
            if (i14 == -1) {
                mutableIntList = IntListKt.EmptyIntList;
            } else {
                MutableIntList mutableIntList2 = IntListKt.EmptyIntList;
                mutableIntList = new MutableIntList(1);
                mutableIntList.add(i14);
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size = arrayList2.size();
        int i15 = 0;
        while (i15 < size) {
            Object obj2 = arrayList2.get(i15);
            int index = ((LazyLayoutMeasuredItem) obj2).getIndex();
            int[] iArr = intList.content;
            int i16 = intList._size;
            int i17 = i11;
            while (true) {
                if (i17 >= i16) {
                    break;
                }
                if (iArr[i17] == index) {
                    arrayList3.add(obj2);
                    break;
                }
                i17++;
            }
            i15++;
            i11 = 0;
        }
        int[] iArr2 = mutableIntList.content;
        int i18 = mutableIntList._size;
        int i19 = 0;
        while (i19 < i18) {
            int i20 = iArr2[i19];
            Iterator it = list.iterator();
            int i21 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i21 = i10;
                    break;
                }
                if (((LazyLayoutMeasuredItem) it.next()).getIndex() == i20) {
                    break;
                }
                i21++;
            }
            LazyLayoutMeasuredItem lazyLayoutMeasuredItem = i21 == i10 ? (LazyLayoutMeasuredItem) function1.invoke(Integer.valueOf(i20)) : (LazyLayoutMeasuredItem) list.remove(i21);
            int mainAxisSizeWithSpacings = lazyLayoutMeasuredItem.getMainAxisSizeWithSpacings();
            if (i21 == i10) {
                i7 = i19;
                i8 = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            } else if (lazyLayoutMeasuredItem.getPlaceablesCount() == 0) {
                i7 = i19;
                i8 = 0;
            } else {
                long jMo154getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo154getOffsetBjo55l4(0);
                if (lazyLayoutMeasuredItem.isVertical()) {
                    i7 = i19;
                    j = jMo154getOffsetBjo55l4 & 4294967295L;
                } else {
                    i7 = i19;
                    j = jMo154getOffsetBjo55l4 >> 32;
                }
                i8 = (int) j;
            }
            int size2 = arrayList3.size();
            int i22 = 0;
            while (true) {
                if (i22 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i22);
                if (((LazyLayoutMeasuredItem) obj).getIndex() != i20) {
                    break;
                }
                i22++;
            }
            LazyLayoutMeasuredItem lazyLayoutMeasuredItem2 = (LazyLayoutMeasuredItem) obj;
            if (lazyLayoutMeasuredItem2 == null) {
                i9 = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            } else if (lazyLayoutMeasuredItem2.getPlaceablesCount() == 0) {
                i9 = 0;
            } else {
                long jMo154getOffsetBjo55l42 = lazyLayoutMeasuredItem2.mo154getOffsetBjo55l4(0);
                i9 = (int) (lazyLayoutMeasuredItem2.isVertical() ? jMo154getOffsetBjo55l42 & 4294967295L : jMo154getOffsetBjo55l42 >> 32);
            }
            int iMax = i8 == Integer.MIN_VALUE ? -i3 : Math.max(-i3, i8);
            if (i9 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i9 - mainAxisSizeWithSpacings);
            }
            lazyLayoutMeasuredItem.setNonScrollableItem();
            lazyLayoutMeasuredItem.position(iMax, 0, i4, i5);
            arrayList.add(lazyLayoutMeasuredItem);
            i19 = i7 + 1;
            i10 = -1;
        }
        return arrayList;
    }
}
