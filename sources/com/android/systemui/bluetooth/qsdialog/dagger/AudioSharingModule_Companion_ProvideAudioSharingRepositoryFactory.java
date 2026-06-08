package com.android.systemui.bluetooth.qsdialog.dagger;

import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.AudioSharingRepository;
import com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryEmptyImpl;
import com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl;
import com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSharingModule_Companion_ProvideAudioSharingRepositoryFactory implements Provider {
    public static AudioSharingRepository provideAudioSharingRepository(LocalBluetoothManager localBluetoothManager, com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        if (localBluetoothManager != null) {
            return new AudioSharingRepositoryImpl(localBluetoothManager, audioSharingRepository, bluetoothTileDialogLogger, coroutineDispatcher, coroutineScope);
        }
        AudioSharingRepositoryEmptyImpl audioSharingRepositoryEmptyImpl = new AudioSharingRepositoryEmptyImpl();
        Boolean bool = Boolean.FALSE;
        audioSharingRepositoryEmptyImpl.isAudioSharingProfilesReady = StateFlowKt.MutableStateFlow(bool);
        audioSharingRepositoryEmptyImpl.audioSourceStateUpdate = EmptyFlow.INSTANCE;
        audioSharingRepositoryEmptyImpl.inAudioSharing = StateFlowKt.MutableStateFlow(bool);
        VarHandle.storeStoreFence();
        return audioSharingRepositoryEmptyImpl;
    }
}
