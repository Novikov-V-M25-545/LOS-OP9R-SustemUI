package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothUuid;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.ParcelUuid;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.util.Pair;
import androidx.collection.ArraySet;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.util.ArrayUtils;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceStatsLogUtils;
import com.android.systemui.keyboard.KeyboardUI;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothEventManager {
    public static final boolean DEBUG = Log.isLoggable("BluetoothEventManager", 3);
    public IntentFilter mAdapterIntentFilter;
    public BluetoothBroadcastReceiver mBroadcastReceiver;
    public LocalBluetoothManager mBtManager;
    public Collection mCallbacks;
    public Context mContext;
    public CachedBluetoothDeviceManager mDeviceManager;
    public Map mHandlerMap;
    public boolean mIsWorkProfile;
    public LocalBluetoothAdapter mLocalAdapter;
    public BluetoothBroadcastReceiver mProfileBroadcastReceiver;
    public IntentFilter mProfileIntentFilter;
    public android.os.Handler mReceiverHandler;
    public UserHandle mUserHandle;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BluetoothBroadcastReceiver extends BroadcastReceiver {
        public BluetoothBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            Handler handler = (Handler) BluetoothEventManager.this.mHandlerMap.get(action);
            if (handler != null) {
                handler.onReceive(context, intent, bluetoothDevice);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceFoundHandler implements Handler {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BluetoothEventManager this$0;

        public /* synthetic */ DeviceFoundHandler(int i) {
            this.$r8$classId = i;
        }

        private final void onReceive$com$android$settingslib$bluetooth$BluetoothEventManager$BondStateChangedHandler(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            int i;
            if (bluetoothDevice == null) {
                Log.e("BluetoothEventManager", "ACTION_BOND_STATE_CHANGED with no EXTRA_DEVICE");
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", ConstraintSet.Layout.UNSET_GONE_MARGIN);
            synchronized (this.this$0.mDeviceManager) {
            }
            CachedBluetoothDevice cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
            if (cachedBluetoothDeviceFindDevice == null) {
                Log.w("BluetoothEventManager", "Got bonding state changed for " + bluetoothDevice + ", but we have no record of that device.");
                cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.addDevice(bluetoothDevice);
            }
            if (intExtra == 12) {
                CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.this$0.mDeviceManager;
                synchronized (cachedBluetoothDeviceManager) {
                    String identityAddress = bluetoothDevice.getIdentityAddress();
                    if (identityAddress != null && !identityAddress.equals(bluetoothDevice.getAddress())) {
                        List list = cachedBluetoothDeviceManager.mCachedDevices;
                        CachedBluetoothDeviceManager$$ExternalSyntheticLambda3 cachedBluetoothDeviceManager$$ExternalSyntheticLambda3 = new CachedBluetoothDeviceManager$$ExternalSyntheticLambda3();
                        cachedBluetoothDeviceManager$$ExternalSyntheticLambda3.f$0 = identityAddress;
                        VarHandle.storeStoreFence();
                        list.removeIf(cachedBluetoothDeviceManager$$ExternalSyntheticLambda3);
                    }
                }
            }
            Iterator it = ((CopyOnWriteArrayList) this.this$0.mCallbacks).iterator();
            while (it.hasNext()) {
                ((BluetoothCallback) it.next()).onDeviceBondStateChanged(cachedBluetoothDeviceFindDevice, intExtra);
            }
            intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", ConstraintSet.Layout.UNSET_GONE_MARGIN);
            if (intExtra == 10) {
                synchronized (cachedBluetoothDeviceFindDevice.mProfileLock) {
                    ((CopyOnWriteArrayList) cachedBluetoothDeviceFindDevice.mProfiles).clear();
                }
                cachedBluetoothDeviceFindDevice.mDevice.setPhonebookAccessPermission(0);
                cachedBluetoothDeviceFindDevice.mDevice.setMessageAccessPermission(0);
                cachedBluetoothDeviceFindDevice.mDevice.setSimAccessPermission(0);
                cachedBluetoothDeviceFindDevice.mBondTimestamp = null;
            }
            cachedBluetoothDeviceFindDevice.refresh();
            if (intExtra == 12) {
                cachedBluetoothDeviceFindDevice.mBondTimestamp = new Timestamp(System.currentTimeMillis());
                if (cachedBluetoothDeviceFindDevice.mDevice.isBondingInitiatedLocally()) {
                    cachedBluetoothDeviceFindDevice.connect$1();
                }
                HearingDeviceStatsLogUtils.sJustBondedDeviceAddressSet.add(cachedBluetoothDeviceFindDevice.mDevice.getAddress());
            }
            if (intExtra == 10) {
                if (BluetoothEventManager.DEBUG) {
                    Log.d("BluetoothEventManager", "BondStateChangedHandler: cachedDevice.getGroupId() = " + cachedBluetoothDeviceFindDevice.mGroupId + ", cachedDevice.getHiSyncId()= " + cachedBluetoothDeviceFindDevice.getHiSyncId());
                }
                if (cachedBluetoothDeviceFindDevice.mGroupId != -1 || cachedBluetoothDeviceFindDevice.getHiSyncId() != 0) {
                    Log.d("BluetoothEventManager", "BondStateChangedHandler: Start onDeviceUnpaired");
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager2 = this.this$0.mDeviceManager;
                    synchronized (cachedBluetoothDeviceManager2) {
                        try {
                            cachedBluetoothDeviceManager2.mHearingAidDeviceManager.clearLocalDataIfNeeded(cachedBluetoothDeviceFindDevice);
                            cachedBluetoothDeviceFindDevice.setGroupId(-1);
                            CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice = cachedBluetoothDeviceManager2.mCsipDeviceManager.findMainDevice(cachedBluetoothDeviceFindDevice);
                            HashSet<CachedBluetoothDevice> hashSet = new HashSet(cachedBluetoothDeviceFindDevice.mMemberDevices);
                            if (!hashSet.isEmpty()) {
                                for (CachedBluetoothDevice cachedBluetoothDevice : hashSet) {
                                    cachedBluetoothDevice.unpair();
                                    cachedBluetoothDevice.setGroupId(-1);
                                    cachedBluetoothDevice.release();
                                    cachedBluetoothDeviceFindDevice.mMemberDevices.remove(cachedBluetoothDevice);
                                }
                            } else if (cachedBluetoothDeviceFindMainDevice != null) {
                                cachedBluetoothDeviceFindMainDevice.unpair();
                            }
                            CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice2 = cachedBluetoothDeviceManager2.mHearingAidDeviceManager.findMainDevice(cachedBluetoothDeviceFindDevice);
                            CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDeviceFindDevice.mSubDevice;
                            if (cachedBluetoothDevice2 != null) {
                                cachedBluetoothDevice2.unpair();
                                cachedBluetoothDeviceFindDevice.mSubDevice = null;
                            } else if (cachedBluetoothDeviceFindMainDevice2 != null) {
                                cachedBluetoothDeviceFindMainDevice2.unpair();
                                cachedBluetoothDeviceFindMainDevice2.mSubDevice = null;
                            }
                            if (cachedBluetoothDeviceFindDevice.mHearingAidInfo != null) {
                                cachedBluetoothDeviceManager2.mHearingAidDeviceManager.notifyDevicesConnectionStatusChanged();
                            }
                        } finally {
                        }
                    }
                }
                int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.REASON", ConstraintSet.Layout.UNSET_GONE_MARGIN);
                String name = cachedBluetoothDeviceFindDevice.getName();
                if (BluetoothEventManager.DEBUG) {
                    Log.d("BluetoothEventManager", "showUnbondMessage() name : " + name + ", reason : " + intExtra2);
                }
                switch (intExtra2) {
                    case 1:
                        i = R.string.bluetooth_pairing_pin_error_message;
                        break;
                    case 2:
                        i = R.string.bluetooth_pairing_rejected_error_message;
                        break;
                    case 3:
                    default:
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(intExtra2, "showUnbondMessage: Not displaying any message for reason: ", "BluetoothEventManager");
                        return;
                    case 4:
                        i = R.string.bluetooth_pairing_device_down_error_message;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        i = R.string.bluetooth_pairing_error_message;
                        break;
                }
                KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
                if (bluetoothErrorListener != null) {
                    bluetoothErrorListener.this$0.mHandler.obtainMessage(11, i, 0, new Pair(context, name)).sendToTarget();
                }
            }
        }

        @Override // com.android.settingslib.bluetooth.BluetoothEventManager.Handler
        public final void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            int i;
            int i2 = 2;
            switch (this.$r8$classId) {
                case 0:
                    short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", Short.MIN_VALUE);
                    intent.getStringExtra("android.bluetooth.device.extra.NAME");
                    intent.getBooleanExtra("android.bluetooth.extra.IS_COORDINATED_SET_MEMBER", false);
                    BluetoothEventManager bluetoothEventManager = this.this$0;
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager = bluetoothEventManager.mDeviceManager;
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice == null) {
                        cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.addDevice(bluetoothDevice);
                        Log.d("BluetoothEventManager", "DeviceFoundHandler created new CachedBluetoothDevice " + cachedBluetoothDeviceFindDevice.mDevice.getAnonymizedAddress());
                    } else if (cachedBluetoothDeviceFindDevice.mDevice.getBondState() == 12 && !cachedBluetoothDeviceFindDevice.mDevice.isConnected()) {
                        bluetoothEventManager.dispatchDeviceAdded(cachedBluetoothDeviceFindDevice);
                    }
                    if (cachedBluetoothDeviceFindDevice.mRssi != shortExtra) {
                        cachedBluetoothDeviceFindDevice.mRssi = shortExtra;
                        cachedBluetoothDeviceFindDevice.dispatchAttributesChanged();
                    }
                    cachedBluetoothDeviceFindDevice.setJustDiscovered(true);
                    return;
                case 1:
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", ConstraintSet.Layout.UNSET_GONE_MARGIN);
                    this.this$0.mLocalAdapter.setBluetoothStateInt(intExtra);
                    Iterator it = ((CopyOnWriteArrayList) this.this$0.mCallbacks).iterator();
                    while (it.hasNext()) {
                        ((BluetoothCallback) it.next()).onBluetoothStateChanged(intExtra);
                    }
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager2 = this.this$0.mDeviceManager;
                    synchronized (cachedBluetoothDeviceManager2) {
                        if (intExtra == 13) {
                            try {
                                for (int size = cachedBluetoothDeviceManager2.mCachedDevices.size() - 1; size >= 0; size--) {
                                    CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) cachedBluetoothDeviceManager2.mCachedDevices.get(size);
                                    Set set = cachedBluetoothDevice.mMemberDevices;
                                    if (set.isEmpty()) {
                                        CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice.mSubDevice;
                                        if (cachedBluetoothDevice2 != null && cachedBluetoothDevice2.mDevice.getBondState() != 12) {
                                            cachedBluetoothDevice.mSubDevice = null;
                                        }
                                    } else {
                                        set.removeIf(new CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(i2));
                                    }
                                    if (cachedBluetoothDevice.mDevice.getBondState() != 12) {
                                        cachedBluetoothDevice.setJustDiscovered(false);
                                        cachedBluetoothDevice.release();
                                        cachedBluetoothDeviceManager2.mCachedDevices.remove(size);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                case 2:
                    onReceive$com$android$settingslib$bluetooth$BluetoothEventManager$BondStateChangedHandler(context, intent, bluetoothDevice);
                    return;
                case 3:
                    BluetoothEventManager bluetoothEventManager2 = this.this$0;
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager3 = bluetoothEventManager2.mDeviceManager;
                    if (bluetoothDevice == null) {
                        Log.w("BluetoothEventManager", "AclStateChangedHandler: device is null");
                        return;
                    }
                    String action = intent.getAction();
                    if (action == null) {
                        Log.w("BluetoothEventManager", "AclStateChangedHandler: action is null");
                        return;
                    }
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice2 = cachedBluetoothDeviceManager3.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice2 == null) {
                        cachedBluetoothDeviceFindDevice2 = cachedBluetoothDeviceManager3.addDevice(bluetoothDevice);
                        Log.d("BluetoothEventManager", "AclStateChangedHandler created new CachedBluetoothDevice " + bluetoothDevice.getAnonymizedAddress());
                    }
                    action.hashCode();
                    if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                        i = 2;
                    } else {
                        if (!action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                            Log.w("BluetoothEventManager", "ActiveDeviceChangedHandler: unknown action ".concat(action));
                            return;
                        }
                        i = 0;
                    }
                    int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.TRANSPORT", 1);
                    StringBuilder sb = new StringBuilder("onAclStateChanged: device ");
                    sb.append(cachedBluetoothDeviceFindDevice2.mDevice.getAnonymizedAddress());
                    sb.append(", state ");
                    sb.append(i);
                    sb.append(", transport ");
                    BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(sb, intExtra2, "CachedBluetoothDevice");
                    boolean z = i == 2;
                    if (z && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr) {
                        cachedBluetoothDeviceFindDevice2.mConnectAttempted = SystemClock.elapsedRealtime();
                        Log.d("CachedBluetoothDevice", "onAclStateChanged: device " + cachedBluetoothDeviceFindDevice2.mDevice.getAnonymizedAddress() + ", connect time is updated: " + cachedBluetoothDeviceFindDevice2.mConnectAttempted + ", le connection status: " + cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe + ", br/edr connection status: " + cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr);
                    }
                    if (intExtra2 == 2) {
                        cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe = z;
                    } else {
                        cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr = z;
                    }
                    if (!z && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr) {
                        cachedBluetoothDeviceFindDevice2.mConnectAttempted = -1L;
                        Log.d("CachedBluetoothDevice", "onAclStateChanged: device " + cachedBluetoothDeviceFindDevice2.mDevice.getAnonymizedAddress() + ", connect time is reset");
                    }
                    Iterator it2 = ((CopyOnWriteArrayList) bluetoothEventManager2.mCallbacks).iterator();
                    while (it2.hasNext()) {
                        ((BluetoothCallback) it2.next()).onAclConnectionStateChanged(cachedBluetoothDeviceFindDevice2, i);
                    }
                    return;
                case 4:
                    BluetoothEventManager bluetoothEventManager3 = this.this$0;
                    String action2 = intent.getAction();
                    if (action2 == null) {
                        Log.w("BluetoothEventManager", "ActiveDeviceChangedHandler: action is null");
                        return;
                    }
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice3 = bluetoothEventManager3.mDeviceManager.findDevice(bluetoothDevice);
                    if (!action2.equals("android.bluetooth.a2dp.profile.action.ACTIVE_DEVICE_CHANGED")) {
                        if (action2.equals("android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED")) {
                            i2 = 1;
                        } else if (action2.equals("android.bluetooth.hearingaid.profile.action.ACTIVE_DEVICE_CHANGED")) {
                            i2 = 21;
                        } else {
                            if (!action2.equals("android.bluetooth.action.LE_AUDIO_ACTIVE_DEVICE_CHANGED")) {
                                Log.w("BluetoothEventManager", "ActiveDeviceChangedHandler: unknown action ".concat(action2));
                                return;
                            }
                            i2 = 22;
                        }
                    }
                    bluetoothEventManager3.dispatchActiveDeviceChanged(cachedBluetoothDeviceFindDevice3, i2);
                    return;
                case 5:
                    if (intent.getAction() == null) {
                        Log.w("BluetoothEventManager", "AudioModeChangedHandler() action is null");
                        return;
                    }
                    BluetoothEventManager bluetoothEventManager4 = this.this$0;
                    Iterator it3 = bluetoothEventManager4.mDeviceManager.getCachedDevicesCopy().iterator();
                    while (it3.hasNext()) {
                        ((CachedBluetoothDevice) it3.next()).dispatchAttributesChanged();
                    }
                    Iterator it4 = ((CopyOnWriteArrayList) bluetoothEventManager4.mCallbacks).iterator();
                    while (it4.hasNext()) {
                        ((BluetoothCallback) it4.next()).onAudioModeChanged();
                    }
                    return;
                case 6:
                    if (intent.getAction() == null) {
                        Log.w("BluetoothEventManager", "AutoOnStateChangedHandler() action is null");
                        return;
                    }
                    int intExtra3 = intent.getIntExtra("android.bluetooth.extra.AUTO_ON_STATE", ConstraintSet.Layout.UNSET_GONE_MARGIN);
                    Iterator it5 = ((CopyOnWriteArrayList) this.this$0.mCallbacks).iterator();
                    while (it5.hasNext()) {
                        ((BluetoothCallback) it5.next()).onAutoOnStateChanged(intExtra3);
                    }
                    return;
                case 7:
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice4 = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice4 != null) {
                        cachedBluetoothDeviceFindDevice4.refresh();
                        return;
                    }
                    return;
                case 8:
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice5 = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice5 != null) {
                        cachedBluetoothDeviceFindDevice5.refresh();
                        return;
                    }
                    return;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    BluetoothEventManager bluetoothEventManager5 = this.this$0;
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice6 = bluetoothEventManager5.mDeviceManager.findDevice(bluetoothDevice);
                    int intExtra4 = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", ConstraintSet.Layout.UNSET_GONE_MARGIN);
                    Iterator it6 = ((CopyOnWriteArrayList) bluetoothEventManager5.mCallbacks).iterator();
                    while (it6.hasNext()) {
                        ((BluetoothCallback) it6.next()).onConnectionStateChanged(cachedBluetoothDeviceFindDevice6, intExtra4);
                    }
                    return;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice7 = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice7 != null) {
                        Log.d("CachedBluetoothDevice", "Device name: " + cachedBluetoothDeviceFindDevice7.getName());
                        cachedBluetoothDeviceFindDevice7.dispatchAttributesChanged();
                        return;
                    }
                    return;
                default:
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice8 = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice8 != null) {
                        cachedBluetoothDeviceFindDevice8.updateProfiles();
                        ParcelUuid[] uuids = cachedBluetoothDeviceFindDevice8.mDevice.getUuids();
                        long j = 60000;
                        if (!ArrayUtils.contains(uuids, BluetoothUuid.HOGP)) {
                            if (ArrayUtils.contains(uuids, BluetoothUuid.HEARING_AID)) {
                                j = 45000;
                            } else if (!ArrayUtils.contains(uuids, BluetoothUuid.LE_AUDIO)) {
                                j = 35000;
                            }
                        }
                        long j2 = cachedBluetoothDeviceFindDevice8.mConnectAttempted;
                        if (j2 == -1) {
                            j2 = 0;
                        }
                        Log.d("CachedBluetoothDevice", "onUuidChanged: Time since last connect/manual disconnect=" + (SystemClock.elapsedRealtime() - j2) + ", last connect attempt: " + cachedBluetoothDeviceFindDevice8.mConnectAttempted + ", device: " + cachedBluetoothDeviceFindDevice8.mDevice.getAnonymizedAddress());
                        long j3 = cachedBluetoothDeviceFindDevice8.mConnectAttempted;
                        if (j3 != -1 && j3 + j > SystemClock.elapsedRealtime()) {
                            Log.d("CachedBluetoothDevice", "onUuidChanged: triggering connectDevice");
                            cachedBluetoothDeviceFindDevice8.connectDevice();
                        }
                        cachedBluetoothDeviceFindDevice8.dispatchAttributesChanged();
                        return;
                    }
                    return;
            }
        }

        public /* synthetic */ DeviceFoundHandler(BluetoothEventManager bluetoothEventManager, int i) {
            this.$r8$classId = i;
            this.this$0 = bluetoothEventManager;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Handler {
        void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ScanningStateChangedHandler implements Handler {
        public final boolean mStarted;

        public ScanningStateChangedHandler(boolean z) {
            this.mStarted = z;
        }

        @Override // com.android.settingslib.bluetooth.BluetoothEventManager.Handler
        public final void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            Iterator it = ((CopyOnWriteArrayList) BluetoothEventManager.this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((BluetoothCallback) it.next()).getClass();
            }
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = BluetoothEventManager.this.mDeviceManager;
            boolean z = this.mStarted;
            synchronized (cachedBluetoothDeviceManager) {
                if (z) {
                    for (int size = cachedBluetoothDeviceManager.mCachedDevices.size() - 1; size >= 0; size--) {
                        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) cachedBluetoothDeviceManager.mCachedDevices.get(size);
                        cachedBluetoothDevice.setJustDiscovered(false);
                        Set set = cachedBluetoothDevice.mMemberDevices;
                        if (!set.isEmpty()) {
                            Iterator it2 = ((HashSet) set).iterator();
                            while (it2.hasNext()) {
                                ((CachedBluetoothDevice) it2.next()).setJustDiscovered(false);
                            }
                            return;
                        } else {
                            CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice.mSubDevice;
                            if (cachedBluetoothDevice2 != null) {
                                cachedBluetoothDevice2.setJustDiscovered(false);
                            }
                        }
                    }
                }
            }
        }
    }

    public void addHandler(String str, Handler handler) {
        this.mHandlerMap.put(str, handler);
        this.mAdapterIntentFilter.addAction(str);
    }

    public void addProfileHandler(String str, Handler handler) {
        this.mHandlerMap.put(str, handler);
        this.mProfileIntentFilter.addAction(str);
    }

    public void dispatchActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice;
        for (CachedBluetoothDevice cachedBluetoothDevice3 : this.mDeviceManager.getCachedDevicesCopy()) {
            CachedBluetoothDevice cachedBluetoothDevice4 = cachedBluetoothDevice3.mSubDevice;
            Set set = cachedBluetoothDevice3.mMemberDevices;
            ArraySet arraySet = new ArraySet(0);
            arraySet.add(cachedBluetoothDevice3);
            if (!set.isEmpty()) {
                arraySet.addAll(set);
            } else if (cachedBluetoothDevice4 != null) {
                arraySet.add(cachedBluetoothDevice4);
            }
            if (cachedBluetoothDevice != null) {
                Stream stream = arraySet.stream();
                BluetoothEventManager$$ExternalSyntheticLambda0 bluetoothEventManager$$ExternalSyntheticLambda0 = new BluetoothEventManager$$ExternalSyntheticLambda0();
                bluetoothEventManager$$ExternalSyntheticLambda0.f$0 = cachedBluetoothDevice;
                VarHandle.storeStoreFence();
                if (stream.anyMatch(bluetoothEventManager$$ExternalSyntheticLambda0)) {
                    Log.d("BluetoothEventManager", "The active device is in the set, report main device as active device:" + cachedBluetoothDevice3.mDevice + ", active device:" + cachedBluetoothDevice.mDevice);
                    cachedBluetoothDevice2 = cachedBluetoothDevice3;
                }
            }
            boolean zEquals = cachedBluetoothDevice3.equals(cachedBluetoothDevice2);
            BluetoothEventManager$$ExternalSyntheticLambda1 bluetoothEventManager$$ExternalSyntheticLambda1 = new BluetoothEventManager$$ExternalSyntheticLambda1();
            bluetoothEventManager$$ExternalSyntheticLambda1.f$0 = zEquals;
            bluetoothEventManager$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            arraySet.forEach(bluetoothEventManager$$ExternalSyntheticLambda1);
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.mDeviceManager;
            synchronized (cachedBluetoothDeviceManager) {
                if (cachedBluetoothDevice3.isHearingDevice()) {
                    cachedBluetoothDeviceManager.mHearingAidDeviceManager.onActiveDeviceChanged(cachedBluetoothDevice3);
                    cachedBluetoothDeviceManager.mHearingAidDeviceManager.notifyDevicesConnectionStatusChanged();
                }
            }
        }
        Iterator it = ((CopyOnWriteArrayList) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((BluetoothCallback) it.next()).onActiveDeviceChanged(cachedBluetoothDevice2, i);
        }
    }

    public final void dispatchDeviceAdded(CachedBluetoothDevice cachedBluetoothDevice) {
        Iterator it = ((CopyOnWriteArrayList) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((BluetoothCallback) it.next()).onDeviceAdded(cachedBluetoothDevice);
        }
    }

    public final void dispatchDeviceRemoved(CachedBluetoothDevice cachedBluetoothDevice) {
        Iterator it = ((CopyOnWriteArrayList) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((BluetoothCallback) it.next()).onDeviceDeleted(cachedBluetoothDevice);
        }
    }

    public final void readPairedDevices() {
        CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.mDeviceManager;
        Set<BluetoothDevice> bondedDevices = this.mLocalAdapter.mAdapter.getBondedDevices();
        if (bondedDevices == null) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (cachedBluetoothDeviceManager.findDevice(bluetoothDevice) == null) {
                cachedBluetoothDeviceManager.addDevice(bluetoothDevice);
            }
        }
    }

    public void registerAdapterIntentReceiver() {
        BluetoothBroadcastReceiver bluetoothBroadcastReceiver = this.mBroadcastReceiver;
        IntentFilter intentFilter = this.mAdapterIntentFilter;
        UserHandle userHandle = this.mUserHandle;
        if (userHandle == null) {
            this.mContext.registerReceiver(bluetoothBroadcastReceiver, intentFilter, null, this.mReceiverHandler, 2);
        } else {
            this.mContext.registerReceiverAsUser(bluetoothBroadcastReceiver, userHandle, intentFilter, null, this.mReceiverHandler, 2);
        }
    }

    public final void registerCallback(BluetoothCallback bluetoothCallback) {
        ((CopyOnWriteArrayList) this.mCallbacks).add(bluetoothCallback);
    }

    public void registerProfileIntentReceiver() {
        BluetoothBroadcastReceiver bluetoothBroadcastReceiver = this.mProfileBroadcastReceiver;
        IntentFilter intentFilter = this.mProfileIntentFilter;
        UserHandle userHandle = this.mUserHandle;
        if (userHandle == null) {
            this.mContext.registerReceiver(bluetoothBroadcastReceiver, intentFilter, null, this.mReceiverHandler, 2);
        } else {
            this.mContext.registerReceiverAsUser(bluetoothBroadcastReceiver, userHandle, intentFilter, null, this.mReceiverHandler, 2);
        }
    }

    public final void unregisterCallback(BluetoothCallback bluetoothCallback) {
        ((CopyOnWriteArrayList) this.mCallbacks).remove(bluetoothCallback);
    }
}
