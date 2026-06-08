package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CachedBluetoothDeviceManager {
    static int sLateBondingTimeoutMillis = 10000;
    public LocalBluetoothManager mBtManager;
    List mCachedDevices;
    public Context mContext;
    CsipDeviceManager mCsipDeviceManager;
    HearingAidDeviceManager mHearingAidDeviceManager;

    public final CachedBluetoothDevice addDevice(BluetoothDevice bluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDeviceFindDevice;
        LocalBluetoothProfileManager localBluetoothProfileManager = this.mBtManager.mProfileManager;
        synchronized (this) {
            try {
                cachedBluetoothDeviceFindDevice = findDevice(bluetoothDevice);
                if (cachedBluetoothDeviceFindDevice == null) {
                    cachedBluetoothDeviceFindDevice = new CachedBluetoothDevice(this.mContext, localBluetoothProfileManager, bluetoothDevice);
                    this.mCsipDeviceManager.initCsipDeviceIfNeeded(cachedBluetoothDeviceFindDevice);
                    HearingAidInfo hearingAidInfoGenerateHearingAidInfo = this.mHearingAidDeviceManager.generateHearingAidInfo(cachedBluetoothDeviceFindDevice);
                    if (hearingAidInfoGenerateHearingAidInfo != null) {
                        cachedBluetoothDeviceFindDevice.mHearingAidInfo = hearingAidInfoGenerateHearingAidInfo;
                        cachedBluetoothDeviceFindDevice.dispatchAttributesChanged();
                    }
                    if (!this.mCsipDeviceManager.setMemberDeviceIfNeeded(cachedBluetoothDeviceFindDevice) && !this.mHearingAidDeviceManager.setSubDeviceIfNeeded(cachedBluetoothDeviceFindDevice)) {
                        this.mCachedDevices.add(cachedBluetoothDeviceFindDevice);
                        this.mBtManager.mEventManager.dispatchDeviceAdded(cachedBluetoothDeviceFindDevice);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cachedBluetoothDeviceFindDevice;
    }

    public final synchronized void clearNonBondedDevices() {
        clearNonBondedSubDevices();
        ArrayList arrayList = new ArrayList();
        Stream streamFilter = this.mCachedDevices.stream().filter(new CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(0));
        CachedBluetoothDeviceManager$$ExternalSyntheticLambda1 cachedBluetoothDeviceManager$$ExternalSyntheticLambda1 = new CachedBluetoothDeviceManager$$ExternalSyntheticLambda1();
        cachedBluetoothDeviceManager$$ExternalSyntheticLambda1.f$0 = arrayList;
        VarHandle.storeStoreFence();
        streamFilter.forEach(cachedBluetoothDeviceManager$$ExternalSyntheticLambda1);
        this.mCachedDevices.removeAll(arrayList);
    }

    public final void clearNonBondedSubDevices() {
        for (int size = this.mCachedDevices.size() - 1; size >= 0; size--) {
            CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) this.mCachedDevices.get(size);
            Set set = cachedBluetoothDevice.mMemberDevices;
            if (!set.isEmpty()) {
                set.removeIf(new CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(1));
                return;
            }
            CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice.mSubDevice;
            if (cachedBluetoothDevice2 != null && cachedBluetoothDevice2.mDevice.getBondState() == 10) {
                cachedBluetoothDevice2.release();
                cachedBluetoothDevice.mSubDevice = null;
            }
        }
    }

    public final synchronized CachedBluetoothDevice findDevice(BluetoothDevice bluetoothDevice) {
        for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
            if (cachedBluetoothDevice.mDevice.equals(bluetoothDevice)) {
                return cachedBluetoothDevice;
            }
            Set<CachedBluetoothDevice> set = cachedBluetoothDevice.mMemberDevices;
            if (!set.isEmpty()) {
                for (CachedBluetoothDevice cachedBluetoothDevice2 : set) {
                    if (cachedBluetoothDevice2.mDevice.equals(bluetoothDevice)) {
                        return cachedBluetoothDevice2;
                    }
                }
            }
            CachedBluetoothDevice cachedBluetoothDevice3 = cachedBluetoothDevice.mSubDevice;
            if (cachedBluetoothDevice3 != null && cachedBluetoothDevice3.mDevice.equals(bluetoothDevice)) {
                return cachedBluetoothDevice3;
            }
        }
        return null;
    }

    public final synchronized Collection getCachedDevicesCopy() {
        return new ArrayList(this.mCachedDevices);
    }

    public final HearingAidDeviceManager getHearingAidDeviceManager() {
        return this.mHearingAidDeviceManager;
    }
}
