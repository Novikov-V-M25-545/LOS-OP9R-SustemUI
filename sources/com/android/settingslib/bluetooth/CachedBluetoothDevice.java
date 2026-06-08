package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHidHost;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.bluetooth.BluetoothLeBroadcastReceiveState;
import android.bluetooth.BluetoothPbap;
import android.bluetooth.BluetoothUuid;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.input.InputManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.Pair;
import android.view.InputDevice;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.settingslib.utils.ThreadUtils;
import com.android.settingslib.widget.AdaptiveIcon;
import com.android.settingslib.widget.AdaptiveOutlineDrawable;
import com.android.systemui.keyboard.KeyboardUI;
import com.android.wm.shell.R;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CachedBluetoothDevice implements Comparable {
    public static final ParcelUuid ANDROID_AUTO_UUID = ParcelUuid.fromString("4de17a00-52cb-11e6-bdf4-0800200c9a66");
    public final CachedBluetoothDevice$$ExternalSyntheticLambda5 mBatteryMetadataListener;
    public LocalBluetoothManager mBluetoothManager;
    public Timestamp mBondTimestamp;
    public final Context mContext;
    public BluetoothDevice mDevice;
    LruCache mDrawableCache;
    public int mGroupId;
    public HearingAidInfo mHearingAidInfo;
    public InputDevice mInputDevice;
    public boolean mIsDeviceStylus;
    public boolean mJustDiscovered;
    public BluetoothAdapter mLocalAdapter;
    public boolean mLocalNapRoleConnected;
    public final LocalBluetoothProfileManager mProfileManager;
    public short mRssi;
    public CachedBluetoothDevice mSubDevice;
    public boolean mUnpairing;
    public final Object mProfileLock = new Object();
    public final Collection mProfiles = new CopyOnWriteArrayList();
    public final Collection mRemovedProfiles = new CopyOnWriteArrayList();
    public final Collection mCallbacks = new CopyOnWriteArrayList();
    public final Map mCallbackExecutorMap = new ConcurrentHashMap();
    public long mConnectAttempted = -1;
    public boolean mIsAclConnectedBrEdr = false;
    public boolean mIsAclConnectedLe = false;
    public boolean mIsActiveDeviceA2dp = false;
    public boolean mIsActiveDeviceHeadset = false;
    public boolean mIsActiveDeviceHearingAid = false;
    public boolean mIsActiveDeviceLeAudio = false;
    public boolean mIsA2dpProfileConnectedFail = false;
    public boolean mIsHeadsetProfileConnectedFail = false;
    public boolean mIsHearingAidProfileConnectedFail = false;
    public boolean mIsLeAudioProfileConnectedFail = false;
    public boolean mIsListeningBatteryChange = false;
    public final Set mMemberDevices = new HashSet();
    public final AnonymousClass1 mHandler = new Handler(Looper.getMainLooper()) { // from class: com.android.settingslib.bluetooth.CachedBluetoothDevice.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            CachedBluetoothDevice cachedBluetoothDevice = CachedBluetoothDevice.this;
            if (i == 1) {
                cachedBluetoothDevice.mIsHeadsetProfileConnectedFail = true;
            } else if (i == 2) {
                cachedBluetoothDevice.mIsA2dpProfileConnectedFail = true;
            } else if (i == 21) {
                cachedBluetoothDevice.mIsHearingAidProfileConnectedFail = true;
            } else if (i != 22) {
                Log.w("CachedBluetoothDevice", "handleMessage(): unknown message : " + message.what);
            } else {
                cachedBluetoothDevice.mIsLeAudioProfileConnectedFail = true;
            }
            Log.w("CachedBluetoothDevice", "Connect to profile : " + message.what + " timeout, show error message !");
            cachedBluetoothDevice.refresh();
        }
    };

    /* JADX INFO: renamed from: com.android.settingslib.bluetooth.CachedBluetoothDevice$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends LruCache {
        @Override // android.util.LruCache
        public final int sizeOf(Object obj, Object obj2) {
            return ((BitmapDrawable) obj2).getBitmap().getByteCount() / LineageHardwareManager.FEATURE_VIBRATOR;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onDeviceAttributesChanged();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.settingslib.bluetooth.CachedBluetoothDevice$1] */
    public CachedBluetoothDevice(Context context, LocalBluetoothProfileManager localBluetoothProfileManager, BluetoothDevice bluetoothDevice) {
        InputDevice inputDevice;
        boolean zEquals;
        byte[] metadata;
        CachedBluetoothDevice$$ExternalSyntheticLambda5 cachedBluetoothDevice$$ExternalSyntheticLambda5 = new CachedBluetoothDevice$$ExternalSyntheticLambda5();
        cachedBluetoothDevice$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryMetadataListener = cachedBluetoothDevice$$ExternalSyntheticLambda5;
        this.mContext = context;
        this.mLocalAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mProfileManager = localBluetoothProfileManager;
        this.mDevice = bluetoothDevice;
        updateProfiles();
        fetchActiveDevices();
        dispatchAttributesChanged();
        this.mGroupId = -1;
        this.mDrawableCache = new AnonymousClass2(((int) (Runtime.getRuntime().maxMemory() / 1024)) / 8);
        this.mUnpairing = false;
        String address = this.mDevice.getAddress();
        KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
        InputManager inputManager = (InputManager) context.getSystemService(InputManager.class);
        String str = null;
        if (inputManager != null) {
            for (int i : inputManager.getInputDeviceIds()) {
                String inputDeviceBluetoothAddress = inputManager.getInputDeviceBluetoothAddress(i);
                if (inputDeviceBluetoothAddress != null && inputDeviceBluetoothAddress.equals(address)) {
                    inputDevice = inputManager.getInputDevice(i);
                    break;
                }
            }
            inputDevice = null;
        } else {
            inputDevice = null;
        }
        this.mInputDevice = inputDevice;
        if (inputDevice == null || !inputDevice.supportsSource(16386)) {
            BluetoothDevice bluetoothDevice2 = this.mDevice;
            if (bluetoothDevice2 != null && (metadata = bluetoothDevice2.getMetadata(17)) != null) {
                str = new String(metadata);
            }
            zEquals = TextUtils.equals(str, "Stylus");
        } else {
            zEquals = true;
        }
        this.mIsDeviceStylus = zEquals;
    }

    public static int getMinBatteryLevels(IntStream intStream) {
        return intStream.filter(new CachedBluetoothDevice$$ExternalSyntheticLambda4()).min().orElse(-1);
    }

    public final void addMemberDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        Log.d("CachedBluetoothDevice", this + " addMemberDevice = " + cachedBluetoothDevice);
        this.mMemberDevices.add(cachedBluetoothDevice);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        int i = (cachedBluetoothDevice.isConnected() ? 1 : 0) - (isConnected() ? 1 : 0);
        if (i != 0) {
            return i;
        }
        int i2 = (cachedBluetoothDevice.mDevice.getBondState() == 12 ? 1 : 0) - (this.mDevice.getBondState() == 12 ? 1 : 0);
        if (i2 != 0) {
            return i2;
        }
        int i3 = (cachedBluetoothDevice.mJustDiscovered ? 1 : 0) - (this.mJustDiscovered ? 1 : 0);
        if (i3 != 0) {
            return i3;
        }
        int i4 = cachedBluetoothDevice.mRssi - this.mRssi;
        return i4 != 0 ? i4 : getName().compareTo(cachedBluetoothDevice.getName());
    }

    public final void connect$1() {
        if (this.mDevice.getBondState() == 10) {
            startPairing();
        } else {
            connectDevice();
        }
    }

    public final void connectDevice() {
        synchronized (this.mProfileLock) {
            try {
                if (((CopyOnWriteArrayList) this.mProfiles).isEmpty()) {
                    Log.d("CachedBluetoothDevice", "No profiles. Maybe we will connect later for device " + this.mDevice);
                    return;
                }
                Log.d("CachedBluetoothDevice", "connect " + this);
                this.mDevice.connect();
                if (this.mGroupId != -1) {
                    for (CachedBluetoothDevice cachedBluetoothDevice : (HashSet) this.mMemberDevices) {
                        Log.d("CachedBluetoothDevice", "connect the member:" + cachedBluetoothDevice);
                        cachedBluetoothDevice.connect$1();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void disconnect() {
        synchronized (this.mProfileLock) {
            try {
                if (this.mGroupId != -1) {
                    for (CachedBluetoothDevice cachedBluetoothDevice : (HashSet) this.mMemberDevices) {
                        Log.d("CachedBluetoothDevice", "Disconnect the member:" + cachedBluetoothDevice);
                        cachedBluetoothDevice.disconnect();
                    }
                }
                Log.d("CachedBluetoothDevice", "Disconnect " + this);
                removeBroadcastSource(ImmutableSet.of((Object) this.mDevice));
                this.mDevice.disconnect();
            } catch (Throwable th) {
                throw th;
            }
        }
        PbapServerProfile pbapServerProfile = this.mProfileManager.mPbapProfile;
        if (pbapServerProfile == null || !isConnectedProfile(pbapServerProfile)) {
            return;
        }
        BluetoothDevice bluetoothDevice = this.mDevice;
        BluetoothPbap bluetoothPbap = pbapServerProfile.mService;
        if (bluetoothPbap == null) {
            return;
        }
        bluetoothPbap.setConnectionPolicy(bluetoothDevice, 0);
    }

    public final void dispatchAttributesChanged() {
        Iterator it = ((CopyOnWriteArrayList) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onDeviceAttributesChanged();
        }
        ((ConcurrentHashMap) this.mCallbackExecutorMap).forEach(new CachedBluetoothDevice$$ExternalSyntheticLambda3());
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CachedBluetoothDevice)) {
            return false;
        }
        return this.mDevice.equals(((CachedBluetoothDevice) obj).mDevice);
    }

    public final void fetchActiveDevices() {
        A2dpProfile a2dpProfile = this.mProfileManager.mA2dpProfile;
        if (a2dpProfile != null) {
            this.mIsActiveDeviceA2dp = this.mDevice.equals(a2dpProfile.getActiveDevice());
        }
        HeadsetProfile headsetProfile = this.mProfileManager.mHeadsetProfile;
        if (headsetProfile != null) {
            BluetoothDevice bluetoothDevice = this.mDevice;
            BluetoothAdapter bluetoothAdapter = headsetProfile.mBluetoothAdapter;
            BluetoothDevice bluetoothDevice2 = null;
            if (bluetoothAdapter != null) {
                List activeDevices = bluetoothAdapter.getActiveDevices(1);
                if (activeDevices.size() > 0) {
                    bluetoothDevice2 = (BluetoothDevice) activeDevices.get(0);
                }
            }
            this.mIsActiveDeviceHeadset = bluetoothDevice.equals(bluetoothDevice2);
        }
        HearingAidProfile hearingAidProfile = this.mProfileManager.mHearingAidProfile;
        if (hearingAidProfile != null) {
            BluetoothAdapter bluetoothAdapter2 = hearingAidProfile.mBluetoothAdapter;
            this.mIsActiveDeviceHearingAid = (bluetoothAdapter2 == null ? new ArrayList() : bluetoothAdapter2.getActiveDevices(21)).contains(this.mDevice);
        }
        LeAudioProfile leAudioProfile = this.mProfileManager.mLeAudioProfile;
        if (leAudioProfile != null) {
            this.mIsActiveDeviceLeAudio = leAudioProfile.getActiveDevices().contains(this.mDevice);
        }
    }

    public String getBatteryAllTheTimeInfo(BatteryLevelsInfo batteryLevelsInfo) {
        Log.d("CachedBluetoothDevice", "Battery levels: " + batteryLevelsInfo);
        int i = batteryLevelsInfo.leftBatteryLevel;
        int i2 = batteryLevelsInfo.caseBatteryLevel;
        int i3 = batteryLevelsInfo.rightBatteryLevel;
        boolean z = i > -1;
        boolean z2 = i2 > -1;
        boolean z3 = i3 > -1;
        return (z && z2 && z3) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left_case_right, Utils.formatPercentage(i), Utils.formatPercentage(i2), Utils.formatPercentage(i3)) : (z && z2) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left_case, Utils.formatPercentage(i), Utils.formatPercentage(i2)) : (z && z3) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left_right, Utils.formatPercentage(i), Utils.formatPercentage(i3)) : (z2 && z3) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_right_case, Utils.formatPercentage(i3), Utils.formatPercentage(i2)) : z ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left, Utils.formatPercentage(i)) : z2 ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_case, Utils.formatPercentage(i2)) : z3 ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_right, Utils.formatPercentage(i3)) : "";
    }

    public final BatteryLevelsInfo getBatteryLevelsInfo() {
        BatteryLevelsInfo batteryLevelsInfo;
        BatteryLevelsInfo batteryLevelsInfo2;
        BatteryLevelsInfo batteryLevelsInfo3;
        BatteryLevelsInfo batteryLevelsInfo4;
        if (BluetoothUtils.getBooleanMetaData(this.mDevice)) {
            int intMetaData = BluetoothUtils.getIntMetaData(this.mDevice, 10);
            int intMetaData2 = BluetoothUtils.getIntMetaData(this.mDevice, 11);
            int intMetaData3 = BluetoothUtils.getIntMetaData(this.mDevice, 12);
            if (intMetaData > -1 || intMetaData2 > -1 || intMetaData3 > -1) {
                int minBatteryLevels = getMinBatteryLevels(Arrays.stream(new int[]{intMetaData, intMetaData2}));
                if (minBatteryLevels <= -1) {
                    minBatteryLevels = intMetaData3;
                }
                StringBuilder sb = new StringBuilder("Acquired battery info from metadata for untethered device ");
                sb.append(this.mDevice.getAnonymizedAddress());
                sb.append(" left earbud battery: ");
                sb.append(intMetaData);
                sb.append(" right earbud battery: ");
                ViewPager$$ExternalSyntheticOutline0.m(sb, intMetaData2, " case battery: ", intMetaData3, " overall battery: ");
                sb.append(minBatteryLevels);
                Log.d("CachedBluetoothDevice", sb.toString());
                batteryLevelsInfo = new BatteryLevelsInfo(intMetaData, intMetaData2, intMetaData3, minBatteryLevels);
            } else {
                Log.d("CachedBluetoothDevice", "No battery info from metadata is available for untethered device " + this.mDevice.getAnonymizedAddress());
                batteryLevelsInfo = null;
            }
        } else if (this.mInputDevice != null || this.mIsDeviceStylus) {
            int intMetaData4 = BluetoothUtils.getIntMetaData(this.mDevice, 18);
            if (intMetaData4 <= -1) {
                Log.d("CachedBluetoothDevice", "No battery info from metadata is available for input device " + this.mDevice.getAnonymizedAddress());
                batteryLevelsInfo = null;
            } else {
                Log.d("CachedBluetoothDevice", "Acquired battery info from metadata for input device " + this.mDevice.getAnonymizedAddress() + " overall battery: " + intMetaData4);
                batteryLevelsInfo = new BatteryLevelsInfo(-1, -1, -1, intMetaData4);
            }
        } else {
            batteryLevelsInfo = null;
        }
        if (batteryLevelsInfo != null) {
            return batteryLevelsInfo;
        }
        if (isConnectedHearingAidDevice()) {
            if (getDeviceSide() == 2) {
                batteryLevelsInfo4 = new BatteryLevelsInfo(-1, -1, -1, this.mDevice.getBatteryLevel());
            } else {
                int hearingAidSideBattery = getHearingAidSideBattery(0);
                int hearingAidSideBattery2 = getHearingAidSideBattery(1);
                int minBatteryLevels2 = getMinBatteryLevels(Arrays.stream(new int[]{hearingAidSideBattery, hearingAidSideBattery2}));
                Log.d("CachedBluetoothDevice", "Acquired battery info from Bluetooth service for hearing aid device " + this.mDevice.getAnonymizedAddress() + " left battery: " + hearingAidSideBattery + " right battery: " + hearingAidSideBattery2 + " overall battery: " + minBatteryLevels2);
                batteryLevelsInfo4 = minBatteryLevels2 > -1 ? new BatteryLevelsInfo(hearingAidSideBattery, hearingAidSideBattery2, -1, minBatteryLevels2) : null;
            }
            if (batteryLevelsInfo4 != null) {
                return batteryLevelsInfo4;
            }
        }
        if (isConnectedLeAudioDevice()) {
            LeAudioProfile leAudioProfile = this.mProfileManager.mLeAudioProfile;
            if (leAudioProfile == null) {
                batteryLevelsInfo3 = null;
                batteryLevelsInfo2 = null;
            } else {
                int i = -1;
                int i2 = -1;
                int i3 = -1;
                for (BluetoothDevice bluetoothDevice : (Set) Stream.concat(this.mMemberDevices.stream().map(new CachedBluetoothDevice$$ExternalSyntheticLambda0(0)), Stream.of(this.mDevice)).collect(Collectors.toSet())) {
                    int batteryLevel = bluetoothDevice.getBatteryLevel();
                    if (batteryLevel > -1) {
                        BluetoothLeAudio bluetoothLeAudio = leAudioProfile.mService;
                        int audioLocation = bluetoothLeAudio != null ? bluetoothLeAudio.getAudioLocation(bluetoothDevice) : 0;
                        boolean z = (88413265 & audioLocation) != 0;
                        boolean z2 = (audioLocation & 176826530) != 0;
                        if (z && z2) {
                            i3 = batteryLevel;
                        } else if (z) {
                            i = batteryLevel;
                        } else if (z2) {
                            i2 = batteryLevel;
                        }
                    }
                }
                batteryLevelsInfo2 = null;
                int minBatteryLevels3 = getMinBatteryLevels(Arrays.stream(new int[]{i, i2}));
                if (minBatteryLevels3 > -1) {
                    i3 = minBatteryLevels3;
                }
                Log.d("CachedBluetoothDevice", "Acquired battery info from Bluetooth service for le audio device " + this.mDevice.getAnonymizedAddress() + " left battery: " + i + " right battery: " + i2 + " overall battery: " + i3);
                batteryLevelsInfo3 = i3 > -1 ? new BatteryLevelsInfo(i, i2, -1, i3) : null;
            }
            if (batteryLevelsInfo3 != null) {
                return batteryLevelsInfo3;
            }
        } else {
            batteryLevelsInfo2 = null;
        }
        int minBatteryLevels4 = getMinBatteryLevels(Stream.concat(Stream.of(this), this.mMemberDevices.stream()).mapToInt(new CachedBluetoothDevice$$ExternalSyntheticLambda6()));
        return minBatteryLevels4 > -1 ? new BatteryLevelsInfo(-1, -1, -1, minBatteryLevels4) : batteryLevelsInfo2;
    }

    public final Optional getConnectedHearingAidSide(int i) {
        Stream streamFilter = Stream.concat(Stream.of((Object[]) new CachedBluetoothDevice[]{this, this.mSubDevice}), this.mMemberDevices.stream()).filter(new BluetoothUtils$$ExternalSyntheticLambda7(0));
        CachedBluetoothDevice$$ExternalSyntheticLambda12 cachedBluetoothDevice$$ExternalSyntheticLambda12 = new CachedBluetoothDevice$$ExternalSyntheticLambda12();
        cachedBluetoothDevice$$ExternalSyntheticLambda12.f$0 = i;
        VarHandle.storeStoreFence();
        return streamFilter.filter(cachedBluetoothDevice$$ExternalSyntheticLambda12).filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(3)).findAny();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0187  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getConnectionSummary() {
        /*
            Method dump skipped, instruction units count: 1087
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.CachedBluetoothDevice.getConnectionSummary():java.lang.String");
    }

    public final int getDeviceSide() {
        HearingAidInfo hearingAidInfo = this.mHearingAidInfo;
        if (hearingAidInfo != null) {
            return hearingAidInfo.mSide;
        }
        return -1;
    }

    public final Pair getDrawableWithDescription() {
        byte[] metadata;
        BluetoothDevice bluetoothDevice = this.mDevice;
        KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
        String str = (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(5)) == null) ? null : new String(metadata);
        Uri uri = str != null ? Uri.parse(str) : null;
        Pair btClassDrawableWithDescription = BluetoothUtils.getBtClassDrawableWithDescription(this.mContext, this);
        if (BluetoothUtils.isAdvancedDetailsHeader(this.mDevice) && uri != null) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) this.mDrawableCache.get(uri.toString());
            if (bitmapDrawable != null) {
                return new Pair(new AdaptiveOutlineDrawable(this.mContext.getResources(), bitmapDrawable.getBitmap()), (String) btClassDrawableWithDescription.second);
            }
            refresh();
        }
        Context context = this.mContext;
        Resources resources = context.getResources();
        Pair btDrawableWithDescription = BluetoothUtils.getBtDrawableWithDescription(context, this);
        if (btDrawableWithDescription.first instanceof BitmapDrawable) {
            return new Pair(new AdaptiveOutlineDrawable(resources, ((BitmapDrawable) btDrawableWithDescription.first).getBitmap()), (String) btDrawableWithDescription.second);
        }
        int i = this.mGroupId;
        int iHashCode = i != -1 ? new Integer(i).hashCode() : this.mDevice.getAddress().hashCode();
        Drawable drawable = (Drawable) btDrawableWithDescription.first;
        Resources resources2 = context.getResources();
        int[] intArray = resources2.getIntArray(R.array.bt_icon_fg_colors);
        int[] intArray2 = resources2.getIntArray(R.array.bt_icon_bg_colors);
        int iAbs = Math.abs(iHashCode % intArray2.length);
        drawable.setTint(intArray[iAbs]);
        AdaptiveIcon adaptiveIcon = new AdaptiveIcon(context, drawable);
        adaptiveIcon.setBackgroundColor(intArray2[iAbs]);
        return new Pair(adaptiveIcon, (String) btDrawableWithDescription.second);
    }

    public final int getHearingAidSideBattery(int i) {
        Optional connectedHearingAidSide = getConnectedHearingAidSide(i);
        if (connectedHearingAidSide.isPresent()) {
            return ((Integer) connectedHearingAidSide.map(new CachedBluetoothDevice$$ExternalSyntheticLambda0(1)).filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(0)).orElse(-1)).intValue();
        }
        return -1;
    }

    public final long getHiSyncId() {
        HearingAidInfo hearingAidInfo = this.mHearingAidInfo;
        if (hearingAidInfo != null) {
            return hearingAidInfo.mHiSyncId;
        }
        return 0L;
    }

    public final int getMaxConnectionState() {
        int i;
        synchronized (this.mProfileLock) {
            try {
                Iterator it = getProfiles().iterator();
                i = 0;
                while (it.hasNext()) {
                    int profileConnectionState = getProfileConnectionState((LocalBluetoothProfile) it.next());
                    if (profileConnectionState > i) {
                        i = profileConnectionState;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final String getName() {
        String alias = this.mDevice.getAlias();
        return TextUtils.isEmpty(alias) ? this.mDevice.getAddress() : alias;
    }

    public final int getProfileConnectionState(LocalBluetoothProfile localBluetoothProfile) {
        if (localBluetoothProfile != null) {
            return localBluetoothProfile.getConnectionStatus(this.mDevice);
        }
        return 0;
    }

    public final List getProfiles() {
        return new ArrayList(this.mProfiles);
    }

    public final String getSummaryWithBatteryInfo(int i, int i2, int i3, int i4, int i5, String str) {
        return (i4 < 0 || i5 < 0) ? str != null ? this.mContext.getString(i2, str) : this.mContext.getString(i3) : this.mContext.getString(i, Utils.formatPercentage(i4), Utils.formatPercentage(i5));
    }

    public final List getUiAccessibleProfiles() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mProfileLock) {
            try {
                for (LocalBluetoothProfile localBluetoothProfile : (CopyOnWriteArrayList) this.mProfiles) {
                    if (localBluetoothProfile.accessProfileEnabled()) {
                        arrayList.add(localBluetoothProfile);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.mDevice.getAddress().hashCode();
    }

    public boolean isActiveDevice(int i) {
        if (i == 1) {
            return this.mIsActiveDeviceHeadset;
        }
        if (i == 2) {
            return this.mIsActiveDeviceA2dp;
        }
        if (i == 21) {
            return this.mIsActiveDeviceHearingAid;
        }
        if (i == 22) {
            return this.mIsActiveDeviceLeAudio;
        }
        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "getActiveDevice: unknown profile ", "CachedBluetoothDevice");
        return false;
    }

    public final boolean isBusy() {
        int profileConnectionState;
        synchronized (this.mProfileLock) {
            try {
                Iterator it = this.mProfiles.iterator();
                do {
                    boolean z = true;
                    if (!it.hasNext()) {
                        if (this.mDevice.getBondState() != 11) {
                            z = false;
                        }
                        return z;
                    }
                    profileConnectionState = getProfileConnectionState((LocalBluetoothProfile) it.next());
                    if (profileConnectionState == 1) {
                        break;
                    }
                } while (profileConnectionState != 3);
                return true;
            } finally {
            }
        }
    }

    public final boolean isConnected() {
        synchronized (this.mProfileLock) {
            try {
                Iterator it = this.mProfiles.iterator();
                while (it.hasNext()) {
                    if (getProfileConnectionState((LocalBluetoothProfile) it.next()) == 2) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isConnectedAshaHearingAidDevice() {
        HearingAidProfile hearingAidProfile = this.mProfileManager.mHearingAidProfile;
        return hearingAidProfile != null && hearingAidProfile.getConnectionStatus(this.mDevice) == 2;
    }

    public final boolean isConnectedHapClientDevice() {
        HapClientProfile hapClientProfile = this.mProfileManager.mHapClientProfile;
        return hapClientProfile != null && hapClientProfile.getConnectionStatus(this.mDevice) == 2;
    }

    public final boolean isConnectedHearingAidDevice() {
        if (isConnectedAshaHearingAidDevice()) {
            return true;
        }
        return isConnectedHapClientDevice() && isConnectedLeAudioDevice();
    }

    public final boolean isConnectedLeAudioDevice() {
        LeAudioProfile leAudioProfile = this.mProfileManager.mLeAudioProfile;
        return leAudioProfile != null && leAudioProfile.getConnectionStatus(this.mDevice) == 2;
    }

    public final boolean isConnectedProfile(LocalBluetoothProfile localBluetoothProfile) {
        return getProfileConnectionState(localBluetoothProfile) == 2;
    }

    public final boolean isHearingDevice() {
        return getProfiles().stream().anyMatch(new CachedBluetoothDevice$$ExternalSyntheticLambda2(4));
    }

    public final boolean isProfileConnectedFail() {
        SapProfile sapProfile;
        HeadsetProfile headsetProfile;
        LeAudioProfile leAudioProfile;
        HearingAidProfile hearingAidProfile;
        A2dpProfile a2dpProfile;
        StringBuilder sb = new StringBuilder("anonymizedAddress=");
        sb.append(this.mDevice.getAnonymizedAddress());
        sb.append(" mIsA2dpProfileConnectedFail=");
        sb.append(this.mIsA2dpProfileConnectedFail);
        sb.append(" mIsHearingAidProfileConnectedFail=");
        sb.append(this.mIsHearingAidProfileConnectedFail);
        sb.append(" mIsLeAudioProfileConnectedFail=");
        sb.append(this.mIsLeAudioProfileConnectedFail);
        sb.append(" mIsHeadsetProfileConnectedFail=");
        sb.append(this.mIsHeadsetProfileConnectedFail);
        sb.append(" isConnectedSapDevice()=");
        SapProfile sapProfile2 = this.mProfileManager.mSapProfile;
        sb.append(sapProfile2 != null && sapProfile2.getConnectionStatus(this.mDevice) == 2);
        Log.d("CachedBluetoothDevice", sb.toString());
        return (this.mIsA2dpProfileConnectedFail && (a2dpProfile = this.mProfileManager.mA2dpProfile) != null && a2dpProfile.isEnabled(this.mDevice)) || (this.mIsHearingAidProfileConnectedFail && (hearingAidProfile = this.mProfileManager.mHearingAidProfile) != null && hearingAidProfile.isEnabled(this.mDevice)) || ((((sapProfile = this.mProfileManager.mSapProfile) == null || sapProfile.getConnectionStatus(this.mDevice) != 2) && this.mIsHeadsetProfileConnectedFail && (headsetProfile = this.mProfileManager.mHeadsetProfile) != null && headsetProfile.isEnabled(this.mDevice)) || (this.mIsLeAudioProfileConnectedFail && (leAudioProfile = this.mProfileManager.mLeAudioProfile) != null && leAudioProfile.isEnabled(this.mDevice)));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4 A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:8:0x0042, B:10:0x0049, B:12:0x004d, B:14:0x0051, B:43:0x0105, B:45:0x0109, B:46:0x0111, B:48:0x011b, B:50:0x012d, B:52:0x013a, B:56:0x014b, B:57:0x014d, B:59:0x0151, B:77:0x01a4, B:79:0x01a8, B:80:0x01ab, B:81:0x01b0, B:60:0x0155, B:63:0x015b, B:64:0x0164, B:66:0x0168, B:68:0x016c, B:70:0x0179, B:76:0x018d, B:19:0x0059, B:25:0x0069, B:26:0x007c, B:28:0x0088, B:29:0x0092, B:30:0x009c, B:31:0x00a9, B:33:0x00b5, B:35:0x00c6, B:37:0x00ca, B:39:0x00d8, B:41:0x00f4, B:40:0x00e1), top: B:88:0x0042, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onProfileStateChanged(com.android.settingslib.bluetooth.LocalBluetoothProfile r9, int r10) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.CachedBluetoothDevice.onProfileStateChanged(com.android.settingslib.bluetooth.LocalBluetoothProfile, int):void");
    }

    public final void refresh() {
        MoreExecutors.ListeningDecorator backgroundExecutor = ThreadUtils.getBackgroundExecutor();
        CachedBluetoothDevice$$ExternalSyntheticLambda9 cachedBluetoothDevice$$ExternalSyntheticLambda9 = new CachedBluetoothDevice$$ExternalSyntheticLambda9();
        cachedBluetoothDevice$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        ListenableFuture listenableFutureSubmit = backgroundExecutor.submit((Callable) cachedBluetoothDevice$$ExternalSyntheticLambda9);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Futures.addCallback(listenableFutureSubmit, anonymousClass3, this.mContext.getMainExecutor());
    }

    public final void registerCallback(Executor executor, Callback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        this.mCallbackExecutorMap.put(callback, executor);
        registerMainDeviceBatteryMetadataListener();
    }

    public final void registerMainDeviceBatteryMetadataListener() {
        if (this.mIsListeningBatteryChange) {
            return;
        }
        try {
            if (this.mLocalAdapter.addOnMetadataChangedListener(this.mDevice, this.mContext.getMainExecutor(), this.mBatteryMetadataListener)) {
                this.mIsListeningBatteryChange = true;
                return;
            }
            Log.e("CachedBluetoothDevice", this.mDevice.getAnonymizedAddress() + ": add battery metadata listener failed");
        } catch (IllegalArgumentException unused) {
            Log.e("CachedBluetoothDevice", "Metadata listener already registered for device " + this.mDevice.getAnonymizedAddress());
        }
    }

    public final void release() {
        removeCallbacksAndMessages(null);
    }

    public final void removeBroadcastSource(Set set) {
        List<BluetoothLeBroadcastReceiveState> allSources;
        if (this.mProfileManager == null || set.isEmpty()) {
            return;
        }
        LocalBluetoothProfileManager localBluetoothProfileManager = this.mProfileManager;
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = localBluetoothProfileManager.mLeAudioBroadcast;
        LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = localBluetoothProfileManager.mLeAudioBroadcastAssistant;
        if (localBluetoothLeBroadcast == null || localBluetoothLeBroadcastAssistant == null || !localBluetoothLeBroadcast.isEnabled(null)) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) it.next();
            Log.d("LocalBluetoothLeBroadcastAssistant", "getAllSources()");
            BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = localBluetoothLeBroadcastAssistant.mService;
            if (bluetoothLeBroadcastAssistant == null) {
                Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
                allSources = new ArrayList();
            } else {
                allSources = bluetoothLeBroadcastAssistant.getAllSources(bluetoothDevice);
            }
            for (BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState : allSources) {
                Log.d("CachedBluetoothDevice", "Remove broadcast source " + bluetoothLeBroadcastReceiveState.getBroadcastId() + " from device " + bluetoothDevice.getAnonymizedAddress());
                int sourceId = bluetoothLeBroadcastReceiveState.getSourceId();
                Log.d("LocalBluetoothLeBroadcastAssistant", "removeSource()");
                BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant2 = localBluetoothLeBroadcastAssistant.mService;
                if (bluetoothLeBroadcastAssistant2 == null) {
                    Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
                } else {
                    bluetoothLeBroadcastAssistant2.removeSource(bluetoothDevice, sourceId);
                }
            }
        }
    }

    public final void setActive() {
        boolean zRemoveActiveDevice;
        A2dpProfile a2dpProfile = this.mProfileManager.mA2dpProfile;
        if (a2dpProfile != null && isConnectedProfile(a2dpProfile)) {
            BluetoothDevice bluetoothDevice = this.mDevice;
            BluetoothAdapter bluetoothAdapter = a2dpProfile.mBluetoothAdapter;
            if (bluetoothAdapter == null ? false : bluetoothDevice == null ? bluetoothAdapter.removeActiveDevice(0) : bluetoothAdapter.setActiveDevice(bluetoothDevice, 0)) {
                Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: A2DP active device=" + this);
            }
        }
        HeadsetProfile headsetProfile = this.mProfileManager.mHeadsetProfile;
        int i = 1;
        if (headsetProfile != null && isConnectedProfile(headsetProfile)) {
            BluetoothDevice bluetoothDevice2 = this.mDevice;
            BluetoothAdapter bluetoothAdapter2 = headsetProfile.mBluetoothAdapter;
            if (bluetoothAdapter2 == null ? false : bluetoothDevice2 == null ? bluetoothAdapter2.removeActiveDevice(1) : bluetoothAdapter2.setActiveDevice(bluetoothDevice2, 1)) {
                Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: Headset active device=" + this);
            }
        }
        HearingAidProfile hearingAidProfile = this.mProfileManager.mHearingAidProfile;
        if (hearingAidProfile != null && isConnectedProfile(hearingAidProfile)) {
            BluetoothDevice bluetoothDevice3 = this.mDevice;
            if (hearingAidProfile.mBluetoothAdapter == null) {
                zRemoveActiveDevice = false;
            } else {
                int mode = ((AudioManager) hearingAidProfile.mContext.getSystemService(AudioManager.class)).getMode();
                if (mode != 1 && mode != 2 && mode != 3) {
                    i = 0;
                }
                zRemoveActiveDevice = bluetoothDevice3 == null ? hearingAidProfile.mBluetoothAdapter.removeActiveDevice(i) : hearingAidProfile.mBluetoothAdapter.setActiveDevice(bluetoothDevice3, i);
            }
            if (zRemoveActiveDevice) {
                Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: Hearing Aid active device=" + this);
            }
        }
        LeAudioProfile leAudioProfile = this.mProfileManager.mLeAudioProfile;
        if (leAudioProfile == null || !isConnectedProfile(leAudioProfile)) {
            return;
        }
        BluetoothDevice bluetoothDevice4 = this.mDevice;
        BluetoothAdapter bluetoothAdapter3 = leAudioProfile.mBluetoothAdapter;
        if (bluetoothAdapter3 != null ? bluetoothDevice4 == null ? bluetoothAdapter3.removeActiveDevice(2) : bluetoothAdapter3.setActiveDevice(bluetoothDevice4, 2) : false) {
            Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: LeAudio active device=" + this);
        }
    }

    public void setBluetoothAdapter(BluetoothAdapter bluetoothAdapter) {
        this.mLocalAdapter = bluetoothAdapter;
    }

    public final void setGroupId(int i) {
        Log.d("CachedBluetoothDevice", this.mDevice.getAnonymizedAddress() + " set GroupId " + i);
        this.mGroupId = i;
    }

    public void setInputDevice(InputDevice inputDevice) {
        this.mInputDevice = inputDevice;
    }

    public void setIsDeviceStylus(Boolean bool) {
        this.mIsDeviceStylus = bool.booleanValue();
    }

    public final void setJustDiscovered(boolean z) {
        if (this.mJustDiscovered != z) {
            this.mJustDiscovered = z;
            dispatchAttributesChanged();
        }
    }

    public void setLocalBluetoothManager(LocalBluetoothManager localBluetoothManager) {
        this.mBluetoothManager = localBluetoothManager;
    }

    public final void setName(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, getName())) {
            return;
        }
        this.mDevice.setAlias(str);
        dispatchAttributesChanged();
        Iterator it = ((HashSet) this.mMemberDevices).iterator();
        while (it.hasNext()) {
            ((CachedBluetoothDevice) it.next()).setName(str);
        }
        CachedBluetoothDevice cachedBluetoothDevice = this.mSubDevice;
        if (cachedBluetoothDevice != null) {
            cachedBluetoothDevice.setName(str);
        }
    }

    public void setProfileConnectedStatus(int i, boolean z) {
        if (i == 1) {
            this.mIsHeadsetProfileConnectedFail = z;
            return;
        }
        if (i == 2) {
            this.mIsA2dpProfileConnectedFail = z;
            return;
        }
        if (i == 21) {
            this.mIsHearingAidProfileConnectedFail = z;
        } else if (i != 22) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "setProfileConnectedStatus(): unknown profile id : ", "CachedBluetoothDevice");
        } else {
            this.mIsLeAudioProfileConnectedFail = z;
        }
    }

    public final void startPairing() {
        if (this.mLocalAdapter.isDiscovering()) {
            this.mLocalAdapter.cancelDiscovery();
        }
        this.mDevice.createBond();
    }

    public final void switchMemberDeviceContent(CachedBluetoothDevice cachedBluetoothDevice) {
        cachedBluetoothDevice.release();
        this.mMemberDevices.remove(cachedBluetoothDevice);
        BluetoothDevice bluetoothDevice = this.mDevice;
        short s = this.mRssi;
        boolean z = this.mJustDiscovered;
        HearingAidInfo hearingAidInfo = this.mHearingAidInfo;
        long j = this.mConnectAttempted;
        boolean z2 = this.mIsAclConnectedBrEdr;
        boolean z3 = this.mIsAclConnectedLe;
        release();
        unregisterMainDeviceBatteryMetadataListener();
        this.mDevice = cachedBluetoothDevice.mDevice;
        registerMainDeviceBatteryMetadataListener();
        this.mRssi = cachedBluetoothDevice.mRssi;
        this.mJustDiscovered = cachedBluetoothDevice.mJustDiscovered;
        this.mHearingAidInfo = cachedBluetoothDevice.mHearingAidInfo;
        this.mConnectAttempted = cachedBluetoothDevice.mConnectAttempted;
        this.mIsAclConnectedBrEdr = cachedBluetoothDevice.mIsAclConnectedBrEdr;
        this.mIsAclConnectedLe = cachedBluetoothDevice.mIsAclConnectedLe;
        updateProfiles();
        fetchActiveDevices();
        dispatchAttributesChanged();
        cachedBluetoothDevice.release();
        cachedBluetoothDevice.mDevice = bluetoothDevice;
        cachedBluetoothDevice.mRssi = s;
        cachedBluetoothDevice.mJustDiscovered = z;
        cachedBluetoothDevice.mHearingAidInfo = hearingAidInfo;
        cachedBluetoothDevice.mConnectAttempted = j;
        cachedBluetoothDevice.mIsAclConnectedBrEdr = z2;
        cachedBluetoothDevice.mIsAclConnectedLe = z3;
        cachedBluetoothDevice.updateProfiles();
        cachedBluetoothDevice.fetchActiveDevices();
        cachedBluetoothDevice.dispatchAttributesChanged();
        addMemberDevice(cachedBluetoothDevice);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedBluetoothDevice{anonymizedAddress=");
        sb.append(this.mDevice.getAnonymizedAddress());
        sb.append(", name=");
        sb.append(getName());
        sb.append(", groupId=");
        sb.append(this.mGroupId);
        sb.append(", member=");
        sb.append(this.mMemberDevices);
        if (isHearingDevice()) {
            sb.append(", hearingAidInfo=");
            sb.append(this.mHearingAidInfo);
            sb.append(", subDevice=");
            sb.append(this.mSubDevice);
        }
        sb.append("}");
        return sb.toString();
    }

    public final void unpair() {
        BluetoothDevice bluetoothDevice;
        int bondState = this.mDevice.getBondState();
        if (bondState == 11) {
            this.mDevice.cancelBondProcess();
        }
        if (bondState == 10 || (bluetoothDevice = this.mDevice) == null) {
            return;
        }
        this.mUnpairing = true;
        HashSet hashSet = new HashSet();
        hashSet.add(bluetoothDevice);
        if (this.mGroupId != -1) {
            Iterator it = ((HashSet) this.mMemberDevices).iterator();
            while (it.hasNext()) {
                hashSet.add(((CachedBluetoothDevice) it.next()).mDevice);
            }
        }
        removeBroadcastSource(hashSet);
        if (bluetoothDevice.removeBond()) {
            this.mDrawableCache.evictAll();
            Log.d("CachedBluetoothDevice", "Command sent successfully:REMOVE_BOND ".concat("Address:" + this.mDevice));
        }
    }

    public final void unregisterCallback(Callback callback) {
        ((CopyOnWriteArrayList) this.mCallbacks).remove(callback);
        this.mCallbackExecutorMap.remove(callback);
        if (((CopyOnWriteArrayList) this.mCallbacks).isEmpty() && this.mCallbackExecutorMap.isEmpty()) {
            unregisterMainDeviceBatteryMetadataListener();
        }
    }

    public final void unregisterMainDeviceBatteryMetadataListener() {
        if (this.mIsListeningBatteryChange) {
            try {
                if (this.mLocalAdapter.removeOnMetadataChangedListener(this.mDevice, this.mBatteryMetadataListener)) {
                    this.mIsListeningBatteryChange = false;
                    return;
                }
                Log.e("CachedBluetoothDevice", this.mDevice.getAnonymizedAddress() + ": remove battery metadata listener failed");
            } catch (IllegalArgumentException unused) {
                Log.e("CachedBluetoothDevice", "No metadata listener registered for device " + this.mDevice.getAnonymizedAddress());
            }
        }
    }

    public final void updatePreferredTransport() {
        LeAudioProfile leAudioProfile = (LeAudioProfile) this.mProfiles.stream().filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(1)).findFirst().orElse(null);
        HidProfile hidProfile = (HidProfile) this.mProfiles.stream().filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(2)).findFirst().orElse(null);
        if (leAudioProfile == null || hidProfile == null) {
            return;
        }
        BluetoothDevice bluetoothDevice = this.mDevice;
        int i = leAudioProfile.isEnabled(bluetoothDevice) ? 2 : 1;
        BluetoothHidHost bluetoothHidHost = hidProfile.mService;
        if (bluetoothHidHost != null) {
            bluetoothHidHost.setPreferredTransport(bluetoothDevice, i);
        }
        Log.w("CachedBluetoothDevice", "Fail to set preferred transport");
    }

    public final void updateProfiles() {
        ParcelUuid[] uuids = this.mDevice.getUuids();
        if (uuids == null) {
            return;
        }
        List uuidsList = this.mLocalAdapter.getUuidsList();
        ParcelUuid[] parcelUuidArr = new ParcelUuid[uuidsList.size()];
        uuidsList.toArray(parcelUuidArr);
        if (this.mDevice.getBondState() == 12 && BluetoothUuid.containsAnyUuid(this.mDevice.getUuids(), PbapServerProfile.PBAB_CLIENT_UUIDS)) {
            this.mDevice.getPhonebookAccessPermission();
        }
        synchronized (this.mProfileLock) {
            this.mProfileManager.updateProfiles(uuids, parcelUuidArr, this.mProfiles, this.mRemovedProfiles, this.mLocalNapRoleConnected, this.mDevice);
        }
        Log.d("CachedBluetoothDevice", "updating profiles for " + this.mDevice.getAnonymizedAddress());
        BluetoothClass bluetoothClass = this.mDevice.getBluetoothClass();
        if (bluetoothClass != null) {
            bluetoothClass.toString();
        }
        for (ParcelUuid parcelUuid : uuids) {
            Objects.toString(parcelUuid);
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.bluetooth.CachedBluetoothDevice$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FutureCallback {
        public /* synthetic */ CachedBluetoothDevice this$0;

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            this.this$0.dispatchAttributesChanged();
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
        }
    }
}
