package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DistanceTracker {
    public float startX = 0.0f;
    public float startY = 0.0f;

    public final DistanceGestureState processEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.startX = motionEvent.getX();
            this.startY = motionEvent.getY();
            return new Started(motionEvent.getX(), motionEvent.getY());
        }
        if (actionMasked == 1) {
            return new Finished(motionEvent.getX() - this.startX, motionEvent.getY() - this.startY);
        }
        if (actionMasked != 2) {
            return null;
        }
        return new Moving(motionEvent.getX() - this.startX, motionEvent.getY() - this.startY);
    }
}
