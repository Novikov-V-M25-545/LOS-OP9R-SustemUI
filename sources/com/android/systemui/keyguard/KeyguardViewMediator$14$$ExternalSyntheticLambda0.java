package com.android.systemui.keyguard;

import android.os.Trace;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import com.android.systemui.keyguard.KeyguardViewMediator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$14$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardViewMediator.AnonymousClass14 f$0;
    public /* synthetic */ KeyguardViewMediator.StartKeyguardExitAnimParams f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator.AnonymousClass14 anonymousClass14 = this.f$0;
        KeyguardViewMediator.StartKeyguardExitAnimParams startKeyguardExitAnimParams = this.f$1;
        KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
        long j = startKeyguardExitAnimParams.startTime;
        long j2 = startKeyguardExitAnimParams.fadeoutDuration;
        RemoteAnimationTarget[] remoteAnimationTargetArr = startKeyguardExitAnimParams.mApps;
        RemoteAnimationTarget[] remoteAnimationTargetArr2 = startKeyguardExitAnimParams.mWallpapers;
        RemoteAnimationTarget[] remoteAnimationTargetArr3 = startKeyguardExitAnimParams.mNonApps;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = startKeyguardExitAnimParams.mFinishedCallback;
        Trace.beginSection("KeyguardViewMediator#handleStartKeyguardExitAnimation");
        try {
            keyguardViewMediator.handleStartKeyguardExitAnimationInner(j, j2, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            Trace.endSection();
            keyguardViewMediator.mFalsingCollector.onSuccessfulUnlock();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
