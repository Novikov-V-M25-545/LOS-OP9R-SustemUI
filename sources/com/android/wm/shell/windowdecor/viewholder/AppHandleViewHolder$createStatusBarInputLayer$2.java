package com.android.wm.shell.windowdecor.viewholder;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleViewHolder$createStatusBarInputLayer$2 implements View.OnTouchListener {
    public /* synthetic */ AppHandleViewHolder this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.this$0.inputManager.pilferPointers(view.getViewRootImpl().getInputToken());
        }
        this.this$0.captionHandle.dispatchTouchEvent(motionEvent);
        return true;
    }
}
