package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcastChannel;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothUtils$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BluetoothUtils$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((LocalBluetoothManager) obj).mProfileManager;
            case 1:
                return Integer.valueOf(((BluetoothLeBroadcastChannel) obj).getChannelIndex());
            case 2:
                return Integer.valueOf(BluetoothUtils.getGroupId((CachedBluetoothDevice) obj));
            case 3:
                return ((LocalBluetoothProfileManager) obj).mLeAudioBroadcastAssistant;
            case 4:
                return ((LocalBluetoothProfileManager) obj).mLeAudioProfile;
            default:
                return ((LocalBluetoothManager) obj).mCachedDeviceManager;
        }
    }
}
