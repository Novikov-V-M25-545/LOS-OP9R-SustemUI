package com.android.keyguard;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPatternViewController$$ExternalSyntheticLambda2 implements View.OnTouchListener {
    public /* synthetic */ KeyguardPatternViewController f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        KeyguardPatternViewController keyguardPatternViewController = this.f$0;
        keyguardPatternViewController.getClass();
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        keyguardPatternViewController.mFalsingCollector.avoidGesture();
        return false;
    }
}
