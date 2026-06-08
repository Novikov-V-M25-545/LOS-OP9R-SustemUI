package com.android.settingslib.volume.data.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface AudioSharingRepository {
    Object audioSharingAvailable(ContinuationImpl continuationImpl);

    StateFlow getInAudioSharing();

    StateFlow getPrimaryDevice();

    StateFlow getPrimaryGroupId();

    StateFlow getSecondaryDevice();

    StateFlow getSecondaryGroupId();

    StateFlow getVolumeMap();

    Object setSecondaryVolume(int i, Continuation continuation);
}
