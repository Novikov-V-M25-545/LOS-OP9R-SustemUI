package com.android.systemui.qs.panels.ui.model;

import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileGridCellKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        int i2 = this.f$1;
        List list = (List) obj2;
        int iIntValue = ((Integer) obj).intValue() + i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            TileGridCell tileGridCell = new TileGridCell((SizedTile) it.next(), iIntValue, i3);
            i3 += tileGridCell.width;
            arrayList.add(tileGridCell);
        }
        Iterator it2 = list.iterator();
        int width = 0;
        while (it2.hasNext()) {
            width += ((SizedTile) it2.next()).getWidth();
        }
        int i4 = i2 - width;
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int i5 = 0; i5 < i4; i5++) {
            long jGridItemSpan = LazyGridSpanKt.GridItemSpan(1);
            SpacerGridCell spacerGridCell = new SpacerGridCell();
            spacerGridCell.row = iIntValue;
            spacerGridCell.span = jGridItemSpan;
            VarHandle.storeStoreFence();
            arrayList2.add(spacerGridCell);
        }
        return arrayList2;
    }
}
