package com.android.wm.shell.pip.phone;

import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.IWindowManager;
import android.view.InputChannel;
import android.view.InputEvent;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipInputConsumer {
    public InputEventReceiver mInputEventReceiver;
    public PipController$$ExternalSyntheticLambda5 mListener;
    public ShellExecutor mMainExecutor;
    public String mName;
    public PipController$$ExternalSyntheticLambda5 mRegistrationListener;
    public IBinder mToken;
    public IWindowManager mWindowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InputEventReceiver extends BatchedInputEventReceiver {
        public InputEventReceiver(InputChannel inputChannel, Looper looper, Choreographer choreographer) {
            super(inputChannel, looper, choreographer);
        }

        public final void onInputEvent(InputEvent inputEvent) {
            try {
                PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = PipInputConsumer.this.mListener;
                if (pipController$$ExternalSyntheticLambda5 != null) {
                    pipController$$ExternalSyntheticLambda5.onInputEvent(inputEvent);
                }
            } finally {
                finishInputEvent(inputEvent, true);
            }
        }
    }

    public final void registerInputConsumer() {
        if (this.mInputEventReceiver != null) {
            return;
        }
        InputChannel inputChannel = new InputChannel();
        try {
            this.mWindowManager.destroyInputConsumer(this.mToken, 0);
            this.mWindowManager.createInputConsumer(this.mToken, this.mName, 0, inputChannel);
        } catch (RemoteException e) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -678909581970427432L, 0, "PipInputConsumer", String.valueOf(e));
            }
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipInputConsumer$$ExternalSyntheticLambda0 pipInputConsumer$$ExternalSyntheticLambda0 = new PipInputConsumer$$ExternalSyntheticLambda0();
        pipInputConsumer$$ExternalSyntheticLambda0.f$0 = this;
        pipInputConsumer$$ExternalSyntheticLambda0.f$1 = inputChannel;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(pipInputConsumer$$ExternalSyntheticLambda0);
    }
}
