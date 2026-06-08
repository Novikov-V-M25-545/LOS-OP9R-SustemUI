package com.android.systemui.volume;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogControllerImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ VolumeDialogControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                VolumeDialogControllerImpl volumeDialogControllerImpl = this.f$0;
                int i = this.f$1;
                volumeDialogControllerImpl.mVolumeLogger.onAudioSharingAvailabilityRequestedError("updateActiveStreamW", ((Throwable) obj).getMessage());
                volumeDialogControllerImpl.forceVolumeControlStreamW(i, false);
                break;
            case 1:
                VolumeDialogControllerImpl volumeDialogControllerImpl2 = this.f$0;
                int i2 = this.f$1;
                volumeDialogControllerImpl2.getClass();
                volumeDialogControllerImpl2.forceVolumeControlStreamW(i2, ((Boolean) obj).booleanValue());
                break;
            default:
                VolumeDialogControllerImpl volumeDialogControllerImpl3 = this.f$0;
                int i3 = this.f$1;
                volumeDialogControllerImpl3.getClass();
                if (((Boolean) obj).booleanValue()) {
                    volumeDialogControllerImpl3.mAudioSharingInteractor.setStreamVolume(i3);
                }
                break;
        }
        return null;
    }
}
