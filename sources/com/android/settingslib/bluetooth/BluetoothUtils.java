package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.DeviceConfig;
import android.provider.MediaStore;
import android.sysprop.BluetoothProperties;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.KeyboardUI;
import com.android.wm.shell.R;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BluetoothUtils {
    public static KeyboardUI.BluetoothErrorListener sErrorListener;

    static {
        ImmutableSet.construct(2, 2, 22);
        List.of(1048, 1028);
    }

    public static boolean getBooleanMetaData(BluetoothDevice bluetoothDevice) {
        byte[] metadata;
        if (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(6)) == null) {
            return false;
        }
        return Boolean.parseBoolean(new String(metadata));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair getBtClassDrawableWithDescription(android.content.Context r8, com.android.settingslib.bluetooth.CachedBluetoothDevice r9) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.BluetoothUtils.getBtClassDrawableWithDescription(android.content.Context, com.android.settingslib.bluetooth.CachedBluetoothDevice):android.util.Pair");
    }

    public static Pair getBtDrawableWithDescription(Context context, CachedBluetoothDevice cachedBluetoothDevice) {
        byte[] metadata;
        Pair btClassDrawableWithDescription = getBtClassDrawableWithDescription(context, cachedBluetoothDevice);
        BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bt_nearby_icon_size);
        Resources resources = context.getResources();
        if (isAdvancedDetailsHeader(bluetoothDevice)) {
            String str = (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(5)) == null) ? null : new String(metadata);
            Uri uri = str != null ? Uri.parse(str) : null;
            if (uri == null) {
                return new Pair(context.getDrawable(R.drawable.ic_earbuds_advanced), (String) btClassDrawableWithDescription.second);
            }
            try {
                context.getContentResolver().takePersistableUriPermission(uri, 1);
            } catch (SecurityException e) {
                Log.e("BluetoothUtils", "Failed to take persistable permission for: " + uri, e);
            }
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
                if (bitmap != null) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, dimensionPixelSize, dimensionPixelSize, false);
                    bitmap.recycle();
                    return new Pair(new BitmapDrawable(resources, bitmapCreateScaledBitmap), (String) btClassDrawableWithDescription.second);
                }
            } catch (IOException e2) {
                Log.e("BluetoothUtils", "Failed to get drawable for: " + uri, e2);
            } catch (SecurityException e3) {
                Log.e("BluetoothUtils", "Failed to get permission for: " + uri, e3);
            }
        }
        return new Pair((Drawable) btClassDrawableWithDescription.first, (String) btClassDrawableWithDescription.second);
    }

    public static String getFastPairCustomizedField(BluetoothDevice bluetoothDevice, String str) {
        byte[] metadata;
        String str2 = (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(25)) == null) ? null : new String(metadata);
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb = new StringBuilder();
            Locale locale = Locale.ENGLISH;
            sb.append("<" + str + ">");
            sb.append("(.*?)");
            sb.append("</" + str + ">");
            Matcher matcher = Pattern.compile(sb.toString()).matcher(str2);
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static int getGroupId(CachedBluetoothDevice cachedBluetoothDevice) {
        if (cachedBluetoothDevice == null) {
            return -1;
        }
        int i = cachedBluetoothDevice.mGroupId;
        String anonymizedAddress = cachedBluetoothDevice.mDevice.getAnonymizedAddress();
        if (i != -1) {
            FragmentManagerViewModel$$ExternalSyntheticOutline0.m("getGroupId by CSIP profile for device: ", anonymizedAddress, "BluetoothUtils");
            return i;
        }
        for (LocalBluetoothProfile localBluetoothProfile : cachedBluetoothDevice.getProfiles()) {
            if (localBluetoothProfile instanceof LeAudioProfile) {
                FragmentManagerViewModel$$ExternalSyntheticOutline0.m("getGroupId by LEA profile for device: ", anonymizedAddress, "BluetoothUtils");
                BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
                BluetoothLeAudio bluetoothLeAudio = ((LeAudioProfile) localBluetoothProfile).mService;
                if (bluetoothLeAudio == null) {
                    return -1;
                }
                return bluetoothLeAudio.getGroupId(bluetoothDevice);
            }
        }
        FragmentManagerViewModel$$ExternalSyntheticOutline0.m("getGroupId return invalid id for device: ", anonymizedAddress, "BluetoothUtils");
        return -1;
    }

    public static int getIntMetaData(BluetoothDevice bluetoothDevice, int i) {
        byte[] metadata;
        if (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(i)) == null) {
            return -1;
        }
        try {
            return Integer.parseInt(new String(metadata));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.android.settingslib.bluetooth.CachedBluetoothDevice getSecondaryDeviceForBroadcast(com.android.settingslib.bluetooth.LocalBluetoothManager r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L4
            goto L5d
        L4:
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r1 = r7.mProfileManager
            com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast r2 = r1.mLeAudioBroadcast
            if (r2 == 0) goto L5d
            boolean r2 = r2.isEnabled(r0)
            if (r2 != 0) goto L11
            goto L5d
        L11:
            com.android.settingslib.bluetooth.LeAudioProfile r2 = r1.mLeAudioProfile
            r3 = -1
            if (r2 != 0) goto L1f
            java.lang.String r2 = "BluetoothUtils"
            java.lang.String r4 = "getPrimaryGroupIdForBroadcast: profile is null"
            android.util.Log.d(r2, r4)
        L1d:
            r2 = r3
            goto L2f
        L1f:
            android.bluetooth.BluetoothLeAudio r2 = r2.mService
            if (r2 != 0) goto L2b
            java.lang.String r2 = "LeAudioProfile"
            java.lang.String r4 = "Proxy not attached to service. Cannot get fallback group."
            android.util.Log.w(r2, r4)
            goto L1d
        L2b:
            int r2 = r2.getBroadcastToUnicastFallbackGroup()
        L2f:
            if (r2 != r3) goto L32
            goto L5d
        L32:
            com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant r1 = r1.mLeAudioBroadcastAssistant
            com.android.settingslib.bluetooth.CachedBluetoothDeviceManager r4 = r7.mCachedDeviceManager
            java.util.List r1 = r1.getAllConnectedDevices()
            java.util.Iterator r1 = r1.iterator()
        L3e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L5d
            java.lang.Object r5 = r1.next()
            android.bluetooth.BluetoothDevice r5 = (android.bluetooth.BluetoothDevice) r5
            com.android.settingslib.bluetooth.CachedBluetoothDevice r5 = r4.findDevice(r5)
            boolean r6 = hasConnectedBroadcastSource(r5, r7)
            if (r6 == 0) goto L3e
            int r6 = getGroupId(r5)
            if (r6 == r3) goto L3e
            if (r6 == r2) goto L3e
            return r5
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.BluetoothUtils.getSecondaryDeviceForBroadcast(com.android.settingslib.bluetooth.LocalBluetoothManager):com.android.settingslib.bluetooth.CachedBluetoothDevice");
    }

    public static boolean hasConnectedBroadcastSource(CachedBluetoothDevice cachedBluetoothDevice, LocalBluetoothManager localBluetoothManager) {
        if (cachedBluetoothDevice == null) {
            return false;
        }
        if (hasConnectedBroadcastSourceForBtDevice(cachedBluetoothDevice.mDevice, localBluetoothManager)) {
            Log.d("BluetoothUtils", "Lead device has connected broadcast source, device = " + cachedBluetoothDevice.mDevice.getAnonymizedAddress());
            return true;
        }
        for (CachedBluetoothDevice cachedBluetoothDevice2 : cachedBluetoothDevice.mMemberDevices) {
            if (hasConnectedBroadcastSourceForBtDevice(cachedBluetoothDevice2.mDevice, localBluetoothManager)) {
                Log.d("BluetoothUtils", "Member device has connected broadcast source, device = " + cachedBluetoothDevice2.mDevice.getAnonymizedAddress());
                return true;
            }
        }
        return false;
    }

    public static boolean hasConnectedBroadcastSourceForBtDevice(BluetoothDevice bluetoothDevice, LocalBluetoothManager localBluetoothManager) {
        List allSources;
        if (localBluetoothManager == null) {
            Log.d("BluetoothUtils", "Skip check hasConnectedBroadcastSourceForBtDevice due to arg is null");
            return false;
        }
        LocalBluetoothProfileManager localBluetoothProfileManager = localBluetoothManager.mProfileManager;
        LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = localBluetoothProfileManager.mLeAudioBroadcastAssistant;
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = localBluetoothProfileManager.mLeAudioBroadcast;
        if (bluetoothDevice == null || localBluetoothLeBroadcastAssistant == null || localBluetoothLeBroadcast == null) {
            Log.d("BluetoothUtils", "Skip check hasActiveLocalBroadcastSourceForBtDevice due to arg is null");
            return false;
        }
        Log.d("LocalBluetoothLeBroadcastAssistant", "getAllSources()");
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = localBluetoothLeBroadcastAssistant.mService;
        if (bluetoothLeBroadcastAssistant == null) {
            Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
            allSources = new ArrayList();
        } else {
            allSources = bluetoothLeBroadcastAssistant.getAllSources(bluetoothDevice);
        }
        int i = localBluetoothLeBroadcast.mBroadcastId;
        if (!allSources.isEmpty() && i != -1) {
            Stream stream = allSources.stream();
            BluetoothUtils$$ExternalSyntheticLambda8 bluetoothUtils$$ExternalSyntheticLambda8 = new BluetoothUtils$$ExternalSyntheticLambda8();
            bluetoothUtils$$ExternalSyntheticLambda8.f$0 = i;
            VarHandle.storeStoreFence();
            if (stream.anyMatch(bluetoothUtils$$ExternalSyntheticLambda8)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isActiveMediaDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        return cachedBluetoothDevice.isActiveDevice(2) || cachedBluetoothDevice.isActiveDevice(1) || cachedBluetoothDevice.isActiveDevice(21) || cachedBluetoothDevice.isActiveDevice(22);
    }

    public static boolean isAdvancedDetailsHeader(BluetoothDevice bluetoothDevice) {
        byte[] metadata;
        if (!DeviceConfig.getBoolean("settings_ui", "bt_advanced_header_enabled", true)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: advancedEnabled is false");
            return false;
        }
        if (getBooleanMetaData(bluetoothDevice)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: untetheredHeadset is true");
            return true;
        }
        String str = (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(5)) == null) ? null : new String(metadata);
        if ((str != null ? Uri.parse(str) : null) == null) {
            return false;
        }
        Log.d("BluetoothUtils", "isAdvancedDetailsHeader is true with main icon uri");
        return true;
    }

    public static boolean isAudioSharingSupported() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            String str = (String) BluetoothProperties.le_audio_dynamic_switcher_mode().orElse("none");
            ImmutableSet immutableSetConstruct = ImmutableSet.construct(2, "disabled", "unicast");
            int iIsLeAudioBroadcastSourceSupported = defaultAdapter.isLeAudioBroadcastSourceSupported();
            int iIsLeAudioBroadcastAssistantSupported = defaultAdapter.isLeAudioBroadcastAssistantSupported();
            if (iIsLeAudioBroadcastSourceSupported == 10 || (iIsLeAudioBroadcastSourceSupported == 1 && ((Boolean) BluetoothProperties.isProfileBapBroadcastSourceEnabled().orElse(Boolean.FALSE)).booleanValue() && !immutableSetConstruct.contains(str))) {
                if (iIsLeAudioBroadcastAssistantSupported != 10) {
                    if (iIsLeAudioBroadcastAssistantSupported == 1 && ((Boolean) BluetoothProperties.isProfileBapBroadcastAssistEnabled().orElse(Boolean.FALSE)).booleanValue()) {
                        if (!immutableSetConstruct.contains(str)) {
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (IllegalStateException e) {
            Log.d("BluetoothUtils", "Fail to check isAudioSharingSupported, e = ", e);
            return false;
        }
    }

    public static boolean isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, LocalBluetoothManager localBluetoothManager) {
        int i = 0;
        LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = (LocalBluetoothLeBroadcastAssistant) Optional.ofNullable(localBluetoothManager).map(new BluetoothUtils$$ExternalSyntheticLambda1(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(3)).orElse(null);
        LeAudioProfile leAudioProfile = (LeAudioProfile) Optional.ofNullable(localBluetoothManager).map(new BluetoothUtils$$ExternalSyntheticLambda1(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(4)).orElse(null);
        CachedBluetoothDeviceManager cachedBluetoothDeviceManager = (CachedBluetoothDeviceManager) Optional.ofNullable(localBluetoothManager).map(new BluetoothUtils$$ExternalSyntheticLambda1(5)).orElse(null);
        if (localBluetoothLeBroadcastAssistant != null && leAudioProfile != null && cachedBluetoothDeviceManager != null && !isBroadcasting(localBluetoothManager)) {
            Stream stream = localBluetoothLeBroadcastAssistant.getAllConnectedDevices().stream();
            BluetoothUtils$$ExternalSyntheticLambda6 bluetoothUtils$$ExternalSyntheticLambda6 = new BluetoothUtils$$ExternalSyntheticLambda6();
            bluetoothUtils$$ExternalSyntheticLambda6.f$0 = cachedBluetoothDeviceManager;
            VarHandle.storeStoreFence();
            int i2 = 2;
            Set set = (Set) stream.map(bluetoothUtils$$ExternalSyntheticLambda6).filter(new BluetoothUtils$$ExternalSyntheticLambda7(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(i2)).collect(Collectors.toSet());
            Stream stream2 = leAudioProfile.getActiveDevices().stream();
            BluetoothUtils$$ExternalSyntheticLambda6 bluetoothUtils$$ExternalSyntheticLambda62 = new BluetoothUtils$$ExternalSyntheticLambda6();
            bluetoothUtils$$ExternalSyntheticLambda62.f$0 = cachedBluetoothDeviceManager;
            VarHandle.storeStoreFence();
            Set set2 = (Set) stream2.map(bluetoothUtils$$ExternalSyntheticLambda62).filter(new BluetoothUtils$$ExternalSyntheticLambda7(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(i2)).collect(Collectors.toSet());
            int groupId = getGroupId(cachedBluetoothDevice);
            if (set2.size() == 1 && !set2.contains(Integer.valueOf(groupId)) && set.size() == 2 && set.contains(Integer.valueOf(groupId))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAvailableHearingDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        if (!isDeviceConnected(cachedBluetoothDevice) || !cachedBluetoothDevice.isConnectedHearingAidDevice()) {
            return false;
        }
        Log.d("BluetoothUtils", "isFilterMatched() device : " + cachedBluetoothDevice.getName() + ", the profile is connected.");
        return true;
    }

    public static boolean isAvailableMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, boolean z) {
        A2dpProfile a2dpProfile;
        char c = z ? (char) 1 : (char) 2;
        if (isDeviceConnected(cachedBluetoothDevice)) {
            if (!cachedBluetoothDevice.isConnectedAshaHearingAidDevice() && !cachedBluetoothDevice.isConnectedLeAudioDevice()) {
                if (c != 1) {
                    return c == 2 && (a2dpProfile = cachedBluetoothDevice.mProfileManager.mA2dpProfile) != null && a2dpProfile.getConnectionStatus(cachedBluetoothDevice.mDevice) == 2;
                }
                HeadsetProfile headsetProfile = cachedBluetoothDevice.mProfileManager.mHeadsetProfile;
                return headsetProfile != null && headsetProfile.getConnectionStatus(cachedBluetoothDevice.mDevice) == 2;
            }
            Log.d("BluetoothUtils", "isFilterMatched() device : " + cachedBluetoothDevice.getName() + ", the profile is connected.");
            return true;
        }
        return false;
    }

    public static boolean isBroadcasting(LocalBluetoothManager localBluetoothManager) {
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast;
        return (localBluetoothManager == null || (localBluetoothLeBroadcast = localBluetoothManager.mProfileManager.mLeAudioBroadcast) == null || !localBluetoothLeBroadcast.isEnabled(null)) ? false : true;
    }

    public static boolean isDeviceConnected(CachedBluetoothDevice cachedBluetoothDevice) {
        if (cachedBluetoothDevice == null) {
            return false;
        }
        BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
        return bluetoothDevice.getBondState() == 12 && bluetoothDevice.isConnected();
    }

    public static boolean isExclusivelyManagedBluetoothDevice(Context context, BluetoothDevice bluetoothDevice) {
        String str;
        boolean z;
        byte[] metadata = bluetoothDevice.getMetadata(29);
        if (metadata == null) {
            Log.d("BluetoothUtils", "Bluetooth device " + bluetoothDevice.getName() + " doesn't have exclusive manager");
            str = null;
        } else {
            str = new String(metadata);
        }
        if (str == null) {
            return false;
        }
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
        if (componentNameUnflattenFromString != null) {
            str = componentNameUnflattenFromString.getPackageName();
        }
        try {
            z = context.getPackageManager().getApplicationInfo(str, 0).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("Package ", str, " is not installed/enabled", "BluetoothUtils");
            z = false;
        }
        if (!z) {
            return false;
        }
        FragmentManagerViewModel$$ExternalSyntheticOutline0.m("Found exclusively managed app ", str, "BluetoothUtils");
        return true;
    }
}
