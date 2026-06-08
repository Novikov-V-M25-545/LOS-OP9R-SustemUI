package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrivateBroadcastReceiveData$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        HashSet hashSet;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader(), BluetoothDevice.class);
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        String str = string;
        LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState = (LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState) parcel.readSerializable(LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.class.getClassLoader(), LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.class);
        HashSet hashSet2 = (HashSet) parcel.readSerializable(HashSet.class.getClassLoader(), HashSet.class);
        if (hashSet2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : hashSet2) {
                if (obj instanceof Integer) {
                    arrayList.add(obj);
                }
            }
            hashSet = new HashSet(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 12)));
            CollectionsKt.toCollection(arrayList, hashSet);
        } else {
            hashSet = LocalBluetoothLeBroadcastAssistant.UNKNOWN_CHANNEL;
        }
        return new PrivateBroadcastReceiveData(bluetoothDevice, i, i2, str, localBluetoothLeBroadcastSourceState, hashSet);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new PrivateBroadcastReceiveData[i];
    }
}
