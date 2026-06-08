package com.android.settingslib.volume.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingRepositoryEmptyImpl implements AudioSharingRepository {
    public StateFlowImpl inAudioSharing;
    public StateFlowImpl primaryGroupId;
    public StateFlowImpl secondaryGroupId;
    public StateFlowImpl volumeMap;

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final Object audioSharingAvailable(ContinuationImpl continuationImpl) {
        return Boolean.FALSE;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getPrimaryDevice() {
        return StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getPrimaryGroupId() {
        return this.primaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getSecondaryDevice() {
        return StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getSecondaryGroupId() {
        return this.secondaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getVolumeMap() {
        return this.volumeMap;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final Object setSecondaryVolume(int i, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
