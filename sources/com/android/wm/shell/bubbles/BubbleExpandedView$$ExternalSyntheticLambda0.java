package com.android.wm.shell.bubbles;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleExpandedView$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public /* synthetic */ BubbleExpandedView f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        BubbleExpandedView bubbleExpandedView = this.f$0;
        if (bubbleExpandedView.mTaskView == null) {
            return false;
        }
        Rect rect = new Rect();
        bubbleExpandedView.mTaskView.getBoundsOnScreen(rect);
        if (motionEvent.getRawY() < rect.top || motionEvent.getRawY() > rect.bottom) {
            return false;
        }
        return motionEvent.getRawX() < ((float) rect.left) || motionEvent.getRawX() > ((float) rect.right);
    }
}
