package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateListKt;
import androidx.compose.runtime.snapshots.StateListStateRecord;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ LayoutDirection f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ BaseCommunalViewModel f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        char c;
        long j;
        Object obj2;
        Object obj3;
        GridDragDropState gridDragDropState = this.f$0;
        int i = this.f$1;
        LayoutDirection layoutDirection = this.f$2;
        long j2 = this.f$3;
        BaseCommunalViewModel baseCommunalViewModel = this.f$4;
        long j3 = ((Offset) obj).packedValue;
        GridDragDropStateV2 gridDragDropStateV2 = gridDragDropState.dragDropState;
        ContentListState contentListState = gridDragDropStateV2.contentListState;
        LazyGridState lazyGridState = gridDragDropStateV2.state;
        char c2 = ' ';
        long j4 = 4294967295L;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(layoutDirection == LayoutDirection.Ltr ? Float.intBitsToFloat((int) (j3 >> 32)) : i - Float.intBitsToFloat((int) (j3 >> 32)))) << 32);
        gridDragDropStateV2.currentDragPositionOnScreen$delegate.setValue(Offset.m379boximpl(jFloatToRawIntBits));
        gridDragDropStateV2.contentOffset = j2;
        List list = lazyGridState.getLayoutInfo().visibleItemsInfo;
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : list) {
            if (contentListState.isItemEditable(((LazyGridMeasuredItem) ((LazyGridItemInfo) obj4)).key)) {
                arrayList.add(obj4);
            }
        }
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(jFloatToRawIntBits, j2);
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                c = c2;
                j = j4;
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i2);
            i2++;
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) ((LazyGridItemInfo) obj2);
            c = c2;
            j = j4;
            if (IntRectKt.toRect(IntRectKt.m759IntRectVbeCjmY(lazyGridMeasuredItem.offset, lazyGridMeasuredItem.size)).m388containsk4lQ0M(jM383minusMKHz9U)) {
                break;
            }
            c2 = c;
            j4 = j;
        }
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) obj2;
        if (lazyGridItemInfo != null) {
            LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) lazyGridItemInfo;
            gridDragDropStateV2.draggingItemKey$delegate.setValue((String) lazyGridMeasuredItem2.key);
            gridDragDropStateV2.draggingItemWhileScrolling$delegate.setValue(lazyGridItemInfo);
            long j5 = lazyGridMeasuredItem2.offset;
            gridDragDropStateV2.draggingItemInitialOffset$delegate.setValue(Offset.m379boximpl((((long) Float.floatToRawIntBits((int) (j5 >> c))) << c) | (((long) Float.floatToRawIntBits((int) (j5 & j))) & j)));
            gridDragDropStateV2.columnWidth = ((int) (lazyGridMeasuredItem2.size >> c)) + (-lazyGridState.getLayoutInfo().viewportStartOffset) + lazyGridState.getLayoutInfo().afterContentPadding;
            SnapshotStateList snapshotStateList = contentListState.list;
            int size2 = snapshotStateList.size() - 1;
            int i3 = ((StateListStateRecord) SnapshotKt.current(snapshotStateList.firstStateRecord)).structuralChange;
            while (true) {
                if (!(size2 >= 0)) {
                    obj3 = null;
                    break;
                }
                if (SnapshotStateListKt.getStructure(snapshotStateList) != i3) {
                    throw new ConcurrentModificationException();
                }
                SnapshotStateListKt.access$validateRange(size2, snapshotStateList.size());
                Object obj5 = snapshotStateList.get(size2);
                size2--;
                CommunalContentModel communalContentModel = (CommunalContentModel) obj5;
                communalContentModel.getClass();
                if (communalContentModel instanceof CommunalContentModel.WidgetContent) {
                    obj3 = obj5;
                    break;
                }
            }
            CommunalContentModel communalContentModel2 = (CommunalContentModel) obj3;
            if (communalContentModel2 != null && gridDragDropStateV2.getDraggingItemLayoutInfo() != null) {
                int span = communalContentModel2.getSize().getSpan();
                LazyGridItemInfo draggingItemLayoutInfo = gridDragDropStateV2.getDraggingItemLayoutInfo();
                draggingItemLayoutInfo.getClass();
                if (span > ((LazyGridMeasuredItem) draggingItemLayoutInfo).span) {
                    contentListState.list.add(gridDragDropStateV2.spacer);
                }
            }
            String draggingItemKey = gridDragDropState.dragDropState.getDraggingItemKey();
            draggingItemKey.getClass();
            baseCommunalViewModel.onReorderWidgetStart(draggingItemKey);
        }
        return Unit.INSTANCE;
    }
}
