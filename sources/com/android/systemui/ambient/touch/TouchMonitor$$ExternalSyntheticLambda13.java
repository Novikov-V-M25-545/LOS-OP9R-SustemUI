package com.android.systemui.ambient.touch;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ TouchMonitor f$0;
    public /* synthetic */ TouchMonitor.TouchSessionImpl f$1;
    public /* synthetic */ CallbackToFutureAdapter.Completer f$2;

    @Override // java.lang.Runnable
    public final void run() {
        TouchMonitor touchMonitor = this.f$0;
        TouchMonitor.TouchSessionImpl touchSessionImpl = this.f$1;
        CallbackToFutureAdapter.Completer completer = this.f$2;
        Logger logger = touchMonitor.mLogger;
        TouchMonitor$$ExternalSyntheticLambda2 touchMonitor$$ExternalSyntheticLambda2 = new TouchMonitor$$ExternalSyntheticLambda2(1);
        TouchMonitor$$ExternalSyntheticLambda3 touchMonitor$$ExternalSyntheticLambda3 = new TouchMonitor$$ExternalSyntheticLambda3(1);
        touchMonitor$$ExternalSyntheticLambda3.f$0 = touchSessionImpl;
        VarHandle.storeStoreFence();
        logger.i(touchMonitor$$ExternalSyntheticLambda2, touchMonitor$$ExternalSyntheticLambda3);
        if (touchMonitor.mActiveTouchSessions.remove(touchSessionImpl)) {
            TouchMonitor.TouchSessionImpl.m933$$Nest$monRemoved(touchSessionImpl);
            completer.set(null);
        }
        if (touchMonitor.mActiveTouchSessions.isEmpty() && touchMonitor.mInitialized) {
            if (touchMonitor.mStopMonitoringPending) {
                touchMonitor.stopMonitoring(false);
            } else {
                touchMonitor.startMonitoring();
            }
        }
    }
}
