package com.android.systemui.accessibility;

import android.graphics.Rect;
import android.os.RemoteException;
import android.util.Log;
import android.view.accessibility.IMagnificationConnectionCallback;
import com.android.systemui.accessibility.MagnificationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowMagnificationController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowMagnificationController f$0;

    public /* synthetic */ WindowMagnificationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IMagnificationConnectionCallback iMagnificationConnectionCallback;
        int i = this.$r8$classId;
        WindowMagnificationController windowMagnificationController = this.f$0;
        switch (i) {
            case 0:
                MagnificationImpl.AnonymousClass3 anonymousClass3 = windowMagnificationController.mWindowMagnifierCallback;
                int i2 = windowMagnificationController.mDisplayId;
                Rect rect = windowMagnificationController.mSourceBounds;
                MagnificationConnectionImpl magnificationConnectionImpl = anonymousClass3.this$0.mMagnificationConnectionImpl;
                if (magnificationConnectionImpl != null && (iMagnificationConnectionCallback = magnificationConnectionImpl.mConnectionCallback) != null) {
                    try {
                        iMagnificationConnectionCallback.onSourceBoundsChanged(i2, rect);
                    } catch (RemoteException e) {
                        Log.e("WindowMagnificationConnectionImpl", "Failed to inform source bounds changed", e);
                        return;
                    }
                    break;
                }
                break;
            case 1:
                if (windowMagnificationController.updateSystemGestureInsetsTop()) {
                    windowMagnificationController.updateSysUIState(false);
                }
                break;
            case 2:
                if (windowMagnificationController.isActivated()) {
                    windowMagnificationController.mMirrorView.setStateDescription(windowMagnificationController.formatStateDescription(windowMagnificationController.mScale));
                }
                break;
            case 3:
                windowMagnificationController.applyTouchableRegion();
                break;
            default:
                windowMagnificationController.maybeRepositionButton();
                break;
        }
    }
}
