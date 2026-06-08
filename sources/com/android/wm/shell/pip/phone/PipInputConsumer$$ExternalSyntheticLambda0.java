package com.android.wm.shell.pip.phone;

import android.os.Looper;
import android.view.Choreographer;
import android.view.InputChannel;
import com.android.wm.shell.pip.phone.PipInputConsumer.InputEventReceiver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipInputConsumer$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PipInputConsumer f$0;
    public /* synthetic */ InputChannel f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipInputConsumer pipInputConsumer = this.f$0;
        pipInputConsumer.mInputEventReceiver = pipInputConsumer.new InputEventReceiver(this.f$1, Looper.myLooper(), Choreographer.getInstance());
        PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = pipInputConsumer.mRegistrationListener;
        if (pipController$$ExternalSyntheticLambda5 != null) {
            pipController$$ExternalSyntheticLambda5.f$0.onRegistrationChanged(true);
        }
    }
}
