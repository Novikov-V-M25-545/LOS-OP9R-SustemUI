package com.android.systemui.controls.management;

import android.view.View;
import android.widget.Button;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.controls.management.ControlsModel;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsFavoritingActivity$controlsModelCallback$1 implements ControlsModel.ControlsModelCallback {
    public /* synthetic */ ControlsFavoritingActivity this$0;

    @Override // com.android.systemui.controls.management.ControlsModel.ControlsModelCallback
    public final void onChange() {
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        List list = controlsFavoritingActivity.listOfStructures;
        ViewPager2 viewPager2 = controlsFavoritingActivity.structurePager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        StructureContainer structureContainer = (StructureContainer) list.get(viewPager2.mCurrentItem);
        Button button = controlsFavoritingActivity.rearrangeButton;
        (button != null ? button : null).setEnabled(!structureContainer.model.getFavorites().isEmpty());
    }

    @Override // com.android.systemui.controls.management.ControlsModel.ControlsModelCallback
    public final void onFirstChange() {
        View view = this.this$0.doneButton;
        if (view == null) {
            view = null;
        }
        view.setEnabled(true);
    }
}
