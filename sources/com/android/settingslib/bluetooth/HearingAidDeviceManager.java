package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHapClient;
import android.bluetooth.BluetoothHearingAid;
import android.bluetooth.BluetoothLeAudio;
import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceAttributes;
import android.media.AudioDeviceInfo;
import android.media.audiopolicy.AudioProductStrategy;
import android.provider.Settings;
import android.util.FeatureFlagUtils;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager$$ExternalSyntheticLambda1;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class HearingAidDeviceManager {
    public static final Map mConnectionStatusListeners = new ConcurrentHashMap();
    public LocalBluetoothManager mBtManager;
    public List mCachedDevices;
    public ContentResolver mContentResolver;
    public Context mContext;
    public int mDevicesConnectionStatus = -1;
    public boolean mInitialDevicesConnectionStatusUpdate = false;
    public HearingAidAudioRoutingHelper mRoutingHelper;

    public HearingAidDeviceManager(Context context, LocalBluetoothManager localBluetoothManager, List list, HearingAidAudioRoutingHelper hearingAidAudioRoutingHelper) {
        this.mContext = context;
        this.mContentResolver = context.getContentResolver();
        this.mBtManager = localBluetoothManager;
        this.mCachedDevices = list;
        this.mRoutingHelper = hearingAidAudioRoutingHelper;
    }

    public final void clearLocalDataIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        MoreExecutors.ListeningDecorator listeningDecorator;
        Context context = this.mContext;
        BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
        HearingDeviceLocalDataManager hearingDeviceLocalDataManager = new HearingDeviceLocalDataManager(context);
        hearingDeviceLocalDataManager.getLocalDataFromSettings();
        if (bluetoothDevice != null) {
            synchronized (HearingDeviceLocalDataManager.sLock) {
                try {
                    hearingDeviceLocalDataManager.mAddrToDataMap.remove(bluetoothDevice.getAnonymizedAddress());
                    if (hearingDeviceLocalDataManager.mListener != null && (listeningDecorator = hearingDeviceLocalDataManager.mListenerExecutor) != null) {
                        HearingDeviceLocalDataManager$$ExternalSyntheticLambda1 hearingDeviceLocalDataManager$$ExternalSyntheticLambda1 = new HearingDeviceLocalDataManager$$ExternalSyntheticLambda1();
                        hearingDeviceLocalDataManager$$ExternalSyntheticLambda1.f$0 = hearingDeviceLocalDataManager;
                        VarHandle.storeStoreFence();
                        listeningDecorator.execute(hearingDeviceLocalDataManager$$ExternalSyntheticLambda1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        hearingDeviceLocalDataManager.putAmbientVolumeSettings();
    }

    public final CachedBluetoothDevice findMainDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDevice2;
        List<CachedBluetoothDevice> list = this.mCachedDevices;
        if (list == null) {
            return null;
        }
        loop0: for (CachedBluetoothDevice cachedBluetoothDevice3 : list) {
            if (cachedBluetoothDevice3.mGroupId != -1) {
                for (CachedBluetoothDevice cachedBluetoothDevice4 : (HashSet) cachedBluetoothDevice3.mMemberDevices) {
                    if (cachedBluetoothDevice4 != null && cachedBluetoothDevice4.equals(cachedBluetoothDevice)) {
                        break loop0;
                    }
                }
                if (cachedBluetoothDevice3.getHiSyncId() != 0 || (cachedBluetoothDevice2 = cachedBluetoothDevice3.mSubDevice) == null || !cachedBluetoothDevice2.equals(cachedBluetoothDevice)) {
                }
            } else if (cachedBluetoothDevice3.getHiSyncId() != 0) {
            }
            return cachedBluetoothDevice3;
        }
        return null;
    }

    public final HearingAidInfo generateHearingAidInfo(CachedBluetoothDevice cachedBluetoothDevice) {
        int deviceSide;
        int deviceMode;
        LocalBluetoothProfileManager localBluetoothProfileManager = this.mBtManager.mProfileManager;
        HearingAidProfile hearingAidProfile = localBluetoothProfileManager.mHearingAidProfile;
        if (hearingAidProfile == null) {
            Log.w("HearingAidDeviceManager", "HearingAidProfile is not supported on this device");
        } else {
            BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
            BluetoothHearingAid bluetoothHearingAid = hearingAidProfile.mService;
            long hiSyncId = (bluetoothHearingAid == null || bluetoothDevice == null) ? 0L : bluetoothHearingAid.getHiSyncId(bluetoothDevice);
            if (hiSyncId != 0) {
                BluetoothDevice bluetoothDevice2 = cachedBluetoothDevice.mDevice;
                BluetoothHearingAid bluetoothHearingAid2 = hearingAidProfile.mService;
                if (bluetoothHearingAid2 == null) {
                    Log.w("HearingAidProfile", "Proxy not attached to HearingAidService");
                    deviceSide = -1;
                } else {
                    deviceSide = bluetoothHearingAid2.getDeviceSide(bluetoothDevice2);
                }
                int i = HearingAidInfo.ASHA_DEVICE_SIDE_TO_INTERNAL_SIDE_MAPPING.get(deviceSide, -1);
                BluetoothDevice bluetoothDevice3 = cachedBluetoothDevice.mDevice;
                BluetoothHearingAid bluetoothHearingAid3 = hearingAidProfile.mService;
                if (bluetoothHearingAid3 == null) {
                    Log.w("HearingAidProfile", "Proxy not attached to HearingAidService");
                    deviceMode = -1;
                } else {
                    deviceMode = bluetoothHearingAid3.getDeviceMode(bluetoothDevice3);
                }
                int i2 = HearingAidInfo.ASHA_DEVICE_MODE_TO_INTERNAL_MODE_MAPPING.get(deviceMode, -1);
                HearingAidInfo hearingAidInfo = new HearingAidInfo();
                hearingAidInfo.mSide = i;
                hearingAidInfo.mMode = i2;
                hearingAidInfo.mHiSyncId = hiSyncId;
                VarHandle.storeStoreFence();
                Log.d("HearingAidDeviceManager", "generateHearingAidInfo, " + cachedBluetoothDevice + ", info=" + hearingAidInfo);
                return hearingAidInfo;
            }
        }
        HapClientProfile hapClientProfile = localBluetoothProfileManager.mHapClientProfile;
        LeAudioProfile leAudioProfile = localBluetoothProfileManager.mLeAudioProfile;
        if (hapClientProfile == null || leAudioProfile == null) {
            Log.w("HearingAidDeviceManager", "HapClientProfile or LeAudioProfile is not supported on this device");
            return null;
        }
        int i3 = 0;
        if (!cachedBluetoothDevice.getProfiles().stream().anyMatch(new HearingAidDeviceManager$$ExternalSyntheticLambda0(i3))) {
            return null;
        }
        BluetoothDevice bluetoothDevice4 = cachedBluetoothDevice.mDevice;
        BluetoothLeAudio bluetoothLeAudio = leAudioProfile.mService;
        int audioLocation = (bluetoothLeAudio == null || bluetoothDevice4 == null) ? 0 : bluetoothLeAudio.getAudioLocation(bluetoothDevice4);
        BluetoothDevice bluetoothDevice5 = cachedBluetoothDevice.mDevice;
        BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
        int hearingAidType = bluetoothHapClient == null ? -1 : bluetoothHapClient.getHearingAidType(bluetoothDevice5);
        if (hearingAidType == -1) {
            return null;
        }
        SparseIntArray sparseIntArray = HearingAidInfo.ASHA_DEVICE_SIDE_TO_INTERNAL_SIDE_MAPPING;
        if (audioLocation == 0) {
            i3 = 3;
        } else {
            boolean z = (88413265 & audioLocation) != 0;
            boolean z2 = (audioLocation & 176826530) != 0;
            if (z && z2) {
                i3 = 2;
            } else if (!z) {
                i3 = z2 ? 1 : -1;
            }
        }
        int i4 = HearingAidInfo.HAP_DEVICE_TYPE_TO_INTERNAL_MODE_MAPPING.get(hearingAidType, -1);
        HearingAidInfo hearingAidInfo2 = new HearingAidInfo();
        hearingAidInfo2.mSide = i3;
        hearingAidInfo2.mMode = i4;
        hearingAidInfo2.mHiSyncId = 0L;
        VarHandle.storeStoreFence();
        Log.d("HearingAidDeviceManager", "generateHearingAidInfo, " + cachedBluetoothDevice + ", info=" + hearingAidInfo2);
        return hearingAidInfo2;
    }

    public final synchronized void notifyDevicesConnectionStatusChanged() {
        int i = this.mDevicesConnectionStatus;
        updateDevicesConnectionStatus();
        int i2 = this.mDevicesConnectionStatus;
        if (i2 != i) {
            Map map = mConnectionStatusListeners;
            HearingAidDeviceManager$$ExternalSyntheticLambda5 hearingAidDeviceManager$$ExternalSyntheticLambda5 = new HearingAidDeviceManager$$ExternalSyntheticLambda5();
            hearingAidDeviceManager$$ExternalSyntheticLambda5.f$0 = i2;
            VarHandle.storeStoreFence();
            ((ConcurrentHashMap) map).forEach(hearingAidDeviceManager$$ExternalSyntheticLambda5);
        }
    }

    public final void onActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice) {
        HearingAidAudioRoutingHelper hearingAidAudioRoutingHelper = this.mRoutingHelper;
        if (FeatureFlagUtils.isEnabled(this.mContext, "settings_audio_routing")) {
            AudioDeviceAttributes audioDeviceAttributes = null;
            if (cachedBluetoothDevice.isConnectedHearingAidDevice() && (cachedBluetoothDevice.isActiveDevice(21) || cachedBluetoothDevice.isActiveDevice(22))) {
                hearingAidAudioRoutingHelper.getClass();
                if (cachedBluetoothDevice.isHearingDevice()) {
                    AudioDeviceInfo[] devices = hearingAidAudioRoutingHelper.mAudioManager.getDevices(2);
                    int length = devices.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        AudioDeviceInfo audioDeviceInfo = devices[i];
                        if ((audioDeviceInfo.getType() == 23 || audioDeviceInfo.getType() == 26) && HearingAidAudioRoutingHelper.matchAddress(cachedBluetoothDevice, audioDeviceInfo)) {
                            audioDeviceAttributes = new AudioDeviceAttributes(audioDeviceInfo);
                            break;
                        }
                        i++;
                    }
                }
                if (audioDeviceAttributes == null) {
                    Log.w("HearingAidDeviceManager", "Can not find expected AudioDeviceAttributes for hearing device: " + cachedBluetoothDevice.mDevice.getAnonymizedAddress());
                } else {
                    int i2 = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_call_routing", 0);
                    int i3 = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_media_routing", 0);
                    int i4 = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_ringtone_routing", 0);
                    int i5 = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_notification_routing", 0);
                    setPreferredDeviceRoutingStrategies(i2, audioDeviceAttributes, HearingAidAudioRoutingConstants.CALL_ROUTING_ATTRIBUTES);
                    setPreferredDeviceRoutingStrategies(i3, audioDeviceAttributes, HearingAidAudioRoutingConstants.MEDIA_ROUTING_ATTRIBUTES);
                    setPreferredDeviceRoutingStrategies(i4, audioDeviceAttributes, HearingAidAudioRoutingConstants.RINGTONE_ROUTING_ATTRIBUTES);
                    setPreferredDeviceRoutingStrategies(i5, audioDeviceAttributes, HearingAidAudioRoutingConstants.NOTIFICATION_ROUTING_ATTRIBUTES);
                }
            } else {
                setPreferredDeviceRoutingStrategies(0, null, HearingAidAudioRoutingConstants.CALL_ROUTING_ATTRIBUTES);
                setPreferredDeviceRoutingStrategies(0, null, HearingAidAudioRoutingConstants.MEDIA_ROUTING_ATTRIBUTES);
                setPreferredDeviceRoutingStrategies(0, null, HearingAidAudioRoutingConstants.RINGTONE_ROUTING_ATTRIBUTES);
                setPreferredDeviceRoutingStrategies(0, null, HearingAidAudioRoutingConstants.NOTIFICATION_ROUTING_ATTRIBUTES);
            }
        }
        if (cachedBluetoothDevice.isConnectedHearingAidDevice() && (cachedBluetoothDevice.isActiveDevice(21) || cachedBluetoothDevice.isActiveDevice(22))) {
            if (hearingAidAudioRoutingHelper.setPreferredInputDeviceForCalls(cachedBluetoothDevice, cachedBluetoothDevice.mDevice.isMicrophonePreferredForCalls() ? 0 : 2)) {
                return;
            }
            Log.d("HearingAidDeviceManager", "Fail to configure setPreferredInputDeviceForCalls");
        } else {
            if (hearingAidAudioRoutingHelper.mAudioManager.clearPreferredDevicesForCapturePreset(7)) {
                return;
            }
            Log.d("HearingAidDeviceManager", "Fail to configure clearMicrophoneForCalls");
        }
    }

    public void onHiSyncIdChanged(long j) {
        CachedBluetoothDevice cachedBluetoothDevice;
        int size = this.mCachedDevices.size() - 1;
        int i = -1;
        while (size >= 0) {
            CachedBluetoothDevice cachedBluetoothDevice2 = (CachedBluetoothDevice) this.mCachedDevices.get(size);
            if (cachedBluetoothDevice2.getHiSyncId() == j) {
                if (cachedBluetoothDevice2.getProfiles().stream().anyMatch(new HearingAidDeviceManager$$ExternalSyntheticLambda0(1))) {
                    Log.w("HearingAidDeviceManager", "Skip ASHA grouping since this device supports CSIP");
                } else {
                    if (i != -1) {
                        if (cachedBluetoothDevice2.isConnected()) {
                            cachedBluetoothDevice = (CachedBluetoothDevice) this.mCachedDevices.get(i);
                            size = i;
                        } else {
                            cachedBluetoothDevice2 = (CachedBluetoothDevice) this.mCachedDevices.get(i);
                            cachedBluetoothDevice = cachedBluetoothDevice2;
                        }
                        cachedBluetoothDevice2.mSubDevice = cachedBluetoothDevice;
                        this.mCachedDevices.remove(size);
                        Log.d("HearingAidDeviceManager", "onHiSyncIdChanged: removed from UI device =" + cachedBluetoothDevice + ", with hiSyncId=" + j);
                        this.mBtManager.mEventManager.dispatchDeviceRemoved(cachedBluetoothDevice);
                        return;
                    }
                    i = size;
                }
            }
            size--;
        }
    }

    public final boolean onProfileConnectionStateChangedIfProcessed(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        if (i != 0) {
            if (i != 2) {
                return false;
            }
            onHiSyncIdChanged(cachedBluetoothDevice.getHiSyncId());
            CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice = findMainDevice(cachedBluetoothDevice);
            if (cachedBluetoothDeviceFindMainDevice == null) {
                return false;
            }
            if (cachedBluetoothDeviceFindMainDevice.isConnected()) {
                cachedBluetoothDeviceFindMainDevice.refresh();
                return true;
            }
            switchDeviceContent(cachedBluetoothDeviceFindMainDevice, cachedBluetoothDevice);
            return true;
        }
        if (cachedBluetoothDevice.mUnpairing) {
            return true;
        }
        CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice2 = findMainDevice(cachedBluetoothDevice);
        if (cachedBluetoothDeviceFindMainDevice2 != null) {
            cachedBluetoothDeviceFindMainDevice2.refresh();
            return true;
        }
        CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice.mSubDevice;
        CachedBluetoothDevice cachedBluetoothDevice3 = (cachedBluetoothDevice2 == null || !cachedBluetoothDevice2.isConnected()) ? (CachedBluetoothDevice) cachedBluetoothDevice.mMemberDevices.stream().filter(new HearingAidDeviceManager$$ExternalSyntheticLambda0(5)).findAny().orElse(null) : cachedBluetoothDevice.mSubDevice;
        if (cachedBluetoothDevice3 == null) {
            return false;
        }
        switchDeviceContent(cachedBluetoothDevice, cachedBluetoothDevice3);
        return true;
    }

    public final void setPreferredDeviceRoutingStrategies(int i, AudioDeviceAttributes audioDeviceAttributes, int[] iArr) {
        boolean zRemovePreferredDeviceForStrategies;
        HearingAidAudioRoutingHelper hearingAidAudioRoutingHelper = this.mRoutingHelper;
        hearingAidAudioRoutingHelper.getClass();
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            arrayList.add(new AudioAttributes.Builder().setUsage(i2).build());
        }
        List<AudioProductStrategy> audioProductStrategies = hearingAidAudioRoutingHelper.getAudioProductStrategies();
        ArrayList arrayList2 = new ArrayList();
        for (AudioProductStrategy audioProductStrategy : audioProductStrategies) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (audioProductStrategy.supportsAudioAttributes((AudioAttributes) obj)) {
                    arrayList2.add(audioProductStrategy);
                }
            }
        }
        List list = (List) arrayList2.stream().distinct().collect(Collectors.toList());
        if (i != 0) {
            boolean preferredDeviceForStrategy = true;
            if (i == 1) {
                boolean zRemovePreferredDeviceForStrategies2 = hearingAidAudioRoutingHelper.removePreferredDeviceForStrategies(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    preferredDeviceForStrategy &= hearingAidAudioRoutingHelper.mAudioManager.setPreferredDeviceForStrategy((AudioProductStrategy) it.next(), audioDeviceAttributes);
                }
                zRemovePreferredDeviceForStrategies = zRemovePreferredDeviceForStrategies2 & preferredDeviceForStrategy;
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unexpected routingValue: "));
                }
                boolean zRemovePreferredDeviceForStrategies3 = hearingAidAudioRoutingHelper.removePreferredDeviceForStrategies(list);
                AudioDeviceAttributes audioDeviceAttributes2 = HearingAidAudioRoutingConstants.BUILTIN_SPEAKER;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    preferredDeviceForStrategy &= hearingAidAudioRoutingHelper.mAudioManager.setPreferredDeviceForStrategy((AudioProductStrategy) it2.next(), audioDeviceAttributes2);
                }
                zRemovePreferredDeviceForStrategies = zRemovePreferredDeviceForStrategies3 & preferredDeviceForStrategy;
            }
        } else {
            zRemovePreferredDeviceForStrategies = hearingAidAudioRoutingHelper.removePreferredDeviceForStrategies(list);
        }
        if (zRemovePreferredDeviceForStrategies) {
            return;
        }
        Log.w("HearingAidDeviceManager", "routingStrategies: " + list.toString() + "routingValue: " + i + " fail to configure AudioProductStrategy");
    }

    public final boolean setSubDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDevice2;
        long hiSyncId = cachedBluetoothDevice.getHiSyncId();
        if (hiSyncId != 0) {
            if (cachedBluetoothDevice.getProfiles().stream().anyMatch(new HearingAidDeviceManager$$ExternalSyntheticLambda0(2))) {
                Log.w("HearingAidDeviceManager", "Skip ASHA grouping since this device supports CSIP");
                return false;
            }
            int size = this.mCachedDevices.size() - 1;
            while (true) {
                if (size < 0) {
                    cachedBluetoothDevice2 = null;
                    break;
                }
                cachedBluetoothDevice2 = (CachedBluetoothDevice) this.mCachedDevices.get(size);
                if (cachedBluetoothDevice2.getHiSyncId() == hiSyncId) {
                    break;
                }
                size--;
            }
            if (cachedBluetoothDevice2 != null) {
                cachedBluetoothDevice2.mSubDevice = cachedBluetoothDevice;
                cachedBluetoothDevice.setName(cachedBluetoothDevice2.getName());
                return true;
            }
        }
        return false;
    }

    public final void switchDeviceContent(CachedBluetoothDevice cachedBluetoothDevice, CachedBluetoothDevice cachedBluetoothDevice2) {
        LocalBluetoothManager localBluetoothManager = this.mBtManager;
        localBluetoothManager.mEventManager.dispatchDeviceRemoved(cachedBluetoothDevice);
        CachedBluetoothDevice cachedBluetoothDevice3 = cachedBluetoothDevice.mSubDevice;
        if (cachedBluetoothDevice3 == null || !cachedBluetoothDevice3.equals(cachedBluetoothDevice2)) {
            cachedBluetoothDevice.switchMemberDeviceContent(cachedBluetoothDevice2);
        } else {
            BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
            short s = cachedBluetoothDevice.mRssi;
            boolean z = cachedBluetoothDevice.mJustDiscovered;
            HearingAidInfo hearingAidInfo = cachedBluetoothDevice.mHearingAidInfo;
            cachedBluetoothDevice.release();
            cachedBluetoothDevice.unregisterMainDeviceBatteryMetadataListener();
            cachedBluetoothDevice.mDevice = cachedBluetoothDevice.mSubDevice.mDevice;
            cachedBluetoothDevice.registerMainDeviceBatteryMetadataListener();
            CachedBluetoothDevice cachedBluetoothDevice4 = cachedBluetoothDevice.mSubDevice;
            cachedBluetoothDevice.mRssi = cachedBluetoothDevice4.mRssi;
            cachedBluetoothDevice.mJustDiscovered = cachedBluetoothDevice4.mJustDiscovered;
            cachedBluetoothDevice.mHearingAidInfo = cachedBluetoothDevice4.mHearingAidInfo;
            cachedBluetoothDevice4.release();
            CachedBluetoothDevice cachedBluetoothDevice5 = cachedBluetoothDevice.mSubDevice;
            cachedBluetoothDevice5.mDevice = bluetoothDevice;
            cachedBluetoothDevice5.mRssi = s;
            cachedBluetoothDevice5.mJustDiscovered = z;
            cachedBluetoothDevice5.mHearingAidInfo = hearingAidInfo;
            cachedBluetoothDevice.fetchActiveDevices();
        }
        cachedBluetoothDevice.refresh();
        localBluetoothManager.mEventManager.dispatchDeviceAdded(cachedBluetoothDevice);
    }

    public final void syncDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice;
        HapClientProfile hapClientProfile = this.mBtManager.mProfileManager.mHapClientProfile;
        if (hapClientProfile != null) {
            BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
            BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
            if ((bluetoothHapClient == null ? false : bluetoothHapClient.supportsSynchronizedPresets(bluetoothDevice)) || (cachedBluetoothDeviceFindMainDevice = findMainDevice(cachedBluetoothDevice)) == null) {
                return;
            }
            int activePresetIndex = hapClientProfile.getActivePresetIndex(cachedBluetoothDeviceFindMainDevice.mDevice);
            int activePresetIndex2 = hapClientProfile.getActivePresetIndex(cachedBluetoothDevice.mDevice);
            if (activePresetIndex == 0 || activePresetIndex == activePresetIndex2) {
                return;
            }
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(activePresetIndex2, activePresetIndex, "syncing preset from ", "->", ", device=");
            sbM.append(cachedBluetoothDevice);
            Log.d("HearingAidDeviceManager", sbM.toString());
            hapClientProfile.selectPreset(cachedBluetoothDevice.mDevice, activePresetIndex);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateDevicesConnectionStatus() {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.HearingAidDeviceManager.updateDevicesConnectionStatus():void");
    }

    public final void updateHearingAidsDevices() {
        HearingAidInfo hearingAidInfoGenerateHearingAidInfo;
        HashSet hashSet = new HashSet();
        for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
            if (cachedBluetoothDevice.getHiSyncId() == 0 && (hearingAidInfoGenerateHearingAidInfo = generateHearingAidInfo(cachedBluetoothDevice)) != null) {
                long j = hearingAidInfoGenerateHearingAidInfo.mHiSyncId;
                cachedBluetoothDevice.mHearingAidInfo = hearingAidInfoGenerateHearingAidInfo;
                cachedBluetoothDevice.dispatchAttributesChanged();
                if (j != 0) {
                    hashSet.add(Long.valueOf(j));
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            onHiSyncIdChanged(((Long) it.next()).longValue());
        }
    }
}
