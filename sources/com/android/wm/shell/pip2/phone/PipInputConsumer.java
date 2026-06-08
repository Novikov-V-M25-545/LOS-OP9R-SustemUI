package com.android.wm.shell.pip2.phone;

import android.os.IBinder;
import android.os.Looper;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.IWindowManager;
import android.view.InputChannel;
import android.view.InputEvent;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipInputConsumer {
    public InputEventReceiver mInputEventReceiver;
    public PipTouchHandler$$ExternalSyntheticLambda9 mListener;
    public ShellExecutor mMainExecutor;
    public String mName;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipTouchHandler$$ExternalSyntheticLambda9 mRegistrationListener;
    public IBinder mToken;
    public IWindowManager mWindowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InputEventReceiver extends BatchedInputEventReceiver {
        public InputEventReceiver(InputChannel inputChannel, Looper looper, Choreographer choreographer) {
            super(inputChannel, looper, choreographer);
        }

        public final void onInputEvent(InputEvent inputEvent) {
            try {
                PipTouchHandler$$ExternalSyntheticLambda9 pipTouchHandler$$ExternalSyntheticLambda9 = PipInputConsumer.this.mListener;
                if (pipTouchHandler$$ExternalSyntheticLambda9 != null) {
                    pipTouchHandler$$ExternalSyntheticLambda9.onInputEvent(inputEvent);
                }
            } finally {
                finishInputEvent(inputEvent, true);
            }
        }
    }
}
