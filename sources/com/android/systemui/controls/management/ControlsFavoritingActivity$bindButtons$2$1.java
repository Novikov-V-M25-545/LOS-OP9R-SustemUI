package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import com.android.systemui.controls.ui.ControlsActivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsFavoritingActivity$bindButtons$2$1 implements View.OnClickListener {
    public /* synthetic */ ControlsFavoritingActivity this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        if (controlsFavoritingActivity.component == null) {
            return;
        }
        ControlsFavoritingActivity.access$saveFavorites(controlsFavoritingActivity);
        this.this$0.animateExitAndFinish$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
        ControlsFavoritingActivity controlsFavoritingActivity2 = this.this$0;
        controlsFavoritingActivity2.startActivity(new Intent(controlsFavoritingActivity2.getApplicationContext(), (Class<?>) ControlsActivity.class), ActivityOptions.makeSceneTransitionAnimation(controlsFavoritingActivity2, new Pair[0]).toBundle());
    }
}
