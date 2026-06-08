package com.android.systemui.controls.ui;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlViewHolder$bindData$2$1 implements View.OnLongClickListener {
    public /* synthetic */ ControlViewHolder this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ControlViewHolder controlViewHolder = this.this$0;
        controlViewHolder.controlActionCoordinator.longPress(controlViewHolder);
        return true;
    }
}
