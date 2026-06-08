package com.android.systemui.screenshot.ui.binder;

import android.view.MotionEvent;
import com.android.systemui.screenshot.FloatingWindowUtil;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.screenshot.ui.SwipeGestureListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ScreenshotShelfViewBinder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((ScreenshotShelfViewProxy$$ExternalSyntheticLambda0) obj2).invoke(ScreenshotEvent.SCREENSHOT_SWIPE_DISMISSED, (Float) obj);
                return Unit.INSTANCE;
            default:
                SwipeGestureListener swipeGestureListener = (SwipeGestureListener) obj2;
                MotionEvent motionEvent = (MotionEvent) obj;
                ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 screenshotShelfViewBinder$$ExternalSyntheticLambda0 = swipeGestureListener.onDismiss;
                ScreenshotShelfView screenshotShelfView = swipeGestureListener.view;
                motionEvent.offsetLocation(screenshotShelfView.getTranslationX(), 0.0f);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    z = true;
                    if (actionMasked == 1) {
                        swipeGestureListener.velocityTracker.computeCurrentVelocity(1);
                        float xVelocity = swipeGestureListener.velocityTracker.getXVelocity();
                        screenshotShelfView.setTranslationX((((motionEvent.getEventTime() - swipeGestureListener.previousTime) * xVelocity) + swipeGestureListener.previousX) - swipeGestureListener.startX);
                        if (Math.abs(xVelocity) > FloatingWindowUtil.dpToPx(swipeGestureListener.displayMetrics, 0.8f) || Math.abs(screenshotShelfView.getTranslationX()) > FloatingWindowUtil.dpToPx(swipeGestureListener.displayMetrics, 80.0f)) {
                            screenshotShelfViewBinder$$ExternalSyntheticLambda0.invoke(Float.valueOf(xVelocity));
                            return Boolean.valueOf(z);
                        }
                        swipeGestureListener.onCancel.invoke();
                        swipeGestureListener.velocityTracker.clear();
                    } else if (actionMasked == 2) {
                        swipeGestureListener.velocityTracker.addMovement(motionEvent);
                        screenshotShelfView.setTranslationX(motionEvent.getRawX() - swipeGestureListener.startX);
                        swipeGestureListener.previousX = motionEvent.getRawX();
                        swipeGestureListener.previousTime = motionEvent.getEventTime();
                    }
                } else {
                    swipeGestureListener.velocityTracker.addMovement(motionEvent);
                    swipeGestureListener.startX = motionEvent.getRawX();
                    swipeGestureListener.previousX = motionEvent.getRawX();
                    swipeGestureListener.previousTime = motionEvent.getEventTime();
                }
                z = false;
                return Boolean.valueOf(z);
        }
    }
}
