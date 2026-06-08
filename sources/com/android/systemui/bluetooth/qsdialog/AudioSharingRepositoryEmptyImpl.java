package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingRepositoryEmptyImpl implements AudioSharingRepository {
    public EmptyFlow audioSourceStateUpdate;
    public StateFlowImpl inAudioSharing;
    public StateFlowImpl isAudioSharingProfilesReady;

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object addSource(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object audioSharingAvailable(ContinuationImpl continuationImpl) {
        return Boolean.FALSE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final LocalBluetoothLeBroadcast getLeAudioBroadcastProfile() {
        return null;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final StateFlow isAudioSharingProfilesReady() {
        return this.isAudioSharingProfilesReady;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object setActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object startAudioSharing(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object stopAudioSharing(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
