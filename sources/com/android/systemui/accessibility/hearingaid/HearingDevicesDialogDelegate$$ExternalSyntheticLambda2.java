package com.android.systemui.accessibility.hearingaid;

import android.bluetooth.BluetoothHapClient;
import android.content.ContentResolver;
import android.util.ArraySet;
import android.util.Log;
import android.widget.Toast;
import com.android.settingslib.bluetooth.HapClientProfile;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda0;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda1;
import com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HearingDevicesDialogDelegate$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate = (HearingDevicesDialogDelegate) obj;
                LocalBluetoothManager localBluetoothManager = hearingDevicesDialogDelegate.mLocalBluetoothManager;
                if (localBluetoothManager != null) {
                    localBluetoothManager.mEventManager.unregisterCallback(hearingDevicesDialogDelegate);
                }
                HearingDevicesPresetsController hearingDevicesPresetsController = hearingDevicesDialogDelegate.mPresetController;
                if (hearingDevicesPresetsController != null) {
                    ((CopyOnWriteArrayList) hearingDevicesPresetsController.mProfileManager.mServiceListeners).remove(hearingDevicesPresetsController);
                    HapClientProfile hapClientProfile = hearingDevicesPresetsController.mHapClientProfile;
                    if (hapClientProfile != null) {
                        try {
                            BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
                            if (bluetoothHapClient == null) {
                                Log.w("HapClientProfile", "Proxy not attached to service. Cannot unregister callback.");
                            } else {
                                bluetoothHapClient.unregisterCallback(hearingDevicesPresetsController);
                            }
                        } catch (IllegalArgumentException e) {
                            Log.w("HearingDevicesPresetsController", "Cannot unregister callback: " + e.getMessage());
                        }
                    }
                    break;
                }
                AmbientVolumeUiController ambientVolumeUiController = hearingDevicesDialogDelegate.mAmbientUiController;
                if (ambientVolumeUiController == null || !ambientVolumeUiController.mStarted) {
                    return;
                }
                ambientVolumeUiController.mStarted = false;
                ambientVolumeUiController.mEventManager.unregisterCallback(ambientVolumeUiController);
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager = ambientVolumeUiController.mLocalDataManager;
                synchronized (hearingDeviceLocalDataManager) {
                    if (hearingDeviceLocalDataManager.mIsStarted) {
                        hearingDeviceLocalDataManager.putAmbientVolumeSettings();
                        HearingDeviceLocalDataManager.SettingsObserver settingsObserver = hearingDeviceLocalDataManager.mSettingsObserver;
                        ContentResolver contentResolver = hearingDeviceLocalDataManager.mContext.getContentResolver();
                        settingsObserver.getClass();
                        contentResolver.unregisterContentObserver(settingsObserver);
                        hearingDeviceLocalDataManager.mIsStarted = false;
                    }
                }
                Set set = ambientVolumeUiController.mCachedDevices;
                AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(2);
                ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = ambientVolumeUiController;
                VarHandle.storeStoreFence();
                ((ArraySet) set).forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
                return;
            case 1:
                AmbientVolumeUiController ambientVolumeUiController2 = ((HearingDevicesDialogDelegate) obj).mAmbientUiController;
                if (ambientVolumeUiController2.mStarted) {
                    return;
                }
                int i2 = 1;
                ambientVolumeUiController2.mStarted = true;
                ambientVolumeUiController2.mEventManager.registerCallback(ambientVolumeUiController2);
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager2 = ambientVolumeUiController2.mLocalDataManager;
                synchronized (hearingDeviceLocalDataManager2) {
                    if (!hearingDeviceLocalDataManager2.mIsStarted) {
                        hearingDeviceLocalDataManager2.mIsStarted = true;
                        hearingDeviceLocalDataManager2.getLocalDataFromSettings();
                        HearingDeviceLocalDataManager.SettingsObserver settingsObserver2 = hearingDeviceLocalDataManager2.mSettingsObserver;
                        hearingDeviceLocalDataManager2.mContext.getContentResolver().registerContentObserver(settingsObserver2.mAmbientVolumeUri, false, settingsObserver2, 0);
                    }
                }
                Set set2 = ambientVolumeUiController2.mCachedDevices;
                AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda02 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(i2);
                ambientVolumeUiController$$ExternalSyntheticLambda02.f$0 = ambientVolumeUiController2;
                VarHandle.storeStoreFence();
                ((ArraySet) set2).forEach(ambientVolumeUiController$$ExternalSyntheticLambda02);
                AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(3);
                ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = ambientVolumeUiController2;
                VarHandle.storeStoreFence();
                ambientVolumeUiController2.mContext.getMainThreadHandler().post(ambientVolumeUiController$$ExternalSyntheticLambda1);
                return;
            case 2:
                ((HearingDevicesDialogDelegate) obj).mPresetController.registerHapCallback();
                return;
            default:
                Toast.makeText(((HearingDevicesDialogDelegate.AnonymousClass1) obj).this$0.mDialog.getContext(), R.string.hearing_devices_presets_error, 0).show();
                return;
        }
    }
}
