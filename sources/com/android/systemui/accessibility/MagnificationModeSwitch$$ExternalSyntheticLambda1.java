package com.android.systemui.accessibility;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationModeSwitch$$ExternalSyntheticLambda1 implements View.OnTouchListener {
    public /* synthetic */ MagnificationModeSwitch f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MagnificationModeSwitch magnificationModeSwitch = this.f$0;
        if (magnificationModeSwitch.mIsVisible) {
            return magnificationModeSwitch.mGestureDetector.onTouch(view, motionEvent);
        }
        return false;
    }
}
