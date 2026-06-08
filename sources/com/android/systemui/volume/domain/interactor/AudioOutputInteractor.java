package com.android.systemui.volume.domain.interactor;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioOutputInteractor {
    public AudioSharingInteractorImpl audioSharingInteractor;
    public BluetoothAdapter bluetoothAdapter;
    public Context context;
    public ReadonlyStateFlow currentAudioDevice;
    public DeviceIconInteractor deviceIconInteractor;
    public LocalBluetoothManager localBluetoothManager;
    public MediaOutputInteractor mediaOutputInteractor;
}
