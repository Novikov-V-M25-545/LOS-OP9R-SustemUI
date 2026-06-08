package com.android.systemui.ambient.touch;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.ambient.touch.TouchMonitor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda12 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ TouchMonitor f$0;
    public /* synthetic */ TouchMonitor.TouchSessionImpl f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        TouchMonitor touchMonitor = this.f$0;
        TouchMonitor.TouchSessionImpl touchSessionImpl = this.f$1;
        Executor executor = touchMonitor.mMainExecutor;
        TouchMonitor$$ExternalSyntheticLambda13 touchMonitor$$ExternalSyntheticLambda13 = new TouchMonitor$$ExternalSyntheticLambda13();
        touchMonitor$$ExternalSyntheticLambda13.f$0 = touchMonitor;
        touchMonitor$$ExternalSyntheticLambda13.f$1 = touchSessionImpl;
        touchMonitor$$ExternalSyntheticLambda13.f$2 = completer;
        VarHandle.storeStoreFence();
        executor.execute(touchMonitor$$ExternalSyntheticLambda13);
        return "DreamOverlayTouchMonitor::pop";
    }
}
