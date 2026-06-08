package com.android.systemui.communal.ui.compose;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.os.UserHandle;
import android.view.DragEvent;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import com.android.systemui.communal.util.WidgetPickerIntentUtils$WidgetExtra;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropTargetStateKt$dragAndDropTarget$2 implements DragAndDropTarget {
    public /* synthetic */ MutableState $state$delegate;

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final boolean onDrop(DragAndDropEvent dragAndDropEvent) {
        ClipData.Item itemAt;
        Intent intent;
        DragAndDropTargetStateV2 dragAndDropTargetStateV2 = ((DragAndDropTargetState) this.$state$delegate.getValue()).dragDropState;
        Integer num = dragAndDropTargetStateV2.placeHolderIndex;
        if (num != null) {
            int iIntValue = num.intValue();
            ClipData clipData = dragAndDropEvent.dragEvent.getClipData();
            WidgetPickerIntentUtils$WidgetExtra widgetPickerIntentUtils$WidgetExtra = null;
            if (clipData.getItemCount() == 0) {
                clipData = null;
            }
            if (clipData != null && (itemAt = clipData.getItemAt(0)) != null && (intent = itemAt.getIntent()) != null) {
                ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.COMPONENT_NAME", ComponentName.class);
                UserHandle userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER", UserHandle.class);
                widgetPickerIntentUtils$WidgetExtra = new WidgetPickerIntentUtils$WidgetExtra();
                widgetPickerIntentUtils$WidgetExtra.componentName = componentName;
                widgetPickerIntentUtils$WidgetExtra.user = userHandle;
                VarHandle.storeStoreFence();
            }
            if (widgetPickerIntentUtils$WidgetExtra != null) {
                ComponentName componentName2 = widgetPickerIntentUtils$WidgetExtra.componentName;
                UserHandle userHandle2 = widgetPickerIntentUtils$WidgetExtra.user;
                if (componentName2 != null && userHandle2 != null) {
                    dragAndDropTargetStateV2.contentListState.onSaveList(componentName2, userHandle2, Integer.valueOf(iIntValue));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onEnded(DragAndDropEvent dragAndDropEvent) {
        DragAndDropTargetStateV2 dragAndDropTargetStateV2 = ((DragAndDropTargetState) this.$state$delegate.getValue()).dragDropState;
        dragAndDropTargetStateV2.placeHolderIndex = null;
        dragAndDropTargetStateV2.previousTargetItemKey = null;
        dragAndDropTargetStateV2.contentListState.list.remove(dragAndDropTargetStateV2.placeHolder);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onExited(DragAndDropEvent dragAndDropEvent) {
        DragAndDropTargetStateV2 dragAndDropTargetStateV2 = ((DragAndDropTargetState) this.$state$delegate.getValue()).dragDropState;
        dragAndDropTargetStateV2.placeHolderIndex = null;
        dragAndDropTargetStateV2.previousTargetItemKey = null;
        dragAndDropTargetStateV2.contentListState.list.remove(dragAndDropTargetStateV2.placeHolder);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onMoved(DragAndDropEvent dragAndDropEvent) {
        DragAndDropTargetStateV2 dragAndDropTargetStateV2 = ((DragAndDropTargetState) this.$state$delegate.getValue()).dragDropState;
        dragAndDropTargetStateV2.getClass();
        DragEvent dragEvent = dragAndDropEvent.dragEvent;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(dragEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(dragEvent.getY())) & 4294967295L);
        dragAndDropTargetStateV2.dragOffset = jFloatToRawIntBits;
        BufferedChannel bufferedChannel = dragAndDropTargetStateV2.scrollChannel;
        int i = dragAndDropTargetStateV2.columnWidth;
        Orientation orientation = dragAndDropTargetStateV2.state.getLayoutInfo().orientation;
        Orientation orientation2 = Orientation.Horizontal;
        float fIntBitsToFloat = orientation == orientation2 ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        float fIntBitsToFloat2 = orientation == orientation2 ? r6.getLayoutInfo().viewportEndOffset - Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : r6.getLayoutInfo().viewportEndOffset - Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        float f = dragAndDropTargetStateV2.autoScrollThreshold;
        bufferedChannel.mo2676trySendJP2dKIU(Float.valueOf(fIntBitsToFloat2 < f ? i - (-r6.getLayoutInfo().viewportStartOffset) : fIntBitsToFloat < f ? -(i - r6.getLayoutInfo().afterContentPadding) : 0.0f));
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onStarted(DragAndDropEvent dragAndDropEvent) {
        DragAndDropTargetStateV2 dragAndDropTargetStateV2 = ((DragAndDropTargetState) this.$state$delegate.getValue()).dragDropState;
        dragAndDropTargetStateV2.contentListState.list.add(dragAndDropTargetStateV2.placeHolder);
        dragAndDropTargetStateV2.placeHolderIndex = Integer.valueOf(r3.list.size() - 1);
    }
}
