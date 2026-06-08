package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.ArraySet;
import android.util.Log;
import android.widget.LinearLayout;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout$$ExternalSyntheticLambda3;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout$$ExternalSyntheticLambda7;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider;
import com.android.wm.shell.R;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class AmbientVolumeUiController implements BluetoothCallback, CachedBluetoothDevice.Callback {
    public AmbientVolumeUi mAmbientLayout;
    public CachedBluetoothDevice mCachedDevice;
    public Context mContext;
    public BluetoothEventManager mEventManager;
    public HearingDeviceLocalDataManager mLocalDataManager;
    public AmbientVolumeController mVolumeController;
    public Set mCachedDevices = new ArraySet();
    public HashBiMap mSideToDeviceMap = HashBiMap.create();
    public Set mRangeInitializedSliderSides = new ArraySet();
    public boolean mShowUiWhenLocalDataExist = true;
    public boolean mStarted = false;

    public AmbientVolumeUiController(Context context, LocalBluetoothManager localBluetoothManager, AmbientVolumeUi ambientVolumeUi, AmbientVolumeController ambientVolumeController, HearingDeviceLocalDataManager hearingDeviceLocalDataManager) {
        this.mContext = context;
        this.mEventManager = localBluetoothManager.mEventManager;
        this.mAmbientLayout = ambientVolumeUi;
        this.mVolumeController = ambientVolumeController;
        this.mLocalDataManager = hearingDeviceLocalDataManager;
    }

    public final boolean isDeviceAmbientControlAvailable(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice.isConnected()) {
            AmbientVolumeController ambientVolumeController = this.mVolumeController;
            boolean zIsEmpty = ambientVolumeController.getAmbientControls(bluetoothDevice).isEmpty();
            boolean z = ambientVolumeController.mVolumeControlProfile.getConnectionStatus(bluetoothDevice) == 2;
            if (!zIsEmpty && z) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final boolean isDeviceMuted(BluetoothDevice bluetoothDevice) {
        Integer num = (Integer) this.mSideToDeviceMap.inverse().getOrDefault(bluetoothDevice, -1);
        int iIntValue = num.intValue();
        AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) this.mAmbientLayout;
        ?? IntValue = 2;
        if (iIntValue != 999) {
            IntValue = ((Integer) ambientVolumeLayout.mSideToMuteStateMap.getOrDefault(num, 2)).intValue();
        } else if (ambientVolumeLayout.isMutable()) {
            IntValue = ambientVolumeLayout.isMuted();
        }
        return IntValue == 1;
    }

    public final void loadDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        AmbientVolumeUi ambientVolumeUi = this.mAmbientLayout;
        Log.d("AmbientVolumeUiController", "loadDevice, device=" + cachedBluetoothDevice);
        this.mCachedDevice = cachedBluetoothDevice;
        HashBiMap hashBiMap = this.mSideToDeviceMap;
        hashBiMap.clear();
        ((ArraySet) this.mCachedDevices).clear();
        if (cachedBluetoothDevice == null || !cachedBluetoothDevice.getProfiles().stream().anyMatch(new AmbientVolumeUiController$$ExternalSyntheticLambda8())) {
            AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) ambientVolumeUi;
            ambientVolumeLayout.getClass();
            ambientVolumeLayout.setVisibility(8);
            return;
        }
        if (ExpandableControlUi.VALID_SIDES.contains(Integer.valueOf(cachedBluetoothDevice.getDeviceSide())) && cachedBluetoothDevice.mDevice.getBondState() == 12) {
            hashBiMap.put(Integer.valueOf(cachedBluetoothDevice.getDeviceSide()), cachedBluetoothDevice.mDevice);
            ((ArraySet) this.mCachedDevices).add(cachedBluetoothDevice);
        }
        for (CachedBluetoothDevice cachedBluetoothDevice2 : (HashSet) cachedBluetoothDevice.mMemberDevices) {
            if (ExpandableControlUi.VALID_SIDES.contains(Integer.valueOf(cachedBluetoothDevice2.getDeviceSide())) && cachedBluetoothDevice2.mDevice.getBondState() == 12) {
                hashBiMap.put(Integer.valueOf(cachedBluetoothDevice2.getDeviceSide()), cachedBluetoothDevice2.mDevice);
                ((ArraySet) this.mCachedDevices).add(cachedBluetoothDevice2);
            }
        }
        boolean z = hashBiMap.size > 1;
        AmbientVolumeLayout ambientVolumeLayout2 = (AmbientVolumeLayout) ambientVolumeUi;
        if (ambientVolumeLayout2.mExpandable != z) {
            ambientVolumeLayout2.mExpandable = z;
            if (!z && ambientVolumeLayout2.mExpanded) {
                ambientVolumeLayout2.mExpanded = false;
                ambientVolumeLayout2.updateExpandIcon();
                HashBiMap hashBiMap2 = ambientVolumeLayout2.mSideToSliderMap;
                AmbientVolumeLayout$$ExternalSyntheticLambda3 ambientVolumeLayout$$ExternalSyntheticLambda3 = new AmbientVolumeLayout$$ExternalSyntheticLambda3();
                ambientVolumeLayout$$ExternalSyntheticLambda3.f$0 = ambientVolumeLayout2;
                VarHandle.storeStoreFence();
                hashBiMap2.forEach(ambientVolumeLayout$$ExternalSyntheticLambda3);
                ambientVolumeLayout2.updateVolumeLevel();
            }
            ambientVolumeLayout2.updateExpandIcon();
        }
        Set setKeySet = hashBiMap.keySet();
        ambientVolumeLayout2.getClass();
        AmbientVolumeLayout$$ExternalSyntheticLambda7 ambientVolumeLayout$$ExternalSyntheticLambda7 = new AmbientVolumeLayout$$ExternalSyntheticLambda7();
        ambientVolumeLayout$$ExternalSyntheticLambda7.f$0 = ambientVolumeLayout2;
        VarHandle.storeStoreFence();
        setKeySet.forEach(ambientVolumeLayout$$ExternalSyntheticLambda7);
        ambientVolumeLayout2.createSlider(999);
        LinearLayout linearLayout = (LinearLayout) ambientVolumeLayout2.requireViewById(R.id.ambient_control_container);
        linearLayout.removeAllViews();
        if (!ambientVolumeLayout2.mSideToSliderMap.isEmpty()) {
            for (Integer num : ExpandableControlUi.VALID_SIDES) {
                num.getClass();
                AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) ambientVolumeLayout2.mSideToSliderMap.get(num);
                if (ambientVolumeSlider != null) {
                    linearLayout.addView(ambientVolumeSlider);
                }
            }
        }
        HashBiMap hashBiMap3 = ambientVolumeLayout2.mSideToSliderMap;
        AmbientVolumeLayout$$ExternalSyntheticLambda3 ambientVolumeLayout$$ExternalSyntheticLambda32 = new AmbientVolumeLayout$$ExternalSyntheticLambda3();
        ambientVolumeLayout$$ExternalSyntheticLambda32.f$0 = ambientVolumeLayout2;
        VarHandle.storeStoreFence();
        hashBiMap3.forEach(ambientVolumeLayout$$ExternalSyntheticLambda32);
        ambientVolumeLayout2.updateVolumeLevel();
        if (this.mStarted) {
            AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(3);
            ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mContext.getMainThreadHandler().postDelayed(ambientVolumeUiController$$ExternalSyntheticLambda1, 1200L);
        }
    }

    public final void loadLocalDataToUi(BluetoothDevice bluetoothDevice) {
        HearingDeviceLocalDataManager.Data data = this.mLocalDataManager.get(bluetoothDevice);
        Log.d("AmbientVolumeUiController", "loadLocalDataToUi, data=" + data + ", device=" + bluetoothDevice);
        if (isDeviceAmbientControlAvailable(bluetoothDevice) && !isDeviceMuted(bluetoothDevice)) {
            setVolumeIfValid(((Integer) this.mSideToDeviceMap.inverse().getOrDefault(bluetoothDevice, -1)).intValue(), data.ambient);
            List list = ExpandableControlUi.VALID_SIDES;
            setVolumeIfValid(999, data.groupAmbient);
        }
        setAmbientControlExpanded(data.ambientControlExpanded);
    }

    public final void onAmbientChanged(BluetoothDevice bluetoothDevice, int i) {
        Log.d("AmbientVolumeUiController", "onAmbientChanged, value:" + i + ", device:" + bluetoothDevice);
        HearingDeviceLocalDataManager.Data data = this.mLocalDataManager.get(bluetoothDevice);
        boolean z = ((AmbientVolumeLayout) this.mAmbientLayout).mExpanded;
        if (z && data.ambient == i) {
            return;
        }
        if (z || data.groupAmbient != i) {
            AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(3);
            ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mContext.getMainThreadHandler().postDelayed(ambientVolumeUiController$$ExternalSyntheticLambda1, 1200L);
        }
    }

    public final void onCommandFailed(BluetoothDevice bluetoothDevice) {
        Log.w("AmbientVolumeUiController", "onCommandFailed, device:" + bluetoothDevice);
        AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(1);
        ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mContext.getMainThreadHandler().post(ambientVolumeUiController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        Set set = this.mCachedDevices;
        int i = 0;
        AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(i);
        ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ((ArraySet) set).forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
        AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(i);
        ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mContext.getMainThreadHandler().post(ambientVolumeUiController$$ExternalSyntheticLambda1);
    }

    public final void onDeviceLocalDataChange(String str, HearingDeviceLocalDataManager.Data data) {
        if (data == null) {
            return;
        }
        Log.d("AmbientVolumeUiController", "onDeviceLocalDataChange, address:" + str + ", data:" + data);
        for (BluetoothDevice bluetoothDevice : (HashBiMap.View) this.mSideToDeviceMap.values()) {
            if (bluetoothDevice.getAnonymizedAddress().equals(str)) {
                AmbientVolumeUiController$$ExternalSyntheticLambda12 ambientVolumeUiController$$ExternalSyntheticLambda12 = new AmbientVolumeUiController$$ExternalSyntheticLambda12();
                ambientVolumeUiController$$ExternalSyntheticLambda12.f$0 = this;
                ambientVolumeUiController$$ExternalSyntheticLambda12.f$1 = bluetoothDevice;
                VarHandle.storeStoreFence();
                this.mContext.getMainThreadHandler().post(ambientVolumeUiController$$ExternalSyntheticLambda12);
                return;
            }
        }
    }

    public final void onMuteChanged(BluetoothDevice bluetoothDevice, int i) {
        Log.d("AmbientVolumeUiController", "onMuteChanged, mute:" + i + ", device:" + bluetoothDevice);
        boolean zIsMuted = ((AmbientVolumeLayout) this.mAmbientLayout).isMuted();
        if (zIsMuted && i == 1) {
            return;
        }
        if (zIsMuted || i != 0) {
            AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(3);
            ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mContext.getMainThreadHandler().postDelayed(ambientVolumeUiController$$ExternalSyntheticLambda1, 1200L);
        }
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        if (i2 == 23 && i == 2 && ((ArraySet) this.mCachedDevices).contains(cachedBluetoothDevice)) {
            AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(3);
            ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mContext.getMainThreadHandler().postDelayed(ambientVolumeUiController$$ExternalSyntheticLambda1, 1000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void refresh() {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController.refresh():void");
    }

    public final void setAmbientControlExpanded(boolean z) {
        AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) this.mAmbientLayout;
        if (ambientVolumeLayout.mExpanded != z) {
            ambientVolumeLayout.mExpanded = z;
            ambientVolumeLayout.updateExpandIcon();
            HashBiMap hashBiMap = ambientVolumeLayout.mSideToSliderMap;
            AmbientVolumeLayout$$ExternalSyntheticLambda3 ambientVolumeLayout$$ExternalSyntheticLambda3 = new AmbientVolumeLayout$$ExternalSyntheticLambda3();
            ambientVolumeLayout$$ExternalSyntheticLambda3.f$0 = ambientVolumeLayout;
            VarHandle.storeStoreFence();
            hashBiMap.forEach(ambientVolumeLayout$$ExternalSyntheticLambda3);
            ambientVolumeLayout.updateVolumeLevel();
        }
        HashBiMap hashBiMap2 = this.mSideToDeviceMap;
        AmbientVolumeUiController$$ExternalSyntheticLambda13 ambientVolumeUiController$$ExternalSyntheticLambda13 = new AmbientVolumeUiController$$ExternalSyntheticLambda13();
        ambientVolumeUiController$$ExternalSyntheticLambda13.f$0 = this;
        ambientVolumeUiController$$ExternalSyntheticLambda13.f$1 = z;
        VarHandle.storeStoreFence();
        hashBiMap2.forEach(ambientVolumeUiController$$ExternalSyntheticLambda13);
        this.mLocalDataManager.flush();
    }

    public final void setVolumeIfValid(int i, int i2) {
        HearingDeviceLocalDataManager hearingDeviceLocalDataManager = this.mLocalDataManager;
        HashBiMap hashBiMap = this.mSideToDeviceMap;
        int i3 = HearingDeviceLocalDataManager.Data.$r8$clinit;
        if (i2 == Integer.MIN_VALUE) {
            return;
        }
        if (!((ArraySet) this.mRangeInitializedSliderSides).contains(Integer.valueOf(i))) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "the slider is not initialized yet, skip set volume on side=", "AmbientVolumeUiController");
            return;
        }
        AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) this.mAmbientLayout;
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) ambientVolumeLayout.mSideToSliderMap.get(Integer.valueOf(i));
        if (ambientVolumeSlider != null) {
            float f = i2;
            if (ambientVolumeSlider.mSlider.getValue() != f) {
                ambientVolumeSlider.mSlider.setValue(f);
                ambientVolumeLayout.updateVolumeLevel();
            }
        }
        List list = ExpandableControlUi.VALID_SIDES;
        if (i == 999) {
            AmbientVolumeUiController$$ExternalSyntheticLambda11 ambientVolumeUiController$$ExternalSyntheticLambda11 = new AmbientVolumeUiController$$ExternalSyntheticLambda11(0);
            ambientVolumeUiController$$ExternalSyntheticLambda11.f$0 = this;
            ambientVolumeUiController$$ExternalSyntheticLambda11.f$1 = i2;
            VarHandle.storeStoreFence();
            hashBiMap.forEach(ambientVolumeUiController$$ExternalSyntheticLambda11);
        } else {
            hearingDeviceLocalDataManager.updateAmbient((BluetoothDevice) hashBiMap.get(Integer.valueOf(i)), i2);
        }
        hearingDeviceLocalDataManager.flush();
    }
}
