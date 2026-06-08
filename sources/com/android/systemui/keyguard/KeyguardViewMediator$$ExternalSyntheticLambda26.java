package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.util.Slog;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda26 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$1;
    public /* synthetic */ RemoteAnimationTarget[] f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.f$1;
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.f$2;
        if (iRemoteAnimationFinishedCallback == null) {
            ((KeyguardUnlockAnimationController) keyguardViewMediator.mKeyguardUnlockAnimationControllerLazy.get()).notifyFinishedKeyguardExitAnimation(false);
            return;
        }
        keyguardViewMediator.getClass();
        if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0) {
            Slog.e("KeyguardViewMediator", "Keyguard exit without a corresponding app to show.");
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
                return;
            } catch (RemoteException unused) {
                Slog.e("KeyguardViewMediator", "RemoteException");
                return;
            } finally {
                keyguardViewMediator.mInteractionJankMonitor.end(29);
            }
        }
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((StatusBarKeyguardViewManager) keyguardViewMediator.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArr[0];
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        KeyguardViewMediator$$ExternalSyntheticLambda28 keyguardViewMediator$$ExternalSyntheticLambda28 = new KeyguardViewMediator$$ExternalSyntheticLambda28(0);
        keyguardViewMediator$$ExternalSyntheticLambda28.f$0 = remoteAnimationTarget;
        keyguardViewMediator$$ExternalSyntheticLambda28.f$1 = syncRtSurfaceTransactionApplier;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(keyguardViewMediator$$ExternalSyntheticLambda28);
        valueAnimatorOfFloat.addListener(new KeyguardViewMediator.AnonymousClass17(keyguardViewMediator, iRemoteAnimationFinishedCallback, 0));
        valueAnimatorOfFloat.start();
    }
}
