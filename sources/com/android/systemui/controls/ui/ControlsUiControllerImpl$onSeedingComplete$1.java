package com.android.systemui.controls.ui;

import android.view.ViewGroup;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.ui.SelectedItem;
import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$onSeedingComplete$1 implements Consumer {
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object next;
        if (((Boolean) obj).booleanValue()) {
            ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
            ((ControlsControllerImpl) ((ControlsController) controlsUiControllerImpl.controlsController.get())).getClass();
            Iterator it = Favorites.getAllStructures().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int size = ((StructureInfo) next).controls.size();
                    do {
                        Object next2 = it.next();
                        int size2 = ((StructureInfo) next2).controls.size();
                        if (size < size2) {
                            next = next2;
                            size = size2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            StructureInfo structureInfo = (StructureInfo) next;
            controlsUiControllerImpl.selectedItem = structureInfo != null ? new SelectedItem.StructureItem(structureInfo) : SelectedItem.EMPTY_SELECTION;
            ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
            controlsUiControllerImpl2.updatePreferences(controlsUiControllerImpl2.selectedItem);
        }
        ControlsUiControllerImpl controlsUiControllerImpl3 = this.this$0;
        ViewGroup viewGroup = controlsUiControllerImpl3.parent;
        ControlsUiControllerImpl.reload$default(controlsUiControllerImpl3, viewGroup != null ? viewGroup : null);
    }
}
