package com.android.wm.shell.compatui.letterbox.events;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.suppliers.WindowContainerTransactionSupplier;
import com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReachabilityGestureListener extends GestureDetector.SimpleOnGestureListener {
    public Rect activityBounds;
    public LetterboxAnimationHandler animationHandler;
    public LetterboxState letterboxState;
    public int taskId;
    public WindowContainerToken token;
    public Transitions transitions;
    public WindowContainerTransactionSupplier wctSupplier;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        if (this.activityBounds.contains(rawX, rawY)) {
            return false;
        }
        this.letterboxState.lastInputSourceId = this.taskId;
        this.wctSupplier.getClass();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        WindowContainerToken windowContainerToken = this.token;
        windowContainerToken.getClass();
        windowContainerTransaction.setReachabilityOffset(windowContainerToken, this.taskId, rawX, rawY);
        this.transitions.startTransition(1023, windowContainerTransaction, this.animationHandler);
        return true;
    }
}
