package androidx.navigationevent;

import android.window.BackEvent;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationEvent_androidKt {
    public static final NavigationEvent NavigationEvent(BackEvent backEvent) {
        int i;
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        float progress = backEvent.getProgress();
        int swipeEdge = backEvent.getSwipeEdge();
        if (swipeEdge != 0) {
            i = 1;
            if (swipeEdge != 1) {
                i = 2;
                if (swipeEdge != 2) {
                    throw new IllegalStateException(("Unexpected 'swipeEdge' value: " + backEvent.getSwipeEdge()).toString());
                }
            }
        } else {
            i = 0;
        }
        long frameTimeMillis = backEvent.getFrameTimeMillis();
        NavigationEvent navigationEvent = new NavigationEvent();
        navigationEvent.touchX = touchX;
        navigationEvent.touchY = touchY;
        navigationEvent.progress = progress;
        navigationEvent.swipeEdge = i;
        navigationEvent.frameTimeMillis = frameTimeMillis;
        VarHandle.storeStoreFence();
        return navigationEvent;
    }
}
