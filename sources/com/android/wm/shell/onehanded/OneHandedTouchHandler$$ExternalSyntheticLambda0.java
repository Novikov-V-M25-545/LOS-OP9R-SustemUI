package com.android.wm.shell.onehanded;

import android.os.Looper;
import com.android.wm.shell.onehanded.OneHandedTouchHandler.EventReceiver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedTouchHandler$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OneHandedTouchHandler f$0;

    @Override // java.lang.Runnable
    public final void run() {
        OneHandedTouchHandler oneHandedTouchHandler = this.f$0;
        oneHandedTouchHandler.getClass();
        oneHandedTouchHandler.mInputEventReceiver = oneHandedTouchHandler.new EventReceiver(oneHandedTouchHandler.mInputMonitor.getInputChannel(), Looper.myLooper());
    }
}
