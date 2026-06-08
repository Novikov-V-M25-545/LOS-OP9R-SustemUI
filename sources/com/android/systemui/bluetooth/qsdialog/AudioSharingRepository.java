package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface AudioSharingRepository {
    Object addSource(Continuation continuation);

    Object audioSharingAvailable(ContinuationImpl continuationImpl);

    Flow getAudioSourceStateUpdate();

    StateFlow getInAudioSharing();

    LocalBluetoothLeBroadcast getLeAudioBroadcastProfile();

    StateFlow isAudioSharingProfilesReady();

    Object setActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation);

    Object startAudioSharing(Continuation continuation);

    Object stopAudioSharing(Continuation continuation);
}
