package com.android.systemui.keyguard;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Slog;
import com.android.internal.policy.IKeyguardStateCallback;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardViewMediator keyguardViewMediator = this.f$0;
                boolean z = this.f$1;
                KeyguardStateController keyguardStateController = keyguardViewMediator.mKeyguardStateController;
                if (!keyguardViewMediator.mPM.isInteractive() && !keyguardViewMediator.mPendingLock) {
                    Log.e("KeyguardViewMediator", "exitKeyguardAndFinishSurfaceBehindRemoteAnimation#postAfterTraversal: mPM.isInteractive()=" + keyguardViewMediator.mPM.isInteractive() + " mPendingLock=" + keyguardViewMediator.mPendingLock + ". One of these being false means we re-locked the device during unlock. Do not proceed to finish keyguard exit and unlock.");
                    keyguardViewMediator.doKeyguardLocked(null, true);
                    keyguardViewMediator.finishSurfaceBehindRemoteAnimation(true);
                    keyguardViewMediator.setShowingLocked(true, "exitKeyguardAndFinishSurfaceBehindRemoteAnimation - relocked", true);
                } else if (keyguardViewMediator.mIsKeyguardExitAnimationCanceled) {
                    Log.d("KeyguardViewMediator", "Ignoring exitKeyguardAndFinishSurfaceBehindRemoteAnimation. mIsKeyguardExitAnimationCanceled==true");
                    keyguardViewMediator.finishSurfaceBehindRemoteAnimation(true);
                    keyguardViewMediator.setShowingLocked(true, "exitKeyguardAndFinishSurfaceBehindRemoteAnimation - canceled", true);
                } else {
                    keyguardViewMediator.onKeyguardExitFinished("exitKeyguardAndFinishSurfaceBehindRemoteAnimation");
                    KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
                    if (keyguardStateControllerImpl.mDismissingFromTouch || z) {
                        Log.d("KeyguardViewMediator", "onKeyguardExitRemoteAnimationFinished#hideKeyguardViewAfterRemoteAnimation");
                        KeyguardUnlockAnimationController keyguardUnlockAnimationController = (KeyguardUnlockAnimationController) keyguardViewMediator.mKeyguardUnlockAnimationControllerLazy.get();
                        if (((KeyguardStateControllerImpl) keyguardUnlockAnimationController.keyguardStateController).mShowing) {
                            keyguardUnlockAnimationController.keyguardViewController.hide(keyguardUnlockAnimationController.surfaceBehindRemoteAnimationStartTime, 0L);
                        } else {
                            Log.i("KeyguardUnlock", "#hideKeyguardViewAfterRemoteAnimation called when keyguard view is not showing. Ignoring...");
                        }
                    } else {
                        Log.d("KeyguardViewMediator", "skip hideKeyguardViewAfterRemoteAnimation dismissFromSwipe=" + keyguardStateControllerImpl.mDismissingFromTouch + " wasShowing=" + z);
                    }
                    keyguardViewMediator.finishSurfaceBehindRemoteAnimation(false);
                    keyguardViewMediator.mUpdateMonitor.mHandler.sendEmptyMessage(346);
                }
                break;
            default:
                KeyguardViewMediator keyguardViewMediator2 = this.f$0;
                boolean z2 = this.f$1;
                for (int size = keyguardViewMediator2.mKeyguardStateCallbacks.size() - 1; size >= 0; size--) {
                    IKeyguardStateCallback iKeyguardStateCallback = (IKeyguardStateCallback) keyguardViewMediator2.mKeyguardStateCallbacks.get(size);
                    try {
                        iKeyguardStateCallback.onShowingStateChanged(z2, keyguardViewMediator2.mSelectedUserInteractor.getSelectedUserId());
                    } catch (RemoteException e) {
                        Slog.w("KeyguardViewMediator", "Failed to call onShowingStateChanged", e);
                        if (e instanceof DeadObjectException) {
                            keyguardViewMediator2.mKeyguardStateCallbacks.remove(iKeyguardStateCallback);
                        }
                    }
                }
                break;
        }
    }
}
