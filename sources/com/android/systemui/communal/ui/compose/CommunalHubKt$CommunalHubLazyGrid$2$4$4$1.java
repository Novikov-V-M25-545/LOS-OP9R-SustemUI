package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.ui.viewmodel.DragHandle;
import com.android.systemui.communal.ui.viewmodel.ResizeInfo;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$CommunalHubLazyGrid$2$4$4$1 implements Function1 {
    public /* synthetic */ ContentListState $contentListState;
    public /* synthetic */ int $index;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map mapEmptyMap;
        ResizeInfo resizeInfo = (ResizeInfo) obj;
        ContentListState contentListState = this.$contentListState;
        int i = this.$index;
        SnapshotStateList snapshotStateList = contentListState.list;
        CommunalContentModel communalContentModel = (CommunalContentModel) snapshotStateList.get(i);
        int span = communalContentModel.getSize().getSpan();
        int i2 = resizeInfo.spans + span;
        if (span != i2 && (communalContentModel instanceof CommunalContentModel.WidgetContent.Widget)) {
            CommunalContentModel.WidgetContent.Widget widget = (CommunalContentModel.WidgetContent.Widget) communalContentModel;
            int i3 = widget.appWidgetId;
            snapshotStateList.set(i, new CommunalContentModel.WidgetContent.Widget(widget.appWidgetId, widget.rank, widget.providerInfo, widget.inQuietMode, CommunalContentSize.Responsive.m949boximpl(i2)));
            int i4 = i - 1;
            CommunalContentModel communalContentModel2 = (CommunalContentModel) CollectionsKt.getOrNull(i4, snapshotStateList);
            if (resizeInfo.isExpanding && resizeInfo.fromHandle == DragHandle.TOP && (communalContentModel2 instanceof CommunalContentModel.WidgetContent.Widget)) {
                SnapshotStateList snapshotStateList2 = contentListState.list;
                snapshotStateList2.add(i, snapshotStateList2.remove(i4));
                mapEmptyMap = MapsKt.mapOf(new Pair(Integer.valueOf(((CommunalContentModel.WidgetContent.Widget) communalContentModel2).appWidgetId), Integer.valueOf(i)), new Pair(Integer.valueOf(i3), Integer.valueOf(i4)));
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Map map = mapEmptyMap;
            ((ContentListStateKt$rememberContentListState$1$4) contentListState.onResizeWidget).invoke(Integer.valueOf(i3), Integer.valueOf(i2), map, widget.componentName, Integer.valueOf(widget.rank));
        }
        return Unit.INSTANCE;
    }
}
