package com.android.systemui.controls.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.management.ControlsEditingActivity;
import com.android.systemui.controls.management.ControlsFavoritingActivity;
import com.android.systemui.controls.management.ControlsProviderSelectorActivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$createMenu$1$onClick$1$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ StructureInfo $selectedStructure;
    public /* synthetic */ SelectionItem $selectionItem;
    public /* synthetic */ ControlsPopupMenu $this_apply;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (j == 0) {
            ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
            Intent intent = controlsUiControllerImpl.openAppIntent;
            if (intent != null) {
                controlsUiControllerImpl.startActivity(intent, false);
            }
        } else if (j == 2) {
            ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
            Context context = controlsUiControllerImpl2.activityContext;
            if (context == null) {
                context = null;
            }
            Intent intent2 = new Intent(context, (Class<?>) ControlsProviderSelectorActivity.class);
            intent2.putExtra("back_should_exit", true);
            controlsUiControllerImpl2.startActivity(intent2, true);
        } else if (j == 1) {
            this.this$0.startTargetedActivity(this.$selectedStructure, ControlsFavoritingActivity.class);
        } else if (j == 3) {
            this.this$0.startTargetedActivity(this.$selectedStructure, ControlsEditingActivity.class);
        } else if (j == 4) {
            ControlsUiControllerImpl controlsUiControllerImpl3 = this.this$0;
            SelectionItem selectionItem = this.$selectionItem;
            controlsUiControllerImpl3.startRemovingApp$frameworks__base__packages__SystemUI__android_common__SystemUI_core(selectionItem.componentName, selectionItem.appName);
        }
        this.$this_apply.dismiss();
    }
}
