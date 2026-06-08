package com.android.systemui.screenshot.scroll;

import android.os.RemoteException;
import android.view.IScrollCaptureResponseListener;
import android.view.ScrollCaptureResponse;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrollCaptureClient$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ScrollCaptureClient f$0;
    public /* synthetic */ int f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        ScrollCaptureClient scrollCaptureClient = this.f$0;
        int i = this.f$1;
        try {
            scrollCaptureClient.mWindowManagerService.requestScrollCapture(i, scrollCaptureClient.mHostWindowToken, -1, new IScrollCaptureResponseListener.Stub() { // from class: com.android.systemui.screenshot.scroll.ScrollCaptureClient.1
                public AnonymousClass1() {
                }

                public final void onScrollCaptureResponse(ScrollCaptureResponse scrollCaptureResponse) {
                    completer.set(scrollCaptureResponse);
                }
            });
        } catch (RemoteException e) {
            completer.setException(e);
        }
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "ScrollCaptureClient#request(displayId=", ", taskId=-1)");
    }
}
