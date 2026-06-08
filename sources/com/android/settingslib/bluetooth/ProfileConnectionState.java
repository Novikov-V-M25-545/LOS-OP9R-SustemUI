package com.android.settingslib.bluetooth;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ProfileConnectionState {
    public int bluetoothProfile;
    public CachedBluetoothDevice cachedDevice;
    public int state;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileConnectionState)) {
            return false;
        }
        ProfileConnectionState profileConnectionState = (ProfileConnectionState) obj;
        return Intrinsics.areEqual(this.cachedDevice, profileConnectionState.cachedDevice) && this.state == profileConnectionState.state && this.bluetoothProfile == profileConnectionState.bluetoothProfile;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bluetoothProfile) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.state, this.cachedDevice.hashCode() * 31, 31);
    }

    public final String toString() {
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
        int i = this.state;
        int i2 = this.bluetoothProfile;
        StringBuilder sb = new StringBuilder("ProfileConnectionState(cachedDevice=");
        sb.append(cachedBluetoothDevice);
        sb.append(", state=");
        sb.append(i);
        sb.append(", bluetoothProfile=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i2, ")");
    }
}
