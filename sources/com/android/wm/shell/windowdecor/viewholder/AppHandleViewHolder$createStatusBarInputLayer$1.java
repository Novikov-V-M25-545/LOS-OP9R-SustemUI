package com.android.wm.shell.windowdecor.viewholder;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleViewHolder$createStatusBarInputLayer$1 implements View.OnHoverListener {
    public /* synthetic */ AppHandleViewHolder this$0;

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        return this.this$0.captionHandle.onHoverEvent(motionEvent);
    }
}
