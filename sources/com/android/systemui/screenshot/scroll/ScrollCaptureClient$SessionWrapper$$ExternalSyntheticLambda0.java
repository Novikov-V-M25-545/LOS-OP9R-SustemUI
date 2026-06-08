package com.android.systemui.screenshot.scroll;

import android.os.RemoteException;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollCaptureClient.SessionWrapper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScrollCaptureClient.SessionWrapper sessionWrapper = this.f$0;
        sessionWrapper.getClass();
        switch (i) {
            case 0:
                try {
                    sessionWrapper.mCancellationSignal.cancel();
                } catch (RemoteException unused) {
                    return;
                }
                break;
            default:
                try {
                    sessionWrapper.mCancellationSignal.cancel();
                } catch (RemoteException unused2) {
                    return;
                }
                break;
        }
    }
}
