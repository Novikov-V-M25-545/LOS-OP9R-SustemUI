package com.android.systemui.controls.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import com.android.systemui.controls.controller.StructureInfo;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$createMenu$1 implements View.OnClickListener {
    public /* synthetic */ OverflowMenuAdapter $adapter;
    public /* synthetic */ ImageView $anchor;
    public /* synthetic */ StructureInfo $selectedStructure;
    public /* synthetic */ SelectionItem $selectionItem;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        ControlsPopupMenu controlsPopupMenu = new ControlsPopupMenu(this.this$0.popupThemedContext);
        ImageView imageView = this.$anchor;
        OverflowMenuAdapter overflowMenuAdapter = this.$adapter;
        ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
        StructureInfo structureInfo = this.$selectedStructure;
        SelectionItem selectionItem = this.$selectionItem;
        controlsPopupMenu.setWidth(-2);
        controlsPopupMenu.setAnchorView(imageView);
        controlsPopupMenu.setDropDownGravity(8388613);
        controlsPopupMenu.setAdapter(overflowMenuAdapter);
        ControlsUiControllerImpl$createMenu$1$onClick$1$1 controlsUiControllerImpl$createMenu$1$onClick$1$1 = new ControlsUiControllerImpl$createMenu$1$onClick$1$1();
        controlsUiControllerImpl$createMenu$1$onClick$1$1.this$0 = controlsUiControllerImpl2;
        controlsUiControllerImpl$createMenu$1$onClick$1$1.$selectedStructure = structureInfo;
        controlsUiControllerImpl$createMenu$1$onClick$1$1.$selectionItem = selectionItem;
        controlsUiControllerImpl$createMenu$1$onClick$1$1.$this_apply = controlsPopupMenu;
        VarHandle.storeStoreFence();
        controlsPopupMenu.setOnItemClickListener(controlsUiControllerImpl$createMenu$1$onClick$1$1);
        controlsPopupMenu.show();
        ListView listView = controlsPopupMenu.getListView();
        if (listView != null) {
            ControlsUiControllerImpl$showControlsView$3$2$1 controlsUiControllerImpl$showControlsView$3$2$1 = new ControlsUiControllerImpl$showControlsView$3$2$1(2);
            controlsUiControllerImpl$showControlsView$3$2$1.this$0 = controlsPopupMenu;
            VarHandle.storeStoreFence();
            listView.post(controlsUiControllerImpl$showControlsView$3$2$1);
        }
        controlsUiControllerImpl.popup = controlsPopupMenu;
    }
}
