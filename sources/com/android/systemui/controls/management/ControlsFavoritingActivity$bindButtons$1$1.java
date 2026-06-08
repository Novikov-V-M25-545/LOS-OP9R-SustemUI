package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsFavoritingActivity$bindButtons$1$1 implements View.OnClickListener {
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ ControlsFavoritingActivity this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        if (controlsFavoritingActivity.component == null) {
            return;
        }
        ControlsFavoritingActivity.access$saveFavorites(controlsFavoritingActivity);
        ControlsFavoritingActivity controlsFavoritingActivity2 = this.this$0;
        Intent intent = new Intent(this.$this_apply.getContext(), (Class<?>) ControlsEditingActivity.class);
        ControlsFavoritingActivity controlsFavoritingActivity3 = this.this$0;
        intent.putExtra("android.intent.extra.COMPONENT_NAME", controlsFavoritingActivity3.component);
        intent.putExtra("extra_app_label", controlsFavoritingActivity3.appName);
        intent.putExtra("extra_from_favoriting", true);
        List list = controlsFavoritingActivity3.listOfStructures;
        ViewPager2 viewPager2 = controlsFavoritingActivity3.structurePager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        intent.putExtra("extra_structure", ((StructureContainer) list.get(viewPager2.mCurrentItem)).structureName);
        controlsFavoritingActivity2.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this.this$0, new Pair[0]).toBundle());
    }
}
