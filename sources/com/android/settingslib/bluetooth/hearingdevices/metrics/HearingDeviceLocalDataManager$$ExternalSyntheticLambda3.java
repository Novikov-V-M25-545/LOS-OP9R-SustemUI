package com.android.settingslib.bluetooth.hearingdevices.metrics;

import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDeviceLocalDataManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDeviceLocalDataManager f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ HearingDeviceLocalDataManager.Data f$2;

    public /* synthetic */ HearingDeviceLocalDataManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager = this.f$0;
                hearingDeviceLocalDataManager.mListener.onDeviceLocalDataChange(this.f$1, this.f$2);
                break;
            default:
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager2 = this.f$0;
                hearingDeviceLocalDataManager2.mListener.onDeviceLocalDataChange(this.f$1, this.f$2);
                break;
        }
    }
}
