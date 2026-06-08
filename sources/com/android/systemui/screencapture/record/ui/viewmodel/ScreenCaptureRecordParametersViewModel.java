package com.android.systemui.screencapture.record.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordParametersInteractor;
import com.android.systemui.screencapture.record.shared.model.ScreenCaptureRecordParametersModel;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureRecordParametersViewModel extends HydratedActivatable {
    public ParcelableSnapshotMutableState audioSource$delegate;
    public ParcelableSnapshotMutableState hevc$delegate;
    public ScreenCaptureRecordParametersInteractor interactor;
    public ParcelableSnapshotMutableState longerDuration$delegate;
    public ParcelableSnapshotMutableState lowQuality$delegate;
    public ParcelableSnapshotMutableState shouldShowFrontCamera$delegate;
    public ParcelableSnapshotMutableState shouldShowTaps$delegate;

    public final boolean getShouldRecordDevice() {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.audioSource$delegate;
        return ((ScreenRecordingAudioSource) parcelableSnapshotMutableState.getValue()) == ScreenRecordingAudioSource.MIC_AND_INTERNAL || ((ScreenRecordingAudioSource) parcelableSnapshotMutableState.getValue()) == ScreenRecordingAudioSource.INTERNAL;
    }

    public final boolean getShouldRecordMicrophone() {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.audioSource$delegate;
        return ((ScreenRecordingAudioSource) parcelableSnapshotMutableState.getValue()) == ScreenRecordingAudioSource.MIC_AND_INTERNAL || ((ScreenRecordingAudioSource) parcelableSnapshotMutableState.getValue()) == ScreenRecordingAudioSource.MIC;
    }

    public final void setAudioSource(ScreenRecordingAudioSource screenRecordingAudioSource) {
        Object value;
        StateFlowImpl stateFlowImpl = this.interactor.repository._parameters;
        do {
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, ScreenCaptureRecordParametersModel.copy$default((ScreenCaptureRecordParametersModel) value, screenRecordingAudioSource, false, false, 125)));
    }
}
