package com.android.systemui.communal.ui.compose;

import android.content.ComponentName;
import android.os.UserHandle;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContentListState {
    public SnapshotStateList list;
    public ContentListStateKt$$ExternalSyntheticLambda0 onAddWidget;
    public Function4 onDeleteWidget;
    public Function1 onReorderWidgets;
    public Function5 onResizeWidget;

    public final boolean isItemEditable(Object obj) {
        Object next;
        ListIterator listIterator = this.list.listIterator();
        while (true) {
            StateListIterator stateListIterator = (StateListIterator) listIterator;
            if (!stateListIterator.hasNext()) {
                next = null;
                break;
            }
            next = stateListIterator.next();
            if (Intrinsics.areEqual(((CommunalContentModel) next).getKey(), obj)) {
                break;
            }
        }
        CommunalContentModel communalContentModel = (CommunalContentModel) next;
        if (communalContentModel != null) {
            return communalContentModel instanceof CommunalContentModel.WidgetContent;
        }
        return false;
    }

    public final void onRemove(int i) {
        SnapshotStateList snapshotStateList = this.list;
        CommunalContentModel communalContentModel = (CommunalContentModel) snapshotStateList.get(i);
        communalContentModel.getClass();
        if (communalContentModel instanceof CommunalContentModel.WidgetContent) {
            CommunalContentModel.WidgetContent widgetContent = (CommunalContentModel.WidgetContent) snapshotStateList.get(i);
            snapshotStateList.remove(i);
            ((ContentListStateKt$rememberContentListState$1$2) this.onDeleteWidget).invoke(Integer.valueOf(widgetContent.getAppWidgetId()), widgetContent.getKey(), widgetContent.getComponentName(), Integer.valueOf(widgetContent.getRank()));
        }
    }

    public final void onSaveList(ComponentName componentName, UserHandle userHandle, Integer num) {
        if (componentName != null && userHandle != null && num != null) {
            this.onAddWidget.invoke(componentName, userHandle, num);
            return;
        }
        SnapshotStateList snapshotStateList = this.list;
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = snapshotStateList.listIterator();
        int i = 0;
        while (true) {
            StateListIterator stateListIterator = (StateListIterator) listIterator;
            if (!stateListIterator.hasNext()) {
                ((ContentListStateKt$rememberContentListState$1$3) this.onReorderWidgets).invoke(MapsKt.toMap(arrayList));
                return;
            }
            Object next = stateListIterator.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            CommunalContentModel communalContentModel = (CommunalContentModel) next;
            Pair pair = communalContentModel instanceof CommunalContentModel.WidgetContent ? new Pair(Integer.valueOf(((CommunalContentModel.WidgetContent) communalContentModel).getAppWidgetId()), Integer.valueOf(i)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
            i = i2;
        }
    }

    public final void swapItems(int i, int i2) {
        SnapshotStateList snapshotStateList = this.list;
        CommunalContentModel communalContentModel = (CommunalContentModel) snapshotStateList.get(i);
        CommunalContentModel communalContentModel2 = (CommunalContentModel) snapshotStateList.get(i2);
        snapshotStateList.set(i2, communalContentModel);
        snapshotStateList.set(i, communalContentModel2);
    }
}
