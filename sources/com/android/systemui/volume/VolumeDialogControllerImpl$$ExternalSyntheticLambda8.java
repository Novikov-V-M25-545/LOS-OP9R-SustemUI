package com.android.systemui.volume;

import android.util.Slog;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.VolumeDialogControllerImpl;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import com.android.wm.shell.R;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda8 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogControllerImpl f$0;

    public /* synthetic */ VolumeDialogControllerImpl$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        VolumeDialogControllerImpl volumeDialogControllerImpl = this.f$0;
        switch (i) {
            case 0:
                Integer num = (Integer) obj;
                AudioSharingInteractorImpl audioSharingInteractorImpl = volumeDialogControllerImpl.mAudioSharingInteractor;
                VolumeDialogControllerImpl.C c = volumeDialogControllerImpl.mCallbacks;
                String str = VolumeDialogControllerImpl.TAG;
                VolumeDialogController.State state = volumeDialogControllerImpl.mState;
                if (num != null) {
                    if (!state.states.contains(99)) {
                        VolumeDialogController.StreamState streamStateStreamStateW = volumeDialogControllerImpl.streamStateW(99);
                        streamStateStreamStateW.dynamic = true;
                        audioSharingInteractorImpl.getClass();
                        streamStateStreamStateW.levelMin = 0;
                        streamStateStreamStateW.levelMax = audioSharingInteractorImpl.volumeMax;
                        streamStateStreamStateW.routedToBluetooth = true;
                        if (streamStateStreamStateW.level != num.intValue()) {
                            streamStateStreamStateW.level = num.intValue();
                        }
                        String string = volumeDialogControllerImpl.mContext.getString(R.string.volume_dialog_guest_device_volume_description);
                        if (!Objects.equals(streamStateStreamStateW.remoteLabel, string)) {
                            streamStateStreamStateW.name = -1;
                            streamStateStreamStateW.remoteLabel = string;
                        }
                        Slog.d(str, "updateState, new audio sharing stream volume = " + num);
                        c.onStateChanged(state);
                    } else {
                        VolumeDialogController.StreamState streamState = (VolumeDialogController.StreamState) state.states.get(99);
                        if (streamState.level != num.intValue()) {
                            streamState.level = num.intValue();
                            Slog.d(str, "updateState, audio sharing stream volume = " + num);
                            c.onStateChanged(state);
                        }
                    }
                } else if (state.states.contains(99)) {
                    state.states.remove(99);
                    Slog.d(str, "Remove audio sharing stream");
                    c.onStateChanged(state);
                }
                break;
            default:
                volumeDialogControllerImpl.getClass();
                volumeDialogControllerImpl.mInAudioSharing = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
