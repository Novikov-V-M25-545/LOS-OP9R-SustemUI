package com.android.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.systemui.keyguard.KeyguardViewMediator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$9$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ KeyguardViewMediator.AnonymousClass9 f$0;
    public /* synthetic */ RemoteAnimationTarget f$1;
    public /* synthetic */ SyncRtSurfaceTransactionApplier f$2;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$3;

    @Override // java.lang.Runnable
    public final void run() {
        final KeyguardViewMediator.AnonymousClass9 anonymousClass9 = this.f$0;
        RemoteAnimationTarget remoteAnimationTarget = this.f$1;
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = this.f$2;
        final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.f$3;
        ValueAnimator valueAnimator = (ValueAnimator) anonymousClass9.mOccludeByDreamAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        anonymousClass9.mOccludeByDreamAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(KeyguardViewMediator.this.mDreamOpenAnimationDuration);
        ValueAnimator valueAnimator2 = (ValueAnimator) anonymousClass9.mOccludeByDreamAnimator;
        KeyguardViewMediator$$ExternalSyntheticLambda28 keyguardViewMediator$$ExternalSyntheticLambda28 = new KeyguardViewMediator$$ExternalSyntheticLambda28(1);
        keyguardViewMediator$$ExternalSyntheticLambda28.f$0 = remoteAnimationTarget;
        keyguardViewMediator$$ExternalSyntheticLambda28.f$1 = syncRtSurfaceTransactionApplier;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(keyguardViewMediator$$ExternalSyntheticLambda28);
        ((ValueAnimator) anonymousClass9.mOccludeByDreamAnimator).addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.KeyguardViewMediator.9.1
            public boolean mIsCancelled = false;
            public final /* synthetic */ IRemoteAnimationFinishedCallback val$finishedCallback;

            public AnonymousClass1(final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2) {
                iRemoteAnimationFinishedCallback = iRemoteAnimationFinishedCallback2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mIsCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                try {
                    if (!this.mIsCancelled) {
                        KeyguardViewMediator.m2316$$Nest$mhandleSetOccluded(KeyguardViewMediator.this, true, false);
                    }
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                    AnonymousClass9.this.mOccludeByDreamAnimator = null;
                } catch (RemoteException e) {
                    Log.e("KeyguardViewMediator", "Failed to finish transition", e);
                }
            }
        });
        ((ValueAnimator) anonymousClass9.mOccludeByDreamAnimator).start();
    }
}
