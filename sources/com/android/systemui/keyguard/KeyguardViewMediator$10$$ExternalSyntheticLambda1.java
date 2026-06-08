package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.app.animation.Interpolators;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.keyguard.KeyguardViewMediator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$10$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ KeyguardViewMediator.AnonymousClass10 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ RemoteAnimationTarget[] f$2;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$3;
    public /* synthetic */ SyncRtSurfaceTransactionApplier f$4;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator.AnonymousClass10 anonymousClass10 = this.f$0;
        boolean z = this.f$1;
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.f$2;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.f$3;
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = this.f$4;
        ValueAnimator valueAnimator = anonymousClass10.mUnoccludeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z && !KeyguardViewMediator.this.mShowCommunalWhenUnoccluding) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            anonymousClass10.mUnoccludeAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(250L);
            anonymousClass10.mUnoccludeAnimator.setInterpolator(Interpolators.TOUCH_RESPONSE);
            ValueAnimator valueAnimator2 = anonymousClass10.mUnoccludeAnimator;
            KeyguardViewMediator$$ExternalSyntheticLambda28 keyguardViewMediator$$ExternalSyntheticLambda28 = new KeyguardViewMediator$$ExternalSyntheticLambda28(2);
            keyguardViewMediator$$ExternalSyntheticLambda28.f$0 = anonymousClass10;
            keyguardViewMediator$$ExternalSyntheticLambda28.f$1 = syncRtSurfaceTransactionApplier;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(keyguardViewMediator$$ExternalSyntheticLambda28);
            anonymousClass10.mUnoccludeAnimator.addListener(new KeyguardViewMediator.AnonymousClass17(anonymousClass10, iRemoteAnimationFinishedCallback, 1));
            anonymousClass10.mUnoccludeAnimator.start();
            return;
        }
        Log.d("KeyguardViewMediator", "Start unocclude animation for dream.");
        for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
            if (remoteAnimationTarget.mode == 0) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                try {
                    transaction.setAlpha(remoteAnimationTarget.leash, 1.0f);
                    transaction.apply();
                    transaction.close();
                } catch (Throwable th) {
                    try {
                        transaction.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        if (!z) {
            CommunalSceneInteractor.snapToScene$default(((CommunalTransitionViewModel) KeyguardViewMediator.this.mCommunalTransitionViewModel.get()).communalSceneInteractor, CommunalScenes.Communal, "transition view model", null, 12);
        }
        KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
        keyguardViewMediator.mUnoccludeFinishedCallback = iRemoteAnimationFinishedCallback;
        if (keyguardViewMediator.mIsKeyguardStateRelevantToDream) {
            return;
        }
        keyguardViewMediator.finishUnoccludeAnimation();
    }
}
