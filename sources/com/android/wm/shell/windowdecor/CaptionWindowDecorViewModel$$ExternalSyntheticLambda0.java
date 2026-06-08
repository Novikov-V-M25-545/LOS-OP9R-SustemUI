package com.android.wm.shell.windowdecor;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptionWindowDecorViewModel$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CaptionWindowDecorViewModel f$0;

    @Override // java.lang.Runnable
    public final void run() {
        CaptionWindowDecorViewModel captionWindowDecorViewModel = this.f$0;
        try {
            captionWindowDecorViewModel.mWindowManager.registerSystemGestureExclusionListener(captionWindowDecorViewModel.mGestureExclusionListener, captionWindowDecorViewModel.mContext.getDisplayId());
        } catch (RemoteException e) {
            Log.e("CaptionWindowDecorViewModel", "Failed to register window manager callbacks", e);
        }
        captionWindowDecorViewModel.mFocusTransitionObserver.setLocalFocusTransitionListener(captionWindowDecorViewModel, captionWindowDecorViewModel.mMainExecutor);
    }
}
