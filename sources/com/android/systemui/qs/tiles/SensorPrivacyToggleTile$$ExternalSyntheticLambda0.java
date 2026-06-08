package com.android.systemui.qs.tiles;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SensorPrivacyToggleTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SensorPrivacyToggleTile f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SensorPrivacyToggleTile sensorPrivacyToggleTile = this.f$0;
        ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTile.mSensorPrivacyController).setSensorBlocked(1, sensorPrivacyToggleTile.getSensorId(), !this.f$1);
    }
}
