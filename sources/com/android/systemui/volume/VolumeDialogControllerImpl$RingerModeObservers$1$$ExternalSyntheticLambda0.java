package com.android.systemui.volume;

import android.util.Log;
import androidx.lifecycle.Observer;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.util.RingerModeLiveData;
import com.android.systemui.volume.VolumeDialogControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Observer f$0;
    public /* synthetic */ Integer f$1;

    public /* synthetic */ VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1 anonymousClass1 = (VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1) this.f$0;
                Integer num = this.f$1;
                int iIntValue = num.intValue();
                VolumeDialogControllerImpl.RingerModeObservers ringerModeObservers = anonymousClass1.this$1;
                RingerModeLiveData ringerModeLiveData = ringerModeObservers.mRingerMode;
                VolumeDialogControllerImpl volumeDialogControllerImpl = ringerModeObservers.this$0;
                VolumeDialogController.State state = volumeDialogControllerImpl.mState;
                if (ringerModeLiveData.initialSticky) {
                    state.ringerModeExternal = iIntValue;
                }
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onChange ringer_mode rm=".concat(Util.ringerModeToString(iIntValue)));
                }
                String str = VolumeDialogControllerImpl.TAG;
                if (iIntValue != state.ringerModeExternal) {
                    state.ringerModeExternal = iIntValue;
                    Events.writeEvent(12, num);
                    volumeDialogControllerImpl.mCallbacks.onStateChanged(state);
                    break;
                }
                break;
            default:
                VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1 anonymousClass12 = (VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1) this.f$0;
                Integer num2 = this.f$1;
                anonymousClass12.getClass();
                int iIntValue2 = num2.intValue();
                VolumeDialogControllerImpl.RingerModeObservers ringerModeObservers2 = anonymousClass12.this$1;
                RingerModeLiveData ringerModeLiveData2 = ringerModeObservers2.mRingerModeInternal;
                VolumeDialogControllerImpl volumeDialogControllerImpl2 = ringerModeObservers2.this$0;
                if (ringerModeLiveData2.initialSticky) {
                    volumeDialogControllerImpl2.mState.ringerModeInternal = iIntValue2;
                }
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onChange internal_ringer_mode rm=".concat(Util.ringerModeToString(iIntValue2)));
                }
                String str2 = VolumeDialogControllerImpl.TAG;
                if (volumeDialogControllerImpl2.updateRingerModeInternalW(iIntValue2)) {
                    volumeDialogControllerImpl2.mCallbacks.onStateChanged(volumeDialogControllerImpl2.mState);
                }
                break;
        }
    }
}
