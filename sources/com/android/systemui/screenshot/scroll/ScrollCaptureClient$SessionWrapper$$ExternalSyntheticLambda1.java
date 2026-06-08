package com.android.systemui.screenshot.scroll;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.view.IScrollCaptureConnection;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollCaptureClient.SessionWrapper f$0;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        int i = this.$r8$classId;
        ScrollCaptureClient.SessionWrapper sessionWrapper = this.f$0;
        switch (i) {
            case 0:
                IScrollCaptureConnection iScrollCaptureConnection = sessionWrapper.mConnection;
                if (iScrollCaptureConnection != null && iScrollCaptureConnection.asBinder().isBinderAlive()) {
                    try {
                        sessionWrapper.mTileRequestCompleter = completer;
                        sessionWrapper.mCancellationSignal = sessionWrapper.mConnection.requestImage(sessionWrapper.mRequestRect);
                        ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 = new ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0(1);
                        scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0.f$0 = sessionWrapper;
                        VarHandle.storeStoreFence();
                        ProfileInstallReceiver$$ExternalSyntheticLambda0 profileInstallReceiver$$ExternalSyntheticLambda0 = new ProfileInstallReceiver$$ExternalSyntheticLambda0();
                        ResolvableFuture resolvableFuture = completer.cancellationFuture;
                        if (resolvableFuture != null) {
                            resolvableFuture.addListener(scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0, profileInstallReceiver$$ExternalSyntheticLambda0);
                        }
                    } catch (RemoteException e) {
                        completer.setException(e);
                    }
                } else {
                    completer.setException(new DeadObjectException("Connection is closed!"));
                }
                break;
            default:
                if (!sessionWrapper.mStarted) {
                    try {
                        sessionWrapper.mConnection.asBinder().unlinkToDeath(sessionWrapper, 0);
                        sessionWrapper.mConnection.close();
                        break;
                    } catch (RemoteException unused) {
                    }
                    sessionWrapper.mConnection = null;
                    completer.set(null);
                } else {
                    sessionWrapper.mEndCompleter = completer;
                    try {
                        sessionWrapper.mConnection.endCapture();
                    } catch (RemoteException e2) {
                        completer.setException(e2);
                    }
                }
                break;
        }
        return "";
        return "IScrollCaptureCallbacks#onImageRequestCompleted";
        return "IScrollCaptureCallbacks#onCaptureEnded";
    }
}
