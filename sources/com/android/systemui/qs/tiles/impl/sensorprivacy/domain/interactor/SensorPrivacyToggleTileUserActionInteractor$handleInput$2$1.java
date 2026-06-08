package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorPrivacyToggleTileUserActionInteractor$handleInput$2$1 implements Runnable {
    public /* synthetic */ boolean $blocked;
    public /* synthetic */ SensorPrivacyToggleTileUserActionInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SensorPrivacyToggleTileUserActionInteractor sensorPrivacyToggleTileUserActionInteractor = this.this$0;
        ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTileUserActionInteractor.sensorPrivacyController).setSensorBlocked(1, sensorPrivacyToggleTileUserActionInteractor.sensorId, !this.$blocked);
    }
}
