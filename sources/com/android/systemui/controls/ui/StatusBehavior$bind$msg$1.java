package com.android.systemui.controls.ui;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBehavior$bind$msg$1 implements View.OnClickListener {
    public /* synthetic */ ControlWithState $cws;
    public /* synthetic */ StatusBehavior this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StatusBehavior statusBehavior = this.this$0;
        ControlViewHolder controlViewHolder = statusBehavior.cvh;
        if (controlViewHolder == null) {
            controlViewHolder = null;
        }
        StatusBehavior.access$showNotFoundDialog(statusBehavior, controlViewHolder, this.$cws);
    }
}
