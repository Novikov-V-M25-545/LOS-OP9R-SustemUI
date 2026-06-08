package com.android.systemui.volume;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeUI$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeUI f$0;

    public /* synthetic */ VolumeUI$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VolumeUI volumeUI = this.f$0;
        switch (i) {
            case 0:
                volumeUI.mVolumeLogger.onAudioSharingAvailabilityRequestedError("start()", ((Throwable) obj).getMessage());
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    volumeUI.mAudioSharingInteractor.handlePrimaryGroupChange();
                }
                break;
        }
        return null;
    }
}
