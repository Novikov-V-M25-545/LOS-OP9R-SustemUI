package com.android.systemui.screenshot.scroll;

import android.graphics.Rect;
import android.media.ImageReader;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.view.IScrollCaptureConnection;
import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrollCaptureClient$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ScrollCaptureClient f$0;
    public /* synthetic */ IScrollCaptureConnection f$1;
    public /* synthetic */ ScrollCaptureResponse f$2;
    public /* synthetic */ float f$3;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) throws RemoteException {
        ScrollCaptureClient scrollCaptureClient = this.f$0;
        IScrollCaptureConnection iScrollCaptureConnection = this.f$1;
        ScrollCaptureResponse scrollCaptureResponse = this.f$2;
        float f = this.f$3;
        if (iScrollCaptureConnection == null || !iScrollCaptureConnection.asBinder().isBinderAlive()) {
            completer.setException(new DeadObjectException("No active connection!"));
            return "";
        }
        Rect windowBounds = scrollCaptureResponse.getWindowBounds();
        Rect boundsInWindow = scrollCaptureResponse.getBoundsInWindow();
        Executor executor = scrollCaptureClient.mBgExecutor;
        ScrollCaptureClient.SessionWrapper sessionWrapper = new ScrollCaptureClient.SessionWrapper();
        sessionWrapper.mLock = new Object();
        sessionWrapper.mConnection = iScrollCaptureConnection;
        iScrollCaptureConnection.asBinder().linkToDeath(sessionWrapper, 0);
        Objects.requireNonNull(windowBounds);
        Objects.requireNonNull(boundsInWindow);
        sessionWrapper.mBoundsInWindow = boundsInWindow;
        int iMin = Math.min(4194304, (boundsInWindow.height() * boundsInWindow.width()) / 2);
        int iWidth = boundsInWindow.width();
        sessionWrapper.mTileWidth = iWidth;
        int iWidth2 = iMin / boundsInWindow.width();
        sessionWrapper.mTileHeight = iWidth2;
        sessionWrapper.mTargetHeight = (int) (boundsInWindow.height() * f);
        VarHandle.storeStoreFence();
        ImageReader imageReaderNewInstance = ImageReader.newInstance(iWidth, iWidth2, 1, 30, 256L);
        sessionWrapper.mReader = imageReaderNewInstance;
        sessionWrapper.mStartCompleter = completer;
        imageReaderNewInstance.setOnImageAvailableListenerWithExecutor(sessionWrapper, executor);
        try {
            sessionWrapper.mCancellationSignal = sessionWrapper.mConnection.startCapture(sessionWrapper.mReader.getSurface(), sessionWrapper);
            ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 = new ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0(0);
            scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0.f$0 = sessionWrapper;
            VarHandle.storeStoreFence();
            ProfileInstallReceiver$$ExternalSyntheticLambda0 profileInstallReceiver$$ExternalSyntheticLambda0 = new ProfileInstallReceiver$$ExternalSyntheticLambda0();
            ResolvableFuture resolvableFuture = completer.cancellationFuture;
            if (resolvableFuture != null) {
                resolvableFuture.addListener(scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0, profileInstallReceiver$$ExternalSyntheticLambda0);
            }
            sessionWrapper.mStarted = true;
            return "IScrollCaptureCallbacks#onCaptureStarted";
        } catch (RemoteException e) {
            sessionWrapper.mReader.close();
            completer.setException(e);
            return "IScrollCaptureCallbacks#onCaptureStarted";
        }
    }
}
