package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrivateBroadcastReceiveData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new PrivateBroadcastReceiveData$Companion$CREATOR$1();
    public final int broadcastId;
    public final String programInfo;
    public final Set selectedChannelIndex;
    public final BluetoothDevice sink;
    public final int sourceId;
    public final LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState state;

    public PrivateBroadcastReceiveData(BluetoothDevice bluetoothDevice, int i, int i2, String str, LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState, Set set) {
        this.sink = bluetoothDevice;
        this.sourceId = i;
        this.broadcastId = i2;
        this.programInfo = str;
        this.state = localBluetoothLeBroadcastSourceState;
        this.selectedChannelIndex = set;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivateBroadcastReceiveData)) {
            return false;
        }
        PrivateBroadcastReceiveData privateBroadcastReceiveData = (PrivateBroadcastReceiveData) obj;
        return Intrinsics.areEqual(this.sink, privateBroadcastReceiveData.sink) && this.sourceId == privateBroadcastReceiveData.sourceId && this.broadcastId == privateBroadcastReceiveData.broadcastId && Intrinsics.areEqual(this.programInfo, privateBroadcastReceiveData.programInfo) && this.state == privateBroadcastReceiveData.state && Intrinsics.areEqual(this.selectedChannelIndex, privateBroadcastReceiveData.selectedChannelIndex);
    }

    public final int hashCode() {
        BluetoothDevice bluetoothDevice = this.sink;
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.broadcastId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.sourceId, (bluetoothDevice == null ? 0 : bluetoothDevice.hashCode()) * 31, 31), 31), this.programInfo, 31);
        LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState = this.state;
        return this.selectedChannelIndex.hashCode() + ((iM + (localBluetoothLeBroadcastSourceState != null ? localBluetoothLeBroadcastSourceState.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PrivateBroadcastReceiveData(sink=" + this.sink + ", sourceId=" + this.sourceId + ", broadcastId=" + this.broadcastId + ", programInfo=" + this.programInfo + ", state=" + this.state + ", selectedChannelIndex=" + this.selectedChannelIndex + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.sink, i);
        parcel.writeInt(this.sourceId);
        parcel.writeInt(this.broadcastId);
        parcel.writeString(this.programInfo);
        parcel.writeSerializable(this.state);
        parcel.writeSerializable(new HashSet(this.selectedChannelIndex));
    }
}
