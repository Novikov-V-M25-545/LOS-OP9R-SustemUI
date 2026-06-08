package com.android.wm.shell.windowdecor.education;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopWindowingEducationPromoController$createEducationView$educationView$1$3 implements View.OnTouchListener {
    public /* synthetic */ DesktopWindowingEducationPromoController this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4) {
            return false;
        }
        this.this$0.hideEducation();
        return true;
    }
}
