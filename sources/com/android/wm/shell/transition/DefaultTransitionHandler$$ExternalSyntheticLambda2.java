package com.android.wm.shell.transition;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultTransitionHandler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DefaultTransitionHandler defaultTransitionHandler = (DefaultTransitionHandler) this.f$0;
                ArrayList arrayList = this.f$1;
                IBinder iBinder = (IBinder) this.f$3;
                TransitionInfo transitionInfo = (TransitionInfo) this.f$4;
                Transitions.TransitionFinishCallback transitionFinishCallback = (Transitions.TransitionFinishCallback) this.f$5;
                if (arrayList.isEmpty()) {
                    defaultTransitionHandler.mAnimations.remove(iBinder);
                    transitionInfo.releaseAllSurfaces();
                    transitionFinishCallback.onTransitionFinished(null);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = this.f$1;
                ScreenRotationAnimation screenRotationAnimation = (ScreenRotationAnimation) this.f$0;
                ArrayList arrayList3 = (ArrayList) this.f$3;
                ArrayList arrayList4 = (ArrayList) this.f$4;
                DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda2 = (DefaultTransitionHandler$$ExternalSyntheticLambda2) this.f$5;
                if (arrayList2.isEmpty()) {
                    TransactionPool transactionPool = screenRotationAnimation.mTransactionPool;
                    SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
                    if (screenRotationAnimation.mAnimLeash.isValid()) {
                        transactionAcquire.remove(screenRotationAnimation.mAnimLeash);
                    }
                    SurfaceControl surfaceControl = screenRotationAnimation.mScreenshotLayer;
                    if (surfaceControl != null && surfaceControl.isValid()) {
                        transactionAcquire.remove(screenRotationAnimation.mScreenshotLayer);
                    }
                    SurfaceControl surfaceControl2 = screenRotationAnimation.mBackColorSurface;
                    if (surfaceControl2 != null && surfaceControl2.isValid()) {
                        transactionAcquire.remove(screenRotationAnimation.mBackColorSurface);
                    }
                    SurfaceControl surfaceControl3 = screenRotationAnimation.mBackEffectSurface;
                    if (surfaceControl3 != null && surfaceControl3.isValid()) {
                        if (screenRotationAnimation.mSurfaceControl.isValid() && screenRotationAnimation.mRootLeash.isValid()) {
                            transactionAcquire.reparent(screenRotationAnimation.mSurfaceControl, screenRotationAnimation.mRootLeash);
                        }
                        transactionAcquire.remove(screenRotationAnimation.mBackEffectSurface);
                    }
                    transactionAcquire.apply();
                    transactionPool.release(transactionAcquire);
                    arrayList3.removeAll(arrayList4);
                    defaultTransitionHandler$$ExternalSyntheticLambda2.run();
                    break;
                }
                break;
        }
    }
}
