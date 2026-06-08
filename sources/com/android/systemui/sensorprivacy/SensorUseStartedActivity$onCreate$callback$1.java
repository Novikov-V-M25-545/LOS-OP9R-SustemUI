package com.android.systemui.sensorprivacy;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorUseStartedActivity$onCreate$callback$1 implements IndividualSensorPrivacyController.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SensorUseStartedActivity this$0;

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                SensorUseStartedActivity sensorUseStartedActivity = this.this$0;
                if (!((IndividualSensorPrivacyControllerImpl) sensorUseStartedActivity.sensorPrivacyController).isSensorBlocked(1)) {
                    String str = sensorUseStartedActivity.sensorUsePackageName;
                    if (str == null) {
                        str = null;
                    }
                    if (!sensorUseStartedActivity.isCameraBlocked(str)) {
                        sensorUseStartedActivity.finish();
                    }
                }
                break;
            default:
                SensorUseStartedActivity sensorUseStartedActivity2 = this.this$0;
                if (i == sensorUseStartedActivity2.sensor) {
                    if (i == 2) {
                        String str2 = sensorUseStartedActivity2.sensorUsePackageName;
                        if (str2 == null) {
                            str2 = null;
                        }
                        if (!sensorUseStartedActivity2.isCameraBlocked(str2)) {
                            sensorUseStartedActivity2.finish();
                        }
                    }
                    if (i == 1 && !z) {
                        sensorUseStartedActivity2.finish();
                        break;
                    }
                }
                break;
        }
    }
}
