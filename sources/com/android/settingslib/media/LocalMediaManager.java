package com.android.settingslib.media;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import android.media.RoutingChangeInfo;
import android.media.session.MediaController;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import com.android.settingslib.bluetooth.A2dpProfile;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.CachedBluetoothDeviceManager;
import com.android.settingslib.bluetooth.HearingAidProfile;
import com.android.settingslib.bluetooth.LeAudioProfile;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalMediaManager implements BluetoothCallback {
    AudioManager mAudioManager;
    BluetoothAdapter mBluetoothAdapter;
    Handler mConnectSuggestedDeviceHandler;
    public final Context mContext;
    MediaDevice mCurrentConnectedDevice;
    DeviceAttributeChangeCallback mDeviceAttributeChangeCallback;
    List mDisconnectedMediaDevices;
    public final InfoMediaManager mInfoMediaManager;
    public long mLastSuggestionRequestTime;
    public final LocalBluetoothManager mLocalBluetoothManager;
    final MediaDeviceCallback mMediaDeviceCallback;
    List mMediaDevices;
    public MediaDevice mOnTransferBluetoothDevice;
    public final Collection mCallbacks = new CopyOnWriteArrayList();
    public final Object mMediaDevicesLock = new Object();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class DeviceAttributeChangeCallback implements CachedBluetoothDevice.Callback {
        public /* synthetic */ LocalMediaManager this$0;

        @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
        public final void onDeviceAttributesChanged() {
            LocalMediaManager localMediaManager = this.this$0;
            MediaDevice mediaDevice = localMediaManager.mOnTransferBluetoothDevice;
            if (mediaDevice != null && !((BluetoothMediaDevice) mediaDevice).mCachedDevice.isBusy() && !localMediaManager.mOnTransferBluetoothDevice.isConnected()) {
                InfoMediaManager infoMediaManager = localMediaManager.mInfoMediaManager;
                MediaDevice mediaDevice2 = localMediaManager.mOnTransferBluetoothDevice;
                infoMediaManager.getClass();
                if (mediaDevice2.mState != 3) {
                    mediaDevice2.mState = 3;
                }
                localMediaManager.mOnTransferBluetoothDevice = null;
                Iterator it = ((CopyOnWriteArrayList) localMediaManager.getCallbacks()).iterator();
                while (it.hasNext()) {
                    ((DeviceCallback) it.next()).onRequestFailed(0);
                }
            }
            Iterator it2 = ((CopyOnWriteArrayList) localMediaManager.getCallbacks()).iterator();
            while (it2.hasNext()) {
                ((DeviceCallback) it2.next()).onDeviceAttributesChanged();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaDeviceCallback {
        public /* synthetic */ LocalMediaManager this$0;

        public static boolean isMediaDevice(CachedBluetoothDevice cachedBluetoothDevice) {
            for (LocalBluetoothProfile localBluetoothProfile : cachedBluetoothDevice.getUiAccessibleProfiles()) {
                if ((localBluetoothProfile instanceof A2dpProfile) || (localBluetoothProfile instanceof HearingAidProfile) || (localBluetoothProfile instanceof LeAudioProfile)) {
                    return true;
                }
            }
            return false;
        }

        public final List buildDisconnectedBluetoothDevice() {
            LocalMediaManager localMediaManager = this.this$0;
            BluetoothAdapter bluetoothAdapter = localMediaManager.mBluetoothAdapter;
            if (bluetoothAdapter == null) {
                Log.w("LocalMediaManager", "buildDisconnectedBluetoothDevice() BluetoothAdapter is null");
                return new ArrayList();
            }
            List mostRecentlyConnectedDevices = bluetoothAdapter.getMostRecentlyConnectedDevices();
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = localMediaManager.mLocalBluetoothManager.mCachedDeviceManager;
            ArrayList arrayList = new ArrayList();
            Iterator it = mostRecentlyConnectedDevices.iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.findDevice((BluetoothDevice) it.next());
                if (cachedBluetoothDeviceFindDevice != null && cachedBluetoothDeviceFindDevice.mDevice.getBondState() == 12 && !cachedBluetoothDeviceFindDevice.isConnected() && isMediaDevice(cachedBluetoothDeviceFindDevice)) {
                    i2++;
                    arrayList.add(cachedBluetoothDeviceFindDevice);
                    if (i2 >= 5) {
                        break;
                    }
                }
            }
            Iterator it2 = localMediaManager.mDisconnectedMediaDevices.iterator();
            while (it2.hasNext()) {
                ((BluetoothMediaDevice) ((MediaDevice) it2.next())).mCachedDevice.unregisterCallback(localMediaManager.mDeviceAttributeChangeCallback);
            }
            localMediaManager.mDisconnectedMediaDevices.clear();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
                BluetoothMediaDevice bluetoothMediaDevice = new BluetoothMediaDevice(localMediaManager.mContext, cachedBluetoothDevice, null, null, null, false);
                if (!localMediaManager.mMediaDevices.contains(bluetoothMediaDevice)) {
                    ((CopyOnWriteArrayList) cachedBluetoothDevice.mCallbacks).add(localMediaManager.mDeviceAttributeChangeCallback);
                    cachedBluetoothDevice.registerMainDeviceBatteryMetadataListener();
                    localMediaManager.mDisconnectedMediaDevices.add(bluetoothMediaDevice);
                }
            }
            return new ArrayList(localMediaManager.mDisconnectedMediaDevices);
        }

        public final BluetoothMediaDevice getMutingExpectedDevice() {
            LocalMediaManager localMediaManager = this.this$0;
            if (localMediaManager.mBluetoothAdapter == null || localMediaManager.mAudioManager.getMutingExpectedDevice() == null) {
                return null;
            }
            List mostRecentlyConnectedDevices = localMediaManager.mBluetoothAdapter.getMostRecentlyConnectedDevices();
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = localMediaManager.mLocalBluetoothManager.mCachedDeviceManager;
            Iterator it = mostRecentlyConnectedDevices.iterator();
            while (it.hasNext()) {
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.findDevice((BluetoothDevice) it.next());
                if (cachedBluetoothDeviceFindDevice != null && cachedBluetoothDeviceFindDevice.mDevice.getBondState() == 12 && !cachedBluetoothDeviceFindDevice.isConnected() && isMediaDevice(cachedBluetoothDeviceFindDevice)) {
                    AudioDeviceAttributes mutingExpectedDevice = localMediaManager.mAudioManager.getMutingExpectedDevice();
                    if (mutingExpectedDevice != null ? cachedBluetoothDeviceFindDevice.mDevice.getAddress().equals(mutingExpectedDevice.getAddress()) : false) {
                        return new BluetoothMediaDevice(localMediaManager.mContext, cachedBluetoothDeviceFindDevice, null, null, null, true);
                    }
                }
            }
            return null;
        }
    }

    public LocalMediaManager(Context context, LocalBluetoothManager localBluetoothManager, InfoMediaManager infoMediaManager) {
        MediaDeviceCallback mediaDeviceCallback = new MediaDeviceCallback();
        mediaDeviceCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMediaDeviceCallback = mediaDeviceCallback;
        this.mMediaDevices = new CopyOnWriteArrayList();
        this.mDisconnectedMediaDevices = new CopyOnWriteArrayList();
        DeviceAttributeChangeCallback deviceAttributeChangeCallback = new DeviceAttributeChangeCallback();
        deviceAttributeChangeCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceAttributeChangeCallback = deviceAttributeChangeCallback;
        this.mLastSuggestionRequestTime = 0L;
        this.mContext = context;
        this.mLocalBluetoothManager = localBluetoothManager;
        this.mInfoMediaManager = infoMediaManager;
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
        this.mConnectSuggestedDeviceHandler = new Handler(context.getMainLooper());
    }

    public final boolean connectDevice(MediaDevice mediaDevice, RoutingChangeInfo routingChangeInfo) {
        MediaDevice mediaDeviceById = getMediaDeviceById(mediaDevice.getId());
        if (mediaDeviceById == null) {
            Log.w("LocalMediaManager", "connectDevice() connectDevice not in the list!");
            return false;
        }
        if (mediaDeviceById instanceof BluetoothMediaDevice) {
            CachedBluetoothDevice cachedBluetoothDevice = ((BluetoothMediaDevice) mediaDeviceById).mCachedDevice;
            if (!cachedBluetoothDevice.isConnected() && !cachedBluetoothDevice.isBusy()) {
                this.mOnTransferBluetoothDevice = mediaDevice;
                this.mInfoMediaManager.getClass();
                if (mediaDeviceById.mState != 1) {
                    mediaDeviceById.mState = 1;
                }
                cachedBluetoothDevice.connect$1();
                return true;
            }
        }
        if (mediaDeviceById.equals(this.mCurrentConnectedDevice)) {
            Log.d("LocalMediaManager", "connectDevice() this device is already connected! : " + mediaDeviceById.getName());
            return false;
        }
        this.mInfoMediaManager.getClass();
        if (mediaDeviceById.mState != 1) {
            mediaDeviceById.mState = 1;
        }
        InfoMediaManager infoMediaManager = this.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.i("InfoMediaManager", "connectToDevice(), device = " + mediaDeviceById.getName() + "/" + mediaDeviceById.getId());
        if (mediaDeviceById.mRouteInfo == null) {
            Log.w("InfoMediaManager", "Unable to connect. RouteInfo is empty");
            return true;
        }
        mediaDeviceById.mConnectedRecord++;
        ConnectionRecordManager connectionRecordManager = ConnectionRecordManager.getInstance();
        Context context = mediaDeviceById.mContext;
        String id = mediaDeviceById.getId();
        int i = mediaDeviceById.mConnectedRecord;
        synchronized (connectionRecordManager) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("seamless_transfer_record", 0).edit();
            connectionRecordManager.mLastSelectedDevice = id;
            editorEdit.putInt(id, i);
            editorEdit.putString("last_selected_device", connectionRecordManager.mLastSelectedDevice);
            editorEdit.apply();
        }
        infoMediaManager.transferToRoute(mediaDeviceById.mRouteInfo, routingChangeInfo);
        return true;
    }

    public final Collection getCallbacks() {
        return new CopyOnWriteArrayList(this.mCallbacks);
    }

    public final MediaDevice getCurrentConnectedDevice() {
        return this.mCurrentConnectedDevice;
    }

    public final MediaDevice getMediaDeviceById(String str) {
        synchronized (this.mMediaDevicesLock) {
            try {
                for (MediaDevice mediaDevice : this.mMediaDevices) {
                    if (TextUtils.equals(mediaDevice.getId(), str)) {
                        return mediaDevice;
                    }
                }
                Log.i("LocalMediaManager", "getMediaDeviceById() failed to find device with id: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isActiveDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        boolean zContains;
        LeAudioProfile leAudioProfile;
        HearingAidProfile hearingAidProfile;
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        LocalBluetoothProfileManager localBluetoothProfileManager = localBluetoothManager.mProfileManager;
        LocalBluetoothProfileManager localBluetoothProfileManager2 = localBluetoothManager.mProfileManager;
        A2dpProfile a2dpProfile = localBluetoothProfileManager.mA2dpProfile;
        boolean zEquals = a2dpProfile != null ? cachedBluetoothDevice.mDevice.equals(a2dpProfile.getActiveDevice()) : false;
        if (zEquals || (hearingAidProfile = localBluetoothProfileManager2.mHearingAidProfile) == null) {
            zContains = false;
        } else {
            BluetoothAdapter bluetoothAdapter = hearingAidProfile.mBluetoothAdapter;
            zContains = (bluetoothAdapter == null ? new ArrayList() : bluetoothAdapter.getActiveDevices(21)).contains(cachedBluetoothDevice.mDevice);
        }
        return zEquals || zContains || ((zEquals || zContains || (leAudioProfile = localBluetoothProfileManager2.mLeAudioProfile) == null) ? false : leAudioProfile.getActiveDevices().contains(cachedBluetoothDevice.mDevice));
    }

    public final void registerCallback(DeviceCallback deviceCallback) {
        boolean zIsEmpty;
        Handler handler;
        boolean zIsEmpty2 = ((CopyOnWriteArrayList) this.mCallbacks).isEmpty();
        if (((CopyOnWriteArrayList) this.mCallbacks).contains(deviceCallback)) {
            return;
        }
        ((CopyOnWriteArrayList) this.mCallbacks).add(deviceCallback);
        if (zIsEmpty2) {
            InfoMediaManager infoMediaManager = this.mInfoMediaManager;
            MediaDeviceCallback mediaDeviceCallback = this.mMediaDeviceCallback;
            synchronized (infoMediaManager.mLock) {
                try {
                    zIsEmpty = infoMediaManager.mCallbacks.isEmpty();
                    infoMediaManager.mCallbacks.add(mediaDeviceCallback);
                    if (zIsEmpty) {
                        infoMediaManager.mMediaDevices.clear();
                        HandlerThread handlerThread = new HandlerThread("callbackHandlerThread");
                        infoMediaManager.mCallbackHandlerThread = handlerThread;
                        handlerThread.start();
                        handler = new Handler(infoMediaManager.mCallbackHandlerThread.getLooper());
                    } else {
                        handler = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zIsEmpty) {
                Objects.requireNonNull(handler);
                ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
                concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handler;
                VarHandle.storeStoreFence();
                infoMediaManager.registerRouter(concurrencyHelpers$$ExternalSyntheticLambda0);
                MediaController mediaController = infoMediaManager.mMediaController;
                if (mediaController != null) {
                    mediaController.registerCallback(infoMediaManager.mMediaControllerCallback, handler);
                }
                infoMediaManager.refreshDevices();
            }
        }
    }

    public final void stopScan() {
        InfoMediaManager infoMediaManager = this.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.i("InfoMediaManager", "stopScan()");
        infoMediaManager.stopScanOnRouter();
    }

    public final void unregisterCallback(DeviceCallback deviceCallback) {
        boolean zIsEmpty;
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        if (((CopyOnWriteArrayList) this.mCallbacks).remove(deviceCallback) && ((CopyOnWriteArrayList) this.mCallbacks).isEmpty()) {
            InfoMediaManager infoMediaManager = this.mInfoMediaManager;
            MediaDeviceCallback mediaDeviceCallback = this.mMediaDeviceCallback;
            synchronized (infoMediaManager.mLock) {
                try {
                    infoMediaManager.mCallbacks.remove(mediaDeviceCallback);
                    zIsEmpty = infoMediaManager.mCallbacks.isEmpty();
                    handlerThread = null;
                    if (zIsEmpty && (handlerThread2 = infoMediaManager.mCallbackHandlerThread) != null) {
                        infoMediaManager.mCallbackHandlerThread = null;
                        handlerThread = handlerThread2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zIsEmpty) {
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
                MediaController mediaController = infoMediaManager.mMediaController;
                if (mediaController != null) {
                    mediaController.unregisterCallback(infoMediaManager.mMediaControllerCallback);
                }
                infoMediaManager.unregisterRouter();
            }
            Iterator it = this.mDisconnectedMediaDevices.iterator();
            while (it.hasNext()) {
                ((BluetoothMediaDevice) ((MediaDevice) it.next())).mCachedDevice.unregisterCallback(this.mDeviceAttributeChangeCallback);
            }
        }
    }

    public MediaDevice updateCurrentConnectedDevice() {
        synchronized (this.mMediaDevicesLock) {
            try {
                MediaDevice mediaDevice = null;
                for (MediaDevice mediaDevice2 : this.mMediaDevices) {
                    if (mediaDevice2 instanceof BluetoothMediaDevice) {
                        if (isActiveDevice(((BluetoothMediaDevice) mediaDevice2).mCachedDevice) && mediaDevice2.isConnected()) {
                            return mediaDevice2;
                        }
                    } else if (mediaDevice2 instanceof PhoneMediaDevice) {
                        mediaDevice = mediaDevice2;
                    }
                }
                return mediaDevice;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DeviceCallback {
        void onDeviceListUpdate(List list);

        default void onAboutToConnectDeviceRemoved() {
        }

        default void onDeviceAttributesChanged() {
        }

        default void onDeviceSuggestionsUpdated(List list) {
        }

        default void onRequestFailed(int i) {
        }

        default void onSelectedDeviceStateChanged(MediaDevice mediaDevice) {
        }

        default void onAboutToConnectDeviceAdded(String str, String str2, Drawable drawable) {
        }
    }
}
