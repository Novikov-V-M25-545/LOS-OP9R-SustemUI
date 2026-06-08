package com.android.systemui.controls.ui;

import android.view.View;
import android.widget.ListView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$createDropDown$2 implements View.OnClickListener {
    public /* synthetic */ ItemAdapter $adapter;
    public /* synthetic */ View $anchor;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        ControlsPopupMenu controlsPopupMenu = new ControlsPopupMenu(this.this$0.popupThemedContext);
        View view2 = this.$anchor;
        ItemAdapter itemAdapter = this.$adapter;
        ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
        controlsPopupMenu.setAnchorView(view2);
        controlsPopupMenu.setWidth(-1);
        controlsPopupMenu.setAdapter(itemAdapter);
        ControlsUiControllerImpl$createDropDown$2$onClick$1$1 controlsUiControllerImpl$createDropDown$2$onClick$1$1 = new ControlsUiControllerImpl$createDropDown$2$onClick$1$1();
        controlsUiControllerImpl$createDropDown$2$onClick$1$1.this$0 = controlsUiControllerImpl2;
        controlsUiControllerImpl$createDropDown$2$onClick$1$1.$this_apply = controlsPopupMenu;
        VarHandle.storeStoreFence();
        controlsPopupMenu.setOnItemClickListener(controlsUiControllerImpl$createDropDown$2$onClick$1$1);
        controlsPopupMenu.show();
        ListView listView = controlsPopupMenu.getListView();
        if (listView != null) {
            ControlsUiControllerImpl$showControlsView$3$2$1 controlsUiControllerImpl$showControlsView$3$2$1 = new ControlsUiControllerImpl$showControlsView$3$2$1(1);
            controlsUiControllerImpl$showControlsView$3$2$1.this$0 = controlsPopupMenu;
            VarHandle.storeStoreFence();
            listView.post(controlsUiControllerImpl$showControlsView$3$2$1);
        }
        controlsUiControllerImpl.popup = controlsPopupMenu;
    }
}
