package com.android.systemui.accessibility.hearingaid;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHapClient;
import android.util.Log;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.HapClientProfile;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesPresetsController implements LocalBluetoothProfileManager.ServiceListener, BluetoothHapClient.Callback {
    public int mActivePresetIndex;
    public CachedBluetoothDevice mDevice;
    public HapClientProfile mHapClientProfile;
    public HearingDevicesDialogDelegate.AnonymousClass1 mPresetCallback;
    public List mPresetInfos;
    public LocalBluetoothProfileManager mProfileManager;
    public int mSelectedPresetIndex;

    public final boolean isPresetControlAvailable() {
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        boolean z = cachedBluetoothDevice != null && cachedBluetoothDevice.isConnectedHapClientDevice();
        List list = this.mPresetInfos;
        return z && (list != null && !list.isEmpty());
    }

    public final void onPresetInfoChanged(BluetoothDevice bluetoothDevice, List list, int i) {
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        if (cachedBluetoothDevice != null && bluetoothDevice.equals(cachedBluetoothDevice.mDevice)) {
            refreshPresetInfo();
        }
    }

    public final void onPresetSelected(BluetoothDevice bluetoothDevice, int i, int i2) {
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        if (cachedBluetoothDevice != null && bluetoothDevice.equals(cachedBluetoothDevice.mDevice)) {
            refreshPresetInfo();
        }
    }

    public final void onPresetSelectionFailed(BluetoothDevice bluetoothDevice, int i) {
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        if (cachedBluetoothDevice != null && bluetoothDevice.equals(cachedBluetoothDevice.mDevice)) {
            Log.w("HearingDevicesPresetsController", "onPresetSelectionFailed, device: " + bluetoothDevice.getAddress() + ", reason: " + i);
            HearingDevicesDialogDelegate.AnonymousClass1 anonymousClass1 = this.mPresetCallback;
            if (anonymousClass1 != null) {
                anonymousClass1.onPresetCommandFailed();
            }
        }
    }

    public final void onPresetSelectionForGroupFailed(int i, int i2) {
        HapClientProfile hapClientProfile;
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        if (cachedBluetoothDevice == null || (hapClientProfile = this.mHapClientProfile) == null || i != hapClientProfile.getHapGroup(cachedBluetoothDevice.mDevice)) {
            return;
        }
        Log.w("HearingDevicesPresetsController", "onPresetSelectionForGroupFailed, group: " + i + ", reason: " + i2);
        selectPresetIndependently(this.mSelectedPresetIndex);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceConnected() {
        HapClientProfile hapClientProfile = this.mHapClientProfile;
        if (hapClientProfile == null || !hapClientProfile.mIsProfileReady) {
            return;
        }
        ((CopyOnWriteArrayList) this.mProfileManager.mServiceListeners).remove(this);
        registerHapCallback();
        refreshPresetInfo();
    }

    public final void onSetPresetNameFailed(BluetoothDevice bluetoothDevice, int i) {
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        if (cachedBluetoothDevice != null && bluetoothDevice.equals(cachedBluetoothDevice.mDevice)) {
            Log.w("HearingDevicesPresetsController", "onSetPresetNameFailed, device: " + bluetoothDevice.getAddress() + ", reason: " + i);
            HearingDevicesDialogDelegate.AnonymousClass1 anonymousClass1 = this.mPresetCallback;
            if (anonymousClass1 != null) {
                anonymousClass1.onPresetCommandFailed();
            }
        }
    }

    public final void onSetPresetNameForGroupFailed(int i, int i2) {
        HapClientProfile hapClientProfile;
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        if (cachedBluetoothDevice == null || (hapClientProfile = this.mHapClientProfile) == null) {
            return;
        }
        if (i == hapClientProfile.getHapGroup(cachedBluetoothDevice.mDevice)) {
            Log.w("HearingDevicesPresetsController", "onSetPresetNameForGroupFailed, group: " + i + ", reason: " + i2);
        }
        HearingDevicesDialogDelegate.AnonymousClass1 anonymousClass1 = this.mPresetCallback;
        if (anonymousClass1 != null) {
            anonymousClass1.onPresetCommandFailed();
        }
    }

    public final void refreshPresetInfo() {
        int activePresetIndex;
        HearingDevicesDialogDelegate.AnonymousClass1 anonymousClass1;
        CachedBluetoothDevice cachedBluetoothDevice;
        List allPresetInfo;
        List arrayList = new ArrayList();
        HapClientProfile hapClientProfile = this.mHapClientProfile;
        if (hapClientProfile == null || (cachedBluetoothDevice = this.mDevice) == null) {
            activePresetIndex = 0;
        } else {
            BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
            BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
            if (bluetoothHapClient == null) {
                Log.w("HapClientProfile", "Proxy not attached to service. Cannot get all preset info.");
                allPresetInfo = new ArrayList();
            } else {
                allPresetInfo = bluetoothHapClient.getAllPresetInfo(bluetoothDevice);
            }
            arrayList = allPresetInfo.stream().filter(new HearingDevicesPresetsController$$ExternalSyntheticLambda0(0)).toList();
            activePresetIndex = this.mHapClientProfile.getActivePresetIndex(this.mDevice.mDevice);
        }
        boolean zEquals = this.mPresetInfos.equals(arrayList);
        boolean z = this.mActivePresetIndex != activePresetIndex;
        this.mPresetInfos = arrayList;
        this.mActivePresetIndex = activePresetIndex;
        if ((!zEquals || z) && (anonymousClass1 = this.mPresetCallback) != null) {
            Executor executor = anonymousClass1.this$0.mMainExecutor;
            HearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1 hearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1 = new HearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1();
            hearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1.f$0 = anonymousClass1;
            hearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1.f$1 = arrayList;
            hearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1.f$2 = activePresetIndex;
            VarHandle.storeStoreFence();
            executor.execute(hearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1);
        }
    }

    public final void registerHapCallback() {
        HapClientProfile hapClientProfile = this.mHapClientProfile;
        if (hapClientProfile != null) {
            if (!hapClientProfile.mIsProfileReady) {
                ((CopyOnWriteArrayList) this.mProfileManager.mServiceListeners).add(this);
                Log.w("HearingDevicesPresetsController", "Profile is not ready yet, the callback will be registered once the profile is ready.");
                return;
            }
            try {
                MoreExecutors.ListeningDecorator backgroundExecutor = ThreadUtils.getBackgroundExecutor();
                BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
                if (bluetoothHapClient == null) {
                    Log.w("HapClientProfile", "Proxy not attached to service. Cannot register callback.");
                } else {
                    bluetoothHapClient.registerCallback(backgroundExecutor, this);
                }
            } catch (IllegalArgumentException e) {
                Log.w("HearingDevicesPresetsController", "Cannot register callback: " + e.getMessage());
            }
        }
    }

    public final void selectPresetIndependently(int i) {
        HapClientProfile hapClientProfile;
        CachedBluetoothDevice cachedBluetoothDevice = this.mDevice;
        if (cachedBluetoothDevice == null || (hapClientProfile = this.mHapClientProfile) == null) {
            return;
        }
        hapClientProfile.selectPreset(cachedBluetoothDevice.mDevice, i);
        CachedBluetoothDevice cachedBluetoothDevice2 = this.mDevice.mSubDevice;
        if (cachedBluetoothDevice2 != null) {
            this.mHapClientProfile.selectPreset(cachedBluetoothDevice2.mDevice, i);
        }
        Iterator it = this.mDevice.mMemberDevices.iterator();
        while (it.hasNext()) {
            this.mHapClientProfile.selectPreset(((CachedBluetoothDevice) it.next()).mDevice, i);
        }
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceDisconnected() {
    }
}
