package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.widget.Toast;
import com.android.settingslib.utils.ThreadUtils;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        switch (i) {
            case 0:
                ambientVolumeUiController.loadDevice(ambientVolumeUiController.mCachedDevice);
                AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(2);
                ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = ambientVolumeUiController;
                VarHandle.storeStoreFence();
                ThreadUtils.postOnBackgroundThread(ambientVolumeUiController$$ExternalSyntheticLambda1);
                break;
            case 1:
                Toast.makeText(ambientVolumeUiController.mContext, R.string.bluetooth_hearing_device_ambient_error, 0).show();
                ambientVolumeUiController.refresh();
                break;
            case 2:
                Set set = ambientVolumeUiController.mCachedDevices;
                AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(3);
                ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = ambientVolumeUiController;
                VarHandle.storeStoreFence();
                set.forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
                break;
            default:
                ambientVolumeUiController.refresh();
                break;
        }
    }
}
