package com.android.systemui.biometrics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UdfpsController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ UdfpsController f$0;
    public /* synthetic */ long f$1;

    @Override // java.lang.Runnable
    public final void run() {
        UdfpsController udfpsController = this.f$0;
        udfpsController.mFingerprintManager.onUdfpsUiEvent(2, this.f$1, udfpsController.mSensorProps.sensorId);
        udfpsController.mLatencyTracker.onActionEnd(14);
    }
}
