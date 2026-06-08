package com.android.wm.shell.compatui.letterbox;

import android.os.RemoteException;
import com.android.wm.shell.compatui.letterbox.LetterboxInputDetector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LetterboxInputDetector$InputDetectorState$stop$1 implements Runnable {
    public /* synthetic */ LetterboxInputDetector.InputDetectorState $tmp0;

    @Override // java.lang.Runnable
    public final void run() {
        LetterboxInputDetector.InputDetectorState inputDetectorState = this.$tmp0;
        LetterboxInputDetector.EventReceiver eventReceiver = inputDetectorState.receiver;
        if (eventReceiver != null) {
            eventReceiver.dispose();
        }
        inputDetectorState.receiver = null;
        try {
            inputDetectorState.windowSession.remove(inputDetectorState.inputToken);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer().getClass();
        }
    }
}
