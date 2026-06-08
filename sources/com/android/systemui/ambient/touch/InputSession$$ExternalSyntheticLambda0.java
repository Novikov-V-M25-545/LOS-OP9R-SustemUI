package com.android.systemui.ambient.touch;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InputSession$$ExternalSyntheticLambda0 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ InputSession f$0;
    public /* synthetic */ InputChannelCompat$InputEventListener f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        InputSession inputSession = this.f$0;
        InputChannelCompat$InputEventListener inputChannelCompat$InputEventListener = this.f$1;
        boolean z = this.f$2;
        inputChannelCompat$InputEventListener.onInputEvent(inputEvent);
        if ((inputEvent instanceof MotionEvent) && inputSession.mGestureDetector.onTouchEvent((MotionEvent) inputEvent) && z && !inputSession.mPilfering) {
            inputSession.mPilfering = true;
            inputSession.mInputMonitor.mInputMonitor.pilferPointers();
        }
    }
}
