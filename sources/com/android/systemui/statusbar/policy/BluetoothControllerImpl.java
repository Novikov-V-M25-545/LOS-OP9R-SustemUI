package com.android.systemui.statusbar.policy;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.UserManager;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.systemui.Dumpable;
import com.android.systemui.bluetooth.BluetoothLogger;
import com.android.systemui.bluetooth.BluetoothLogger$$ExternalSyntheticLambda0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BluetoothControllerImpl implements BluetoothCallback, CachedBluetoothDevice.Callback, LocalBluetoothProfileManager.ServiceListener, CallbackController, Dumpable {
    public final BluetoothAdapter mAdapter;
    public boolean mAudioProfileOnly;
    public final Executor mBackgroundExecutor;
    public int mBatteryLevel;
    public final BluetoothRepositoryImpl mBluetoothRepository;
    public final List mConnectedDevices = new ArrayList();
    public int mConnectionState = 0;
    public final int mCurrentUser;
    public boolean mEnabled;
    public final H mHandler;
    public boolean mIsActive;
    public final LocalBluetoothManager mLocalBluetoothManager;
    public final BluetoothLogger mLogger;
    public int mState;
    public final UserManager mUserManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {
        public final ArrayList mCallbacks;

        public H(Looper looper) {
            super(looper);
            this.mCallbacks = new ArrayList();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            int i2 = 0;
            if (i == 1) {
                ArrayList arrayList = this.mCallbacks;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((BluetoothController$Callback) obj).onBluetoothDevicesChanged();
                }
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    this.mCallbacks.add((BluetoothController$Callback) message.obj);
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    this.mCallbacks.remove((BluetoothController$Callback) message.obj);
                    return;
                }
            }
            ArrayList arrayList2 = this.mCallbacks;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((BluetoothController$Callback) obj2).onBluetoothStateChange();
            }
        }
    }

    public BluetoothControllerImpl(Context context, UserTracker userTracker, DumpManager dumpManager, BluetoothLogger bluetoothLogger, BluetoothRepositoryImpl bluetoothRepositoryImpl, Executor executor, Looper looper, LocalBluetoothManager localBluetoothManager, BluetoothAdapter bluetoothAdapter) {
        int i;
        this.mLogger = bluetoothLogger;
        this.mBluetoothRepository = bluetoothRepositoryImpl;
        this.mLocalBluetoothManager = localBluetoothManager;
        this.mHandler = new H(looper);
        this.mBackgroundExecutor = executor;
        if (localBluetoothManager != null) {
            localBluetoothManager.mEventManager.registerCallback(this);
            ((CopyOnWriteArrayList) localBluetoothManager.mProfileManager.mServiceListeners).add(this);
            LocalBluetoothAdapter localBluetoothAdapter = localBluetoothManager.mLocalAdapter;
            synchronized (localBluetoothAdapter) {
                if (localBluetoothAdapter.mAdapter.getState() != localBluetoothAdapter.mState) {
                    localBluetoothAdapter.setBluetoothStateInt(localBluetoothAdapter.mAdapter.getState());
                }
                i = localBluetoothAdapter.mState;
            }
            onBluetoothStateChanged(i);
        }
        this.mUserManager = (UserManager) context.getSystemService("user");
        this.mCurrentUser = ((UserTrackerImpl) userTracker).getUserId();
        dumpManager.registerDumpable("BluetoothController", this);
        this.mAdapter = bluetoothAdapter;
    }

    public static String connectionStateToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "UNKNOWN(", ")") : "DISCONNECTING" : "CONNECTED" : "CONNECTING" : "DISCONNECTED";
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        H h = this.mHandler;
        h.obtainMessage(3, (BluetoothController$Callback) obj).sendToTarget();
        h.sendEmptyMessage(2);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ArrayList arrayList;
        printWriter.println("BluetoothController state:");
        printWriter.print("  mLocalBluetoothManager=");
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        printWriter.println(localBluetoothManager);
        if (localBluetoothManager == null) {
            return;
        }
        printWriter.print("  mEnabled=");
        printWriter.println(this.mEnabled);
        printWriter.print("  mConnectionState=");
        printWriter.println(connectionStateToString(this.mConnectionState));
        printWriter.print("  mAudioProfileOnly=");
        printWriter.println(this.mAudioProfileOnly);
        printWriter.print("  mBatteryLevel=");
        printWriter.println(this.mBatteryLevel);
        printWriter.print("  mIsActive=");
        printWriter.println(this.mIsActive);
        printWriter.print("  mConnectedDevices=");
        synchronized (this.mConnectedDevices) {
            arrayList = new ArrayList(this.mConnectedDevices);
        }
        printWriter.println(arrayList);
        printWriter.print("  mCallbacks.size=");
        printWriter.println(this.mHandler.mCallbacks.size());
    }

    public final String getConnectedDeviceName() {
        CachedBluetoothDevice cachedBluetoothDevice;
        synchronized (this.mConnectedDevices) {
            try {
                cachedBluetoothDevice = ((ArrayList) this.mConnectedDevices).size() == 1 ? (CachedBluetoothDevice) ((ArrayList) this.mConnectedDevices).get(0) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cachedBluetoothDevice != null) {
            return cachedBluetoothDevice.getName();
        }
        return null;
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAclConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        String address = cachedBluetoothDevice.mDevice.getAddress();
        String strConnectionStateToString = connectionStateToString(i);
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = address;
        logMessageImpl.str2 = strConnectionStateToString;
        logBuffer.commit(logMessageObtain);
        updateConnected();
        this.mHandler.sendEmptyMessage(2);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        String address = cachedBluetoothDevice == null ? null : cachedBluetoothDevice.mDevice.getAddress();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = address;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        boolean z = false;
        for (CachedBluetoothDevice cachedBluetoothDevice2 : localBluetoothManager != null ? localBluetoothManager.mCachedDeviceManager.getCachedDevicesCopy() : Collections.EMPTY_LIST) {
            boolean z2 = true;
            if (!cachedBluetoothDevice2.isActiveDevice(1) && !cachedBluetoothDevice2.isActiveDevice(2) && !cachedBluetoothDevice2.isActiveDevice(21) && !cachedBluetoothDevice2.isActiveDevice(22)) {
                z2 = false;
            }
            z |= z2;
        }
        boolean z3 = this.mIsActive;
        H h = this.mHandler;
        if (z3 != z) {
            this.mIsActive = z;
            h.sendEmptyMessage(2);
        }
        h.sendEmptyMessage(2);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onBluetoothStateChanged(int i) {
        String strNameForState = BluetoothAdapter.nameForState(i);
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(1), null);
        ((LogMessageImpl) logMessageObtain).str1 = strNameForState;
        logBuffer.commit(logMessageObtain);
        this.mEnabled = i == 12 || i == 11;
        this.mState = i;
        updateConnected();
        this.mHandler.sendEmptyMessage(2);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        String address = cachedBluetoothDevice == null ? null : cachedBluetoothDevice.mDevice.getAddress();
        String strConnectionStateToString = connectionStateToString(i);
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(5), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = address;
        logMessageImpl.str2 = strConnectionStateToString;
        logBuffer.commit(logMessageObtain);
        updateConnected();
        this.mHandler.sendEmptyMessage(2);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onDeviceAdded(CachedBluetoothDevice cachedBluetoothDevice) {
        String address = cachedBluetoothDevice.mDevice.getAddress();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = address;
        logBuffer.commit(logMessageObtain);
        ((CopyOnWriteArrayList) cachedBluetoothDevice.mCallbacks).add(this);
        cachedBluetoothDevice.registerMainDeviceBatteryMetadataListener();
        updateConnected();
        this.mHandler.sendEmptyMessage(1);
    }

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        LogBuffer logBuffer = this.mLogger.logBuffer;
        logBuffer.commit(logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(4), null));
        updateConnected();
        this.mHandler.sendEmptyMessage(1);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onDeviceBondStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        String address = cachedBluetoothDevice.mDevice.getAddress();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(7), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = address;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        updateConnected();
        this.mHandler.sendEmptyMessage(1);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onDeviceDeleted(CachedBluetoothDevice cachedBluetoothDevice) {
        String address = cachedBluetoothDevice.mDevice.getAddress();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(3), null);
        ((LogMessageImpl) logMessageObtain).str1 = address;
        logBuffer.commit(logMessageObtain);
        updateConnected();
        this.mHandler.sendEmptyMessage(1);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        String address = cachedBluetoothDevice.mDevice.getAddress();
        String strConnectionStateToString = connectionStateToString(i);
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothLog", LogLevel.DEBUG, new BluetoothLogger$$ExternalSyntheticLambda0(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = address;
        logMessageImpl.str2 = strConnectionStateToString;
        logMessageImpl.int1 = i2;
        logBuffer.commit(logMessageObtain);
        updateConnected();
        this.mHandler.sendEmptyMessage(2);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceConnected() {
        updateConnected();
        this.mHandler.sendEmptyMessage(1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mHandler.obtainMessage(4, (BluetoothController$Callback) obj).sendToTarget();
    }

    public final void updateConnected() {
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        Collection cachedDevicesCopy = localBluetoothManager != null ? localBluetoothManager.mCachedDeviceManager.getCachedDevicesCopy() : Collections.EMPTY_LIST;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0();
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBluetoothRepository.fetchConnectionStatusInBackground(cachedDevicesCopy, bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceDisconnected() {
    }
}
