package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$9$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl.AnonymousClass9 f$0;

    public /* synthetic */ CentralSurfacesImpl$9$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CentralSurfacesImpl.AnonymousClass9 anonymousClass9 = this.f$0;
        switch (i) {
            case 0:
                CentralSurfacesImpl centralSurfacesImpl = anonymousClass9.this$0;
                centralSurfacesImpl.mCommandQueueCallbacks.onCameraLaunchGestureDetected(centralSurfacesImpl.mLastCameraLaunchSource);
                break;
            case 1:
                anonymousClass9.this$0.mCommandQueueCallbacks.onWalletLaunchGestureDetected();
                break;
            case 2:
                anonymousClass9.this$0.mCommandQueueCallbacks.onEmergencyActionLaunchGestureDetected();
                break;
            case 3:
                CentralSurfacesImpl centralSurfacesImpl2 = anonymousClass9.this$0;
                centralSurfacesImpl2.mDeviceInteractive = true;
                centralSurfacesImpl2.mWakeUpCoordinator.setWakingUp(true);
                centralSurfacesImpl2.updateIsKeyguard(false);
                DozeParameters dozeParameters = centralSurfacesImpl2.mDozeParameters;
                boolean z = dozeParameters.getAlwaysOn() && !dozeParameters.getDisplayNeedsBlanking();
                centralSurfacesImpl2.mShouldDelayLockscreenTransitionFromAod = z;
                if (!z) {
                    anonymousClass9.startLockscreenTransitionFromAod();
                }
                break;
            default:
                anonymousClass9.startLockscreenTransitionFromAod();
                break;
        }
    }
}
