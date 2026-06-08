package com.android.wm.shell.compatui.letterbox;

import android.os.Handler;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.IWindowSession;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxInputDetector {
    public ReachabilityGestureListener letterboxListener;
    public InputDetectorState state;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EventReceiver extends InputEventReceiver {
        public GestureDetector eventDetector;

        public final void onInputEvent(InputEvent inputEvent) {
            finishInputEvent(inputEvent, this.eventDetector.onTouchEvent((MotionEvent) inputEvent));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InputDetectorState {
        public int displayId;
        public Handler handler;
        public SurfaceControl inputSurface;
        public IBinder inputToken;
        public ReachabilityGestureListener letterboxListener;
        public EventReceiver receiver;
        public IWindowSession windowSession;
    }
}
