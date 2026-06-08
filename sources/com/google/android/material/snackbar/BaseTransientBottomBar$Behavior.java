package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior {
    public final BaseTransientBottomBar$BehaviorDelegate delegate;

    public BaseTransientBottomBar$Behavior() {
        BaseTransientBottomBar$BehaviorDelegate baseTransientBottomBar$BehaviorDelegate = new BaseTransientBottomBar$BehaviorDelegate();
        this.alphaStartSwipeDistance = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.alphaEndSwipeDistance = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.swipeDirection = 0;
        this.delegate = baseTransientBottomBar$BehaviorDelegate;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean canSwipeDismissView() {
        this.delegate.getClass();
        return false;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.delegate.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                synchronized (SnackbarManager.getInstance().lock) {
                }
            }
        } else if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            synchronized (SnackbarManager.getInstance().lock) {
            }
        }
        return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
    }
}
