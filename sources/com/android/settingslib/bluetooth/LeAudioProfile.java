package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothProfile;
import android.util.Log;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LeAudioProfile implements LocalBluetoothProfile {
    public BluetoothAdapter mBluetoothAdapter;
    public ConcurrentHashMap mCachedCallbackExecutorMap;
    public CachedBluetoothDeviceManager mDeviceManager;
    public boolean mIsProfileReady;
    public LocalBluetoothProfileManager mProfileManager;
    public BluetoothLeAudio mService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LeAudioServiceListener implements BluetoothProfile.ServiceListener {
        public /* synthetic */ LeAudioProfile this$0;

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            BluetoothLeAudio bluetoothLeAudio = (BluetoothLeAudio) bluetoothProfile;
            this.this$0.mService = bluetoothLeAudio;
            List<BluetoothDevice> connectedDevices = bluetoothLeAudio.getConnectedDevices();
            while (!connectedDevices.isEmpty()) {
                BluetoothDevice bluetoothDeviceRemove = connectedDevices.remove(0);
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.findDevice(bluetoothDeviceRemove);
                if (cachedBluetoothDeviceFindDevice == null) {
                    cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.addDevice(bluetoothDeviceRemove);
                }
                cachedBluetoothDeviceFindDevice.onProfileStateChanged(this.this$0, 2);
                cachedBluetoothDeviceFindDevice.refresh();
            }
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.this$0.mDeviceManager;
            synchronized (cachedBluetoothDeviceManager) {
                cachedBluetoothDeviceManager.mHearingAidDeviceManager.updateHearingAidsDevices();
            }
            this.this$0.mProfileManager.callServiceConnectedListeners();
            LeAudioProfile leAudioProfile = this.this$0;
            if (leAudioProfile.mIsProfileReady) {
                return;
            }
            leAudioProfile.mIsProfileReady = true;
            ConcurrentHashMap concurrentHashMap = leAudioProfile.mCachedCallbackExecutorMap;
            LeAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0 leAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0 = new LeAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0();
            leAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            concurrentHashMap.forEach(leAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceDisconnected(int i) {
            this.this$0.mProfileManager.callServiceDisconnectedListeners();
            LeAudioProfile leAudioProfile = this.this$0;
            if (leAudioProfile.mIsProfileReady) {
                leAudioProfile.mIsProfileReady = false;
                leAudioProfile.mCachedCallbackExecutorMap.clear();
            }
        }
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean accessProfileEnabled() {
        return true;
    }

    public final void finalize() {
        if (this.mService != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(22, this.mService);
                this.mService = null;
            } catch (Throwable th) {
                Log.w("LeAudioProfile", "Error cleaning up LeAudio proxy", th);
            }
        }
    }

    public final List getActiveDevices() {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        return bluetoothAdapter == null ? new ArrayList() : bluetoothAdapter.getActiveDevices(22);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionPolicy(BluetoothDevice bluetoothDevice) {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        if (bluetoothLeAudio == null || bluetoothDevice == null) {
            return 0;
        }
        return bluetoothLeAudio.getConnectionPolicy(bluetoothDevice);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionStatus(BluetoothDevice bluetoothDevice) {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        if (bluetoothLeAudio == null) {
            return 0;
        }
        return bluetoothLeAudio.getConnectionState(bluetoothDevice);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getDrawableResource(BluetoothClass bluetoothClass) {
        if (bluetoothClass == null) {
            Log.e("LeAudioProfile", "No btClass.");
            return R.drawable.ic_bt_le_audio_speakers;
        }
        int deviceClass = bluetoothClass.getDeviceClass();
        return (deviceClass == 1024 || deviceClass == 1028 || deviceClass == 1040 || deviceClass == 1048) ? R.drawable.ic_bt_le_audio : R.drawable.ic_bt_le_audio_speakers;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getProfileId() {
        return 22;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isEnabled(BluetoothDevice bluetoothDevice) {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        return (bluetoothLeAudio == null || bluetoothDevice == null || bluetoothLeAudio.getConnectionPolicy(bluetoothDevice) <= 0) ? false : true;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isProfileReady() {
        return this.mIsProfileReady;
    }

    public final String toString() {
        return "LE_AUDIO";
    }
}
