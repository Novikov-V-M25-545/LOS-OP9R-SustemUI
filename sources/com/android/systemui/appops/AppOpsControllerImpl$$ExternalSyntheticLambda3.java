package com.android.systemui.appops;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AppOpsControllerImpl appOpsControllerImpl = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        if (i == 2) {
            appOpsControllerImpl.mCameraDisabled = z;
        } else {
            boolean z2 = true;
            if (i == 1) {
                if (!appOpsControllerImpl.mAudioManager.isMicrophoneMute() && !z) {
                    z2 = false;
                }
                appOpsControllerImpl.mMicMuted = z2;
            }
        }
        appOpsControllerImpl.updateSensorDisabledStatus();
    }
}
