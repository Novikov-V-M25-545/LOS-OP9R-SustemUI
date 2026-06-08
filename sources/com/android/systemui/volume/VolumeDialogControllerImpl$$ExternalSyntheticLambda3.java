package com.android.systemui.volume;

import android.util.Slog;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogControllerImpl f$0;

    public /* synthetic */ VolumeDialogControllerImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VolumeDialogControllerImpl volumeDialogControllerImpl = this.f$0;
        switch (i) {
            case 0:
                volumeDialogControllerImpl.mVolumeLogger.onAudioSharingAvailabilityRequestedError("onSetStreamVolumeW", ((Throwable) obj).getMessage());
                break;
            case 1:
                volumeDialogControllerImpl.mVolumeLogger.onAudioSharingAvailabilityRequestedError("register()", ((Throwable) obj).getMessage());
                break;
            default:
                AudioSharingInteractorImpl audioSharingInteractorImpl = volumeDialogControllerImpl.mAudioSharingInteractor;
                JavaAdapter javaAdapter = volumeDialogControllerImpl.mJavaAdapter;
                if (((Boolean) obj).booleanValue()) {
                    Slog.d(VolumeDialogControllerImpl.TAG, "Start collect volume changes in audio sharing");
                    Flow flow = audioSharingInteractorImpl.volume;
                    VolumeDialogControllerImpl$$ExternalSyntheticLambda8 volumeDialogControllerImpl$$ExternalSyntheticLambda8 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda8(0);
                    volumeDialogControllerImpl$$ExternalSyntheticLambda8.f$0 = volumeDialogControllerImpl;
                    VarHandle.storeStoreFence();
                    javaAdapter.alwaysCollectFlow(flow, volumeDialogControllerImpl$$ExternalSyntheticLambda8);
                    StateFlow stateFlow = audioSharingInteractorImpl.isInAudioSharing;
                    VolumeDialogControllerImpl$$ExternalSyntheticLambda8 volumeDialogControllerImpl$$ExternalSyntheticLambda82 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda8(1);
                    volumeDialogControllerImpl$$ExternalSyntheticLambda82.f$0 = volumeDialogControllerImpl;
                    VarHandle.storeStoreFence();
                    javaAdapter.alwaysCollectFlow(stateFlow, volumeDialogControllerImpl$$ExternalSyntheticLambda82);
                }
                break;
        }
        return null;
    }
}
