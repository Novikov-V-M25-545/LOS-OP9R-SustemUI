package com.android.systemui.mediaprojection.permission;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1 implements View.OnClickListener {
    public /* synthetic */ View.OnClickListener $listener;
    public /* synthetic */ BaseMediaProjectionPermissionContentManager this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.shouldLogCancel = false;
        View.OnClickListener onClickListener = this.$listener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
