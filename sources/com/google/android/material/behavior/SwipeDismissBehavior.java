package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.widget.ViewDragHelper;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior extends CoordinatorLayout.Behavior {
    public final AnonymousClass1 dragCallback;
    public boolean interceptingEvents;
    public boolean requestingDisallowInterceptTouchEvent;
    public ViewDragHelper viewDragHelper;
    public int swipeDirection = 2;
    public float alphaStartSwipeDistance = 0.0f;
    public float alphaEndSwipeDistance = 0.5f;

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements AccessibilityViewCommand {
        public /* synthetic */ SwipeDismissBehavior this$0;

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public final boolean perform(View view) {
            SwipeDismissBehavior swipeDismissBehavior = this.this$0;
            if (!swipeDismissBehavior.canSwipeDismissView()) {
                return false;
            }
            boolean z = view.getLayoutDirection() == 1;
            int i = swipeDismissBehavior.swipeDirection;
            int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            view.offsetLeftAndRight(width);
            view.setAlpha(0.0f);
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnDismissListener {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettleRunnable implements Runnable {
        public /* synthetic */ SwipeDismissBehavior this$0;
        public View view;

        @Override // java.lang.Runnable
        public final void run() {
            ViewDragHelper viewDragHelper = this.this$0.viewDragHelper;
            if (viewDragHelper == null || !viewDragHelper.continueSettling()) {
                return;
            }
            this.view.postOnAnimation(this);
        }
    }

    public SwipeDismissBehavior() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.activePointerId = -1;
        VarHandle.storeStoreFence();
        this.dragCallback = anonymousClass1;
    }

    public boolean canSwipeDismissView() {
        return true;
    }

    public OnDismissListener getListener() {
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.interceptingEvents;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.interceptingEvents = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.interceptingEvents = false;
        }
        if (zIsPointInChildBounds) {
            if (this.viewDragHelper == null) {
                this.viewDragHelper = ViewDragHelper.create(coordinatorLayout, this.dragCallback);
            }
            if (!this.requestingDisallowInterceptTouchEvent && this.viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            ViewCompat.removeActionWithId(view, 1048576);
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 0);
            if (canSwipeDismissView()) {
                AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                ViewCompat.replaceAccessibilityAction(view, accessibilityActionCompat, null, anonymousClass2);
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.viewDragHelper == null) {
            return false;
        }
        if (this.requestingDisallowInterceptTouchEvent && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.viewDragHelper.processTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends ViewDragHelper.Callback {
        public int activePointerId;
        public int originalCapturedViewLeft;
        public /* synthetic */ SwipeDismissBehavior this$0;

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final int clampViewPositionHorizontal(View view, int i) {
            int width;
            int width2;
            int width3;
            boolean z = view.getLayoutDirection() == 1;
            int i2 = this.this$0.swipeDirection;
            if (i2 == 0) {
                if (z) {
                    width = this.originalCapturedViewLeft - view.getWidth();
                    width2 = this.originalCapturedViewLeft;
                } else {
                    width = this.originalCapturedViewLeft;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i2 != 1) {
                width = this.originalCapturedViewLeft - view.getWidth();
                width2 = this.originalCapturedViewLeft + view.getWidth();
            } else if (z) {
                width = this.originalCapturedViewLeft;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.originalCapturedViewLeft - view.getWidth();
                width2 = this.originalCapturedViewLeft;
            }
            return Math.min(Math.max(width, i), width2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final int clampViewPositionVertical(View view, int i) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final int getViewHorizontalDragRange(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final void onViewCaptured(View view, int i) {
            SwipeDismissBehavior swipeDismissBehavior = this.this$0;
            this.activePointerId = i;
            this.originalCapturedViewLeft = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                swipeDismissBehavior.requestingDisallowInterceptTouchEvent = true;
                parent.requestDisallowInterceptTouchEvent(true);
                swipeDismissBehavior.requestingDisallowInterceptTouchEvent = false;
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final void onViewPositionChanged(View view, int i, int i2) {
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = this.this$0;
            float f = width * swipeDismissBehavior.alphaStartSwipeDistance;
            float width2 = view.getWidth() * swipeDismissBehavior.alphaEndSwipeDistance;
            float fAbs = Math.abs(i - this.originalCapturedViewLeft);
            if (fAbs <= f) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onViewReleased(android.view.View r8, float r9, float r10) {
            /*
                r7 = this;
                r10 = -1
                r7.activePointerId = r10
                int r10 = r8.getWidth()
                com.google.android.material.behavior.SwipeDismissBehavior r0 = r7.this$0
                r1 = 0
                int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r2 == 0) goto L36
                int r3 = r8.getLayoutDirection()
                r4 = 1
                if (r3 != r4) goto L17
                r3 = r4
                goto L18
            L17:
                r3 = 0
            L18:
                int r5 = r0.swipeDirection
                r6 = 2
                if (r5 != r6) goto L1e
                goto L4f
            L1e:
                if (r5 != 0) goto L2a
                if (r3 == 0) goto L27
                int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r2 >= 0) goto L63
                goto L4f
            L27:
                if (r2 <= 0) goto L63
                goto L4f
            L2a:
                if (r5 != r4) goto L63
                if (r3 == 0) goto L31
                if (r2 <= 0) goto L63
                goto L4f
            L31:
                int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r2 >= 0) goto L63
                goto L4f
            L36:
                int r2 = r8.getLeft()
                int r3 = r7.originalCapturedViewLeft
                int r2 = r2 - r3
                int r3 = r8.getWidth()
                float r3 = (float) r3
                r4 = 1056964608(0x3f000000, float:0.5)
                float r3 = r3 * r4
                int r3 = java.lang.Math.round(r3)
                int r2 = java.lang.Math.abs(r2)
                if (r2 < r3) goto L63
            L4f:
                int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r9 < 0) goto L5e
                int r9 = r8.getLeft()
                int r1 = r7.originalCapturedViewLeft
                if (r9 >= r1) goto L5c
                goto L5e
            L5c:
                int r1 = r1 + r10
                goto L65
            L5e:
                int r7 = r7.originalCapturedViewLeft
                int r1 = r7 - r10
                goto L65
            L63:
                int r1 = r7.originalCapturedViewLeft
            L65:
                androidx.customview.widget.ViewDragHelper r7 = r0.viewDragHelper
                int r9 = r8.getTop()
                boolean r7 = r7.settleCapturedViewAt(r1, r9)
                if (r7 == 0) goto L80
                com.google.android.material.behavior.SwipeDismissBehavior$SettleRunnable r7 = new com.google.android.material.behavior.SwipeDismissBehavior$SettleRunnable
                r7.<init>()
                r7.this$0 = r0
                r7.view = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                r8.postOnAnimation(r7)
            L80:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.AnonymousClass1.onViewReleased(android.view.View, float, float):void");
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final boolean tryCaptureView(View view, int i) {
            int i2 = this.activePointerId;
            return (i2 == -1 || i2 == i) && this.this$0.canSwipeDismissView();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final void onViewDragStateChanged(int i) {
        }
    }
}
