package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DismissCallbackRegistry$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DismissCallbackWrapper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        DismissCallbackWrapper dismissCallbackWrapper = this.f$0;
        dismissCallbackWrapper.getClass();
        switch (i) {
            case 0:
                try {
                    dismissCallbackWrapper.mCallback.onDismissCancelled();
                } catch (RemoteException e) {
                    Log.i("DismissCallbackWrapper", "Failed to call callback", e);
                    return;
                }
                break;
            default:
                try {
                    dismissCallbackWrapper.mCallback.onDismissSucceeded();
                } catch (RemoteException e2) {
                    Log.i("DismissCallbackWrapper", "Failed to call callback", e2);
                }
                break;
        }
    }
}
