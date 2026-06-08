package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothCsipSetCoordinator;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothUuid;
import android.content.Context;
import android.os.ParcelUuid;
import android.os.UserManager;
import android.util.Log;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CsipDeviceManager {
    public LocalBluetoothManager mBtManager;
    public List mCachedDevices;
    public Context mContext;

    public static boolean isDeviceConnected(CachedBluetoothDevice cachedBluetoothDevice) {
        if (cachedBluetoothDevice == null) {
            return false;
        }
        BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
        return cachedBluetoothDevice.isConnected() && bluetoothDevice.getBondState() == 12 && bluetoothDevice.isConnected();
    }

    public static boolean isValidGroupId(int i) {
        return i != -1;
    }

    public static void log(String str) {
        Log.d("CsipDeviceManager", str);
    }

    public boolean addMemberDevicesIntoMainDevice(int i, CachedBluetoothDevice cachedBluetoothDevice) {
        boolean z;
        LocalBluetoothManager localBluetoothManager = this.mBtManager;
        LocalBluetoothProfileManager localBluetoothProfileManager = localBluetoothManager.mProfileManager;
        BluetoothEventManager bluetoothEventManager = localBluetoothManager.mEventManager;
        if (cachedBluetoothDevice == null) {
            log("addMemberDevicesIntoMainDevice: No main device. Do nothing.");
            return false;
        }
        BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
        CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice = findMainDevice(cachedBluetoothDevice);
        int i2 = 1;
        if (cachedBluetoothDeviceFindMainDevice == null) {
            z = false;
        } else {
            log("addMemberDevicesIntoMainDevice: The PreferredMainDevice have the mainDevice. Do switch relationship between the mainDeviceOfPreferredMainDevice and PreferredMainDevice");
            bluetoothEventManager.dispatchDeviceRemoved(cachedBluetoothDeviceFindMainDevice);
            cachedBluetoothDeviceFindMainDevice.switchMemberDeviceContent(cachedBluetoothDevice);
            cachedBluetoothDeviceFindMainDevice.refresh();
            bluetoothEventManager.dispatchDeviceAdded(cachedBluetoothDeviceFindMainDevice);
            z = true;
        }
        Stream stream = this.mCachedDevices.stream();
        CsipDeviceManager$$ExternalSyntheticLambda0 csipDeviceManager$$ExternalSyntheticLambda0 = new CsipDeviceManager$$ExternalSyntheticLambda0();
        csipDeviceManager$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        List<CachedBluetoothDevice> list = (List) stream.filter(csipDeviceManager$$ExternalSyntheticLambda0).collect(Collectors.toList());
        boolean z2 = list.size() > 1;
        CachedBluetoothDevice cachedBluetoothDeviceFindDevice = localBluetoothManager.mCachedDeviceManager.findDevice(bluetoothDevice);
        if (z2) {
            log("addMemberDevicesIntoMainDevice: haveMultiMainDevicesInAllOfDevicesList. Combine them and also keep the preferred main device as main device.");
            for (CachedBluetoothDevice cachedBluetoothDevice2 : list) {
                BluetoothDevice bluetoothDevice2 = cachedBluetoothDevice2.mDevice;
                if (bluetoothDevice2 != null && !bluetoothDevice2.equals(bluetoothDevice)) {
                    HashSet<CachedBluetoothDevice> hashSet = (HashSet) cachedBluetoothDevice2.mMemberDevices;
                    for (CachedBluetoothDevice cachedBluetoothDevice3 : hashSet) {
                        if (!cachedBluetoothDevice3.equals(cachedBluetoothDeviceFindDevice)) {
                            cachedBluetoothDeviceFindDevice.addMemberDevice(cachedBluetoothDevice3);
                        }
                    }
                    hashSet.clear();
                    cachedBluetoothDeviceFindDevice.addMemberDevice(cachedBluetoothDevice2);
                    this.mCachedDevices.remove(cachedBluetoothDevice2);
                    bluetoothEventManager.dispatchDeviceRemoved(cachedBluetoothDevice2);
                    cachedBluetoothDeviceFindDevice.refresh();
                    z = true;
                }
            }
            if (BluetoothUtils.isAudioSharingSupported()) {
                UserManager userManager = (UserManager) this.mContext.getSystemService(UserManager.class);
                if (userManager != null && userManager.isManagedProfile()) {
                    log("addMemberDevicesIntoMainDevice: skip sync source for work profile");
                } else if (BluetoothUtils.isBroadcasting(localBluetoothManager) && BluetoothUtils.hasConnectedBroadcastSource(cachedBluetoothDeviceFindDevice, localBluetoothManager)) {
                    LocalBluetoothLeBroadcast localBluetoothLeBroadcast = localBluetoothProfileManager.mLeAudioBroadcast;
                    BluetoothLeBroadcastMetadata latestBluetoothLeBroadcastMetadata = localBluetoothLeBroadcast == null ? null : localBluetoothLeBroadcast.getLatestBluetoothLeBroadcastMetadata();
                    LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = localBluetoothProfileManager.mLeAudioBroadcastAssistant;
                    if (latestBluetoothLeBroadcastMetadata != null && localBluetoothLeBroadcastAssistant != null) {
                        log("addMemberDevicesIntoMainDevice: sync audio sharing source after combining the top level devices.");
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(cachedBluetoothDeviceFindDevice);
                        hashSet2.addAll(cachedBluetoothDeviceFindDevice.mMemberDevices);
                        Stream map = hashSet2.stream().map(new CachedBluetoothDevice$$ExternalSyntheticLambda0(0));
                        CsipDeviceManager$$ExternalSyntheticLambda3 csipDeviceManager$$ExternalSyntheticLambda3 = new CsipDeviceManager$$ExternalSyntheticLambda3(i2);
                        csipDeviceManager$$ExternalSyntheticLambda3.f$0 = this;
                        VarHandle.storeStoreFence();
                        for (BluetoothDevice bluetoothDevice3 : (Set) map.filter(csipDeviceManager$$ExternalSyntheticLambda3).collect(Collectors.toSet())) {
                            log("addMemberDevicesIntoMainDevice: sync audio sharing source to " + bluetoothDevice3.getAnonymizedAddress());
                            if (localBluetoothLeBroadcastAssistant.getConnectionStatus(bluetoothDevice3) == 2) {
                                localBluetoothLeBroadcastAssistant.addSource(bluetoothDevice3, latestBluetoothLeBroadcastMetadata);
                            }
                        }
                    }
                }
            } else {
                log("addMemberDevicesIntoMainDevice: skip sync source, flag disabled");
            }
        }
        if (z) {
            log("addMemberDevicesIntoMainDevice: After changed, CachedBluetoothDevice list: " + this.mCachedDevices);
        }
        return z;
    }

    public final CachedBluetoothDevice findMainDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        for (CachedBluetoothDevice cachedBluetoothDevice2 : this.mCachedDevices) {
            if (isValidGroupId(cachedBluetoothDevice2.mGroupId)) {
                Set set = cachedBluetoothDevice2.mMemberDevices;
                if (set.isEmpty()) {
                    continue;
                } else {
                    for (CachedBluetoothDevice cachedBluetoothDevice3 : (HashSet) set) {
                        if (cachedBluetoothDevice3 != null && cachedBluetoothDevice3.equals(cachedBluetoothDevice)) {
                            return cachedBluetoothDevice2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final int getBaseGroupId(BluetoothDevice bluetoothDevice) {
        CsipSetCoordinatorProfile csipSetCoordinatorProfile = this.mBtManager.mProfileManager.mCsipSetCoordinatorProfile;
        if (csipSetCoordinatorProfile == null) {
            return -1;
        }
        BluetoothCsipSetCoordinator bluetoothCsipSetCoordinator = csipSetCoordinatorProfile.mService;
        Map groupUuidMapByDevice = (bluetoothCsipSetCoordinator == null || bluetoothDevice == null) ? null : bluetoothCsipSetCoordinator.getGroupUuidMapByDevice(bluetoothDevice);
        if (groupUuidMapByDevice == null) {
            return -1;
        }
        for (Map.Entry entry : groupUuidMapByDevice.entrySet()) {
            if (((ParcelUuid) entry.getValue()).equals(BluetoothUuid.CAP)) {
                return ((Integer) entry.getKey()).intValue();
            }
        }
        return -1;
    }

    public List getGroupDevicesFromAllOfDevicesList(int i) {
        ArrayList arrayList = new ArrayList();
        if (isValidGroupId(i)) {
            for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
                if (i == cachedBluetoothDevice.mGroupId) {
                    arrayList.add(cachedBluetoothDevice);
                    arrayList.addAll(cachedBluetoothDevice.mMemberDevices);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.android.settingslib.bluetooth.CachedBluetoothDevice getPreferredMainDevice(int r7, java.util.List r8) {
        /*
            r6 = this;
            r0 = 0
            if (r8 == 0) goto Lc6
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto Lb
            goto Lc6
        Lb:
            java.util.stream.Stream r1 = r8.stream()
            com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1 r2 = new com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1
            r3 = 0
            r2.<init>(r3)
            java.util.stream.Stream r1 = r1.filter(r2)
            com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1 r2 = new com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1
            r4 = 1
            r2.<init>(r4)
            java.util.stream.Stream r1 = r1.filter(r2)
            java.util.Optional r1 = r1.findFirst()
            java.lang.Object r1 = r1.orElse(r0)
            com.android.settingslib.bluetooth.CachedBluetoothDevice r1 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r1
            boolean r2 = isDeviceConnected(r1)
            if (r2 == 0) goto L39
            java.lang.String r6 = "getPreferredMainDevice: The connected DUAL mode device"
            log(r6)
            return r1
        L39:
            com.android.settingslib.bluetooth.LocalBluetoothManager r2 = r6.mBtManager
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r4 = r2.mProfileManager
            com.android.settingslib.bluetooth.CachedBluetoothDeviceManager r2 = r2.mCachedDeviceManager
            com.android.settingslib.bluetooth.LeAudioProfile r4 = r4.mLeAudioProfile
            if (r4 == 0) goto L54
            android.bluetooth.BluetoothLeAudio r4 = r4.mService
            if (r4 != 0) goto L4f
            java.lang.String r7 = "LeAudioProfile"
            java.lang.String r4 = "No service."
            android.util.Log.e(r7, r4)
            goto L54
        L4f:
            android.bluetooth.BluetoothDevice r7 = r4.getConnectedGroupLeadDevice(r7)
            goto L55
        L54:
            r7 = r0
        L55:
            if (r7 == 0) goto L6c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "getPreferredMainDevice: The LeadDevice from LE profile is "
            r4.<init>(r5)
            java.lang.String r5 = r7.getAnonymizedAddress()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            log(r4)
        L6c:
            if (r7 == 0) goto L73
            com.android.settingslib.bluetooth.CachedBluetoothDevice r7 = r2.findDevice(r7)
            goto L74
        L73:
            r7 = r0
        L74:
            if (r7 != 0) goto L7c
            java.lang.String r7 = "getPreferredMainDevice: The LeadDevice is not in the all of devices list"
            log(r7)
            goto L88
        L7c:
            boolean r2 = isDeviceConnected(r7)
            if (r2 == 0) goto L88
            java.lang.String r6 = "getPreferredMainDevice: The connected LeadDevice from LE profile"
            log(r6)
            return r7
        L88:
            java.util.stream.Stream r7 = r8.stream()
            com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda3 r2 = new com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda3
            r2.<init>(r3)
            r2.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.stream.Stream r6 = r7.filter(r2)
            java.util.Optional r6 = r6.findFirst()
            java.lang.Object r6 = r6.orElse(r0)
            com.android.settingslib.bluetooth.CachedBluetoothDevice r6 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r6
            if (r6 == 0) goto Lac
            java.lang.String r7 = "getPreferredMainDevice: One of the connected devices."
            log(r7)
            return r6
        Lac:
            if (r1 == 0) goto Lb4
            java.lang.String r6 = "getPreferredMainDevice: The DUAL mode device."
            log(r6)
            return r1
        Lb4:
            boolean r6 = r8.isEmpty()
            if (r6 != 0) goto Lc6
            java.lang.String r6 = "getPreferredMainDevice: One of the group devices."
            log(r6)
            java.lang.Object r6 = r8.get(r3)
            com.android.settingslib.bluetooth.CachedBluetoothDevice r6 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r6
            return r6
        Lc6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.CsipDeviceManager.getPreferredMainDevice(int, java.util.List):com.android.settingslib.bluetooth.CachedBluetoothDevice");
    }

    public final void initCsipDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        int baseGroupId = getBaseGroupId(cachedBluetoothDevice.mDevice);
        if (isValidGroupId(baseGroupId)) {
            log("initCsipDeviceIfNeeded: " + cachedBluetoothDevice + " (group: " + baseGroupId + ")");
            cachedBluetoothDevice.setGroupId(baseGroupId);
        }
    }

    public void onGroupIdChanged(int i) {
        if (isValidGroupId(i)) {
            updateRelationshipOfGroupDevices(i);
        } else {
            log("onGroupIdChanged: groupId is invalid");
        }
    }

    public final boolean setMemberDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDevice2;
        int i = cachedBluetoothDevice.mGroupId;
        if (!isValidGroupId(i)) {
            return false;
        }
        log("getCachedDevice: groupId: " + i);
        int size = ((ArrayList) this.mCachedDevices).size() - 1;
        while (true) {
            if (size < 0) {
                cachedBluetoothDevice2 = null;
                break;
            }
            cachedBluetoothDevice2 = (CachedBluetoothDevice) ((ArrayList) this.mCachedDevices).get(size);
            if (cachedBluetoothDevice2.mGroupId == i) {
                log("getCachedDevice: found cachedDevice with the groupId: " + cachedBluetoothDevice2.mDevice.getAnonymizedAddress());
                break;
            }
            size--;
        }
        log("setMemberDeviceIfNeeded, main: " + cachedBluetoothDevice2 + ", member: " + cachedBluetoothDevice);
        if (cachedBluetoothDevice2 == null) {
            return false;
        }
        cachedBluetoothDevice2.addMemberDevice(cachedBluetoothDevice);
        cachedBluetoothDevice.setName(cachedBluetoothDevice2.getName());
        return true;
    }

    public final void updateCsipDevices() {
        HashSet hashSet = new HashSet();
        for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
            if (!isValidGroupId(cachedBluetoothDevice.mGroupId)) {
                int baseGroupId = getBaseGroupId(cachedBluetoothDevice.mDevice);
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(baseGroupId, "updateCsipDevices: propose new group id ", " for device ");
                sbM.append(cachedBluetoothDevice.mDevice);
                log(sbM.toString());
                if (isValidGroupId(baseGroupId)) {
                    cachedBluetoothDevice.setGroupId(baseGroupId);
                    hashSet.add(Integer.valueOf(baseGroupId));
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            onGroupIdChanged(((Integer) it.next()).intValue());
        }
    }

    public boolean updateRelationshipOfGroupDevices(int i) {
        if (!isValidGroupId(i)) {
            log("The device is not group.");
            return false;
        }
        log("updateRelationshipOfGroupDevices: mCachedDevices list =" + this.mCachedDevices.toString());
        List groupDevicesFromAllOfDevicesList = getGroupDevicesFromAllOfDevicesList(i);
        CachedBluetoothDevice preferredMainDevice = getPreferredMainDevice(i, groupDevicesFromAllOfDevicesList);
        log("The preferredMainDevice= " + preferredMainDevice + " and the groupDevicesList of groupId= " + i + " =" + groupDevicesFromAllOfDevicesList);
        return addMemberDevicesIntoMainDevice(i, preferredMainDevice);
    }
}
