package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.ScrimController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrimController f$0;

    public /* synthetic */ ScrimController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScrimController scrimController = this.f$0;
        switch (i) {
            case 0:
                ScrimController.Callback callback = scrimController.mCallback;
                int i2 = 1;
                if (callback != null) {
                    callback.onDisplayBlanked();
                    scrimController.mScreenBlankingCallbackCalled = true;
                }
                ScrimController$$ExternalSyntheticLambda0 scrimController$$ExternalSyntheticLambda0 = new ScrimController$$ExternalSyntheticLambda0(i2);
                scrimController$$ExternalSyntheticLambda0.f$0 = scrimController;
                VarHandle.storeStoreFence();
                scrimController.mBlankingTransitionRunnable = scrimController$$ExternalSyntheticLambda0;
                int i3 = scrimController.mScreenOn ? 32 : 500;
                ScrimController.debugLog$1("Fading out scrims with delay: " + i3);
                scrimController.mHandler.postDelayed(scrimController.mBlankingTransitionRunnable, (long) i3);
                break;
            default:
                scrimController.mBlankingTransitionRunnable = null;
                scrimController.mPendingFrameCallback = null;
                scrimController.mBlankScreen = false;
                scrimController.updateScrims();
                break;
        }
    }
}
