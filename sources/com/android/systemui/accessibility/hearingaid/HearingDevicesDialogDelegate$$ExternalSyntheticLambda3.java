package com.android.systemui.accessibility.hearingaid;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ HearingDevicesDialogDelegate$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
                CachedBluetoothDevice activeHearingDevice = HearingDevicesDialogDelegate.getActiveHearingDevice((List) this.f$1);
                HearingDevicesPresetsController hearingDevicesPresetsController = hearingDevicesDialogDelegate.mPresetController;
                int i = 0;
                if (hearingDevicesPresetsController != null) {
                    if (activeHearingDevice == null || !activeHearingDevice.getProfiles().stream().anyMatch(new HearingDevicesPresetsController$$ExternalSyntheticLambda0(1))) {
                        hearingDevicesPresetsController.mDevice = null;
                    } else {
                        hearingDevicesPresetsController.mDevice = activeHearingDevice;
                    }
                    hearingDevicesPresetsController.refreshPresetInfo();
                    hearingDevicesDialogDelegate.mPresetLayout.setVisibility(hearingDevicesDialogDelegate.mPresetController.isPresetControlAvailable() ? 0 : 8);
                }
                HearingDevicesInputRoutingController hearingDevicesInputRoutingController = hearingDevicesDialogDelegate.mInputRoutingController;
                if (hearingDevicesInputRoutingController != null) {
                    hearingDevicesInputRoutingController.cachedDevice = activeHearingDevice;
                    HearingDevicesDialogDelegate$$ExternalSyntheticLambda9 hearingDevicesDialogDelegate$$ExternalSyntheticLambda9 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda9(i);
                    hearingDevicesDialogDelegate$$ExternalSyntheticLambda9.f$0 = hearingDevicesDialogDelegate;
                    VarHandle.storeStoreFence();
                    BuildersKt.launch$default(hearingDevicesInputRoutingController.bgCoroutineScope, null, null, new HearingDevicesInputRoutingController$isInputRoutingControlAvailable$1(hearingDevicesInputRoutingController, hearingDevicesDialogDelegate$$ExternalSyntheticLambda9, null), 3);
                }
                AmbientVolumeUiController ambientVolumeUiController = hearingDevicesDialogDelegate.mAmbientUiController;
                if (ambientVolumeUiController != null) {
                    ambientVolumeUiController.loadDevice(activeHearingDevice);
                }
                break;
            case 1:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate2 = this.f$0;
                List list = (List) this.f$1;
                HearingDevicesListAdapter hearingDevicesListAdapter = hearingDevicesDialogDelegate2.mDeviceListAdapter;
                if (hearingDevicesListAdapter != null) {
                    hearingDevicesListAdapter.mItemList.clear();
                    hearingDevicesListAdapter.mItemList.addAll(list);
                    hearingDevicesListAdapter.notifyDataSetChanged();
                }
                break;
            default:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate3 = this.f$0;
                SystemUIDialog systemUIDialog = (SystemUIDialog) this.f$1;
                List hearingDeviceItemList = hearingDevicesDialogDelegate3.getHearingDeviceItemList();
                CachedBluetoothDevice activeHearingDevice2 = HearingDevicesDialogDelegate.getActiveHearingDevice(hearingDeviceItemList);
                hearingDevicesDialogDelegate3.mLocalBluetoothManager.mEventManager.registerCallback(hearingDevicesDialogDelegate3);
                Executor executor = hearingDevicesDialogDelegate3.mMainExecutor;
                HearingDevicesDialogDelegate$$ExternalSyntheticLambda4 hearingDevicesDialogDelegate$$ExternalSyntheticLambda4 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda4();
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$0 = hearingDevicesDialogDelegate3;
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$1 = systemUIDialog;
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$2 = hearingDeviceItemList;
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$3 = activeHearingDevice2;
                VarHandle.storeStoreFence();
                executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda4);
                break;
        }
    }
}
