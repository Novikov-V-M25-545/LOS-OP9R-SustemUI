package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsEditingActivity$bindButtons$1$1 implements View.OnClickListener {
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ ControlsEditingActivity this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2 = this.this$0.saveButton;
        if (view2 == null) {
            view2 = null;
        }
        if (view2.isEnabled()) {
            Toast.makeText(this.this$0.getApplicationContext(), R.string.controls_favorite_toast_no_changes, 0).show();
        }
        ControlsEditingActivity controlsEditingActivity = this.this$0;
        if (controlsEditingActivity.isFromFavoriting) {
            controlsEditingActivity.animateExitAndFinish();
            return;
        }
        Intent intent = new Intent(this.$this_apply.getContext(), (Class<?>) ControlsFavoritingActivity.class);
        ControlsEditingActivity controlsEditingActivity2 = this.this$0;
        CharSequence charSequence = controlsEditingActivity2.structure;
        if (charSequence == null) {
            charSequence = null;
        }
        intent.putExtra("extra_structure", charSequence);
        ComponentName componentName = controlsEditingActivity2.component;
        intent.putExtra("android.intent.extra.COMPONENT_NAME", componentName != null ? componentName : null);
        intent.putExtra("extra_app_label", controlsEditingActivity2.getIntent().getCharSequenceExtra("extra_app_label"));
        intent.putExtra("extra_source", (byte) 2);
        controlsEditingActivity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this.this$0, new Pair[0]).toBundle());
    }
}
