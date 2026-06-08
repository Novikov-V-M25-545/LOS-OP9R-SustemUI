package com.android.systemui.controls.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$createDropDown$2$onClick$1$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ ControlsPopupMenu $this_apply;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        SelectionItem selectionItem = (SelectionItem) adapterView.getItemAtPosition(i);
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        if (controlsUiControllerImpl.maybeUpdateSelectedItem(selectionItem)) {
            ViewGroup viewGroup = controlsUiControllerImpl.parent;
            if (viewGroup == null) {
                viewGroup = null;
            }
            ControlsUiControllerImpl.reload$default(controlsUiControllerImpl, viewGroup);
        }
        this.$this_apply.dismiss();
    }
}
