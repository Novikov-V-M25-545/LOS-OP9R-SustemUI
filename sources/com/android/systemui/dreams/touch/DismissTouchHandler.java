package com.android.systemui.dreams.touch;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.dreams.DreamOverlayService;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DismissTouchHandler implements TouchHandler {
    public DreamOverlayService.AnonymousClass4 dismissCallback;

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onSessionStart(final TouchMonitor.TouchSessionImpl touchSessionImpl) {
        touchSessionImpl.mGestureListeners.add(new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.dreams.touch.DismissTouchHandler.onSessionStart.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                TouchMonitor.TouchSessionImpl touchSessionImpl2 = touchSessionImpl;
                DismissTouchHandler dismissTouchHandler = this;
                DismissTouchHandler$onSessionStart$1$onDown$1 dismissTouchHandler$onSessionStart$1$onDown$1 = new DismissTouchHandler$onSessionStart$1$onDown$1();
                dismissTouchHandler$onSessionStart$1$onDown$1.$session = touchSessionImpl2;
                dismissTouchHandler$onSessionStart$1$onDown$1.this$0 = dismissTouchHandler;
                VarHandle.storeStoreFence();
                touchSessionImpl2.mEventListeners.add(dismissTouchHandler$onSessionStart$1$onDown$1);
                return true;
            }
        });
    }
}
