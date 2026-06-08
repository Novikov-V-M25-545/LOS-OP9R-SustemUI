package com.android.systemui.deviceentry.ui.view;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsAccessibilityOverlayOverlappingView extends View {
    public Rect overlappingAccessibilityViewBounds;

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Rect rect = this.overlappingAccessibilityViewBounds;
        if (rect == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return true;
    }
}
