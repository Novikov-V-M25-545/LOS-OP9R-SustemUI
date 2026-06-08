package androidx.compose.foundation.pager;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PagerMeasureKt {
    /* JADX INFO: renamed from: getAndMeasure-G5IdpRk, reason: not valid java name */
    public static final MeasuredPage m174getAndMeasureG5IdpRk(LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, int i, long j, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, long j2, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, int i2, MutableIntObjectMap mutableIntObjectMap) {
        Orientation orientation = Orientation.Vertical;
        Object key = pagerLazyLayoutItemProvider.getKey(i);
        List list = (List) mutableIntObjectMap.get(i);
        if (list == null) {
            List listCompose = lazyLayoutMeasureScopeImpl.compose(i);
            int size = listCompose.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((Measurable) listCompose.get(i3)).mo549measureBRTryo0(j));
            }
            mutableIntObjectMap.set(i, arrayList);
            list = arrayList;
        }
        MeasuredPage measuredPage = new MeasuredPage();
        measuredPage.index = i;
        measuredPage.placeables = list;
        measuredPage.visualOffset = j2;
        measuredPage.key = key;
        measuredPage.horizontalAlignment = horizontal;
        measuredPage.verticalAlignment = vertical;
        measuredPage.layoutDirection = layoutDirection;
        Orientation orientation2 = Orientation.Vertical;
        measuredPage.isVertical = false;
        int size2 = list.size();
        int iMax = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            Placeable placeable = (Placeable) list.get(i4);
            iMax = Math.max(iMax, !measuredPage.isVertical ? placeable.height : placeable.width);
        }
        measuredPage.crossAxisSize = iMax;
        measuredPage.placeableOffsets = new int[measuredPage.placeables.size() * 2];
        measuredPage.mainAxisLayoutSize = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        VarHandle.storeStoreFence();
        return measuredPage;
    }
}
