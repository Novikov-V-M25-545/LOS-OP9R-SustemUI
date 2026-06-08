package com.android.settingslib.bluetooth;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.BluetoothEventManager.BluetoothBroadcastReceiver;
import com.android.settingslib.bluetooth.BluetoothEventManager.ScanningStateChangedHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalBluetoothManager {
    public static LocalBluetoothManager sInstance;
    public final CachedBluetoothDeviceManager mCachedDeviceManager;
    public final BluetoothEventManager mEventManager;
    public final LocalBluetoothAdapter mLocalAdapter;
    public final LocalBluetoothProfileManager mProfileManager;

    public LocalBluetoothManager(LocalBluetoothAdapter localBluetoothAdapter, Context context, Handler handler, UserHandle userHandle) {
        Context applicationContext = context.getApplicationContext();
        this.mLocalAdapter = localBluetoothAdapter;
        CachedBluetoothDeviceManager cachedBluetoothDeviceManager = new CachedBluetoothDeviceManager();
        ArrayList arrayList = new ArrayList();
        cachedBluetoothDeviceManager.mCachedDevices = arrayList;
        cachedBluetoothDeviceManager.mContext = applicationContext;
        cachedBluetoothDeviceManager.mBtManager = this;
        HearingAidDeviceManager hearingAidDeviceManager = new HearingAidDeviceManager();
        hearingAidDeviceManager.mDevicesConnectionStatus = -1;
        boolean z = false;
        z = false;
        hearingAidDeviceManager.mInitialDevicesConnectionStatusUpdate = false;
        hearingAidDeviceManager.mContext = applicationContext;
        hearingAidDeviceManager.mContentResolver = applicationContext.getContentResolver();
        hearingAidDeviceManager.mBtManager = this;
        hearingAidDeviceManager.mCachedDevices = arrayList;
        hearingAidDeviceManager.mRoutingHelper = new HearingAidAudioRoutingHelper(applicationContext);
        VarHandle.storeStoreFence();
        cachedBluetoothDeviceManager.mHearingAidDeviceManager = hearingAidDeviceManager;
        CsipDeviceManager csipDeviceManager = new CsipDeviceManager();
        csipDeviceManager.mContext = applicationContext;
        csipDeviceManager.mBtManager = this;
        csipDeviceManager.mCachedDevices = arrayList;
        VarHandle.storeStoreFence();
        cachedBluetoothDeviceManager.mCsipDeviceManager = csipDeviceManager;
        VarHandle.storeStoreFence();
        this.mCachedDeviceManager = cachedBluetoothDeviceManager;
        BluetoothEventManager bluetoothEventManager = new BluetoothEventManager();
        bluetoothEventManager.mBroadcastReceiver = bluetoothEventManager.new BluetoothBroadcastReceiver();
        bluetoothEventManager.mProfileBroadcastReceiver = bluetoothEventManager.new BluetoothBroadcastReceiver();
        bluetoothEventManager.mCallbacks = new CopyOnWriteArrayList();
        bluetoothEventManager.mIsWorkProfile = false;
        bluetoothEventManager.mLocalAdapter = localBluetoothAdapter;
        bluetoothEventManager.mBtManager = this;
        bluetoothEventManager.mDeviceManager = cachedBluetoothDeviceManager;
        bluetoothEventManager.mAdapterIntentFilter = new IntentFilter();
        bluetoothEventManager.mProfileIntentFilter = new IntentFilter();
        bluetoothEventManager.mHandlerMap = new HashMap();
        bluetoothEventManager.mContext = applicationContext;
        bluetoothEventManager.mUserHandle = userHandle;
        bluetoothEventManager.mReceiverHandler = handler;
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler = new BluetoothEventManager.DeviceFoundHandler(1);
        deviceFoundHandler.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.adapter.action.STATE_CHANGED", deviceFoundHandler);
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler2 = new BluetoothEventManager.DeviceFoundHandler(9);
        deviceFoundHandler2.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED", deviceFoundHandler2);
        bluetoothEventManager.addHandler("android.bluetooth.adapter.action.DISCOVERY_STARTED", bluetoothEventManager.new ScanningStateChangedHandler(true));
        bluetoothEventManager.addHandler("android.bluetooth.adapter.action.DISCOVERY_FINISHED", bluetoothEventManager.new ScanningStateChangedHandler(false));
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler3 = new BluetoothEventManager.DeviceFoundHandler(z ? 1 : 0);
        deviceFoundHandler3.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.device.action.FOUND", deviceFoundHandler3);
        int i = 10;
        bluetoothEventManager.addHandler("android.bluetooth.device.action.NAME_CHANGED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i));
        bluetoothEventManager.addHandler("android.bluetooth.device.action.ALIAS_CHANGED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i));
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler4 = new BluetoothEventManager.DeviceFoundHandler(2);
        deviceFoundHandler4.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.device.action.BOND_STATE_CHANGED", deviceFoundHandler4);
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler5 = new BluetoothEventManager.DeviceFoundHandler(8);
        deviceFoundHandler5.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.device.action.CLASS_CHANGED", deviceFoundHandler5);
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler6 = new BluetoothEventManager.DeviceFoundHandler(11);
        deviceFoundHandler6.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.device.action.UUID", deviceFoundHandler6);
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler7 = new BluetoothEventManager.DeviceFoundHandler(7);
        deviceFoundHandler7.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.device.action.BATTERY_LEVEL_CHANGED", deviceFoundHandler7);
        int i2 = 4;
        bluetoothEventManager.addHandler("android.bluetooth.a2dp.profile.action.ACTIVE_DEVICE_CHANGED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i2));
        bluetoothEventManager.addHandler("android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i2));
        bluetoothEventManager.addHandler("android.bluetooth.hearingaid.profile.action.ACTIVE_DEVICE_CHANGED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i2));
        bluetoothEventManager.addHandler("android.bluetooth.action.LE_AUDIO_ACTIVE_DEVICE_CHANGED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i2));
        int i3 = 5;
        bluetoothEventManager.addHandler("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i3));
        bluetoothEventManager.addHandler("android.intent.action.PHONE_STATE", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i3));
        int i4 = 3;
        bluetoothEventManager.addHandler("android.bluetooth.device.action.ACL_CONNECTED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i4));
        bluetoothEventManager.addHandler("android.bluetooth.device.action.ACL_DISCONNECTED", new BluetoothEventManager.DeviceFoundHandler(bluetoothEventManager, i4));
        BluetoothEventManager.DeviceFoundHandler deviceFoundHandler8 = new BluetoothEventManager.DeviceFoundHandler(6);
        deviceFoundHandler8.this$0 = bluetoothEventManager;
        VarHandle.storeStoreFence();
        bluetoothEventManager.addHandler("android.bluetooth.action.AUTO_ON_STATE_CHANGED", deviceFoundHandler8);
        bluetoothEventManager.registerAdapterIntentReceiver();
        UserManager userManager = (UserManager) applicationContext.getSystemService(UserManager.class);
        if (userManager != null && userManager.isManagedProfile()) {
            z = true;
        }
        bluetoothEventManager.mIsWorkProfile = z;
        VarHandle.storeStoreFence();
        this.mEventManager = bluetoothEventManager;
        LocalBluetoothProfileManager localBluetoothProfileManager = new LocalBluetoothProfileManager();
        localBluetoothProfileManager.mProfileNameMap = new HashMap();
        localBluetoothProfileManager.mServiceListeners = new CopyOnWriteArrayList();
        localBluetoothProfileManager.mContext = applicationContext;
        localBluetoothProfileManager.mDeviceManager = cachedBluetoothDeviceManager;
        localBluetoothProfileManager.mEventManager = bluetoothEventManager;
        localBluetoothAdapter.mProfileManager = localBluetoothProfileManager;
        Log.d("LocalBluetoothProfileManager", "LocalBluetoothProfileManager construction complete");
        VarHandle.storeStoreFence();
        this.mProfileManager = localBluetoothProfileManager;
        localBluetoothProfileManager.updateLocalProfiles();
        bluetoothEventManager.readPairedDevices();
    }

    public static synchronized LocalBluetoothManager getInstance(Context context) {
        try {
            if (sInstance == null) {
                LocalBluetoothAdapter localBluetoothAdapter = LocalBluetoothAdapter.getInstance();
                if (localBluetoothAdapter == null) {
                    return null;
                }
                sInstance = new LocalBluetoothManager(localBluetoothAdapter, context, null, null);
            }
            return sInstance;
        } catch (Throwable th) {
            throw th;
        }
    }
}
