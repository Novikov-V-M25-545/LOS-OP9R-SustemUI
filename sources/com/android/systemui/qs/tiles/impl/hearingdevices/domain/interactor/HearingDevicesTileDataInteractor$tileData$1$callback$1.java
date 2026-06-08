package com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor;

import com.android.systemui.accessibility.hearingaid.HearingDevicesChecker;
import com.android.systemui.qs.tiles.impl.hearingdevices.domain.model.HearingDevicesTileModel;
import com.android.systemui.statusbar.policy.BluetoothController$Callback;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HearingDevicesTileDataInteractor$tileData$1$callback$1 implements BluetoothController$Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ HearingDevicesTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.BluetoothController$Callback
    public final void onBluetoothDevicesChanged() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        HearingDevicesChecker hearingDevicesChecker = this.this$0.hearingDevicesChecker;
        boolean zIsAnyActiveHearingDevice = hearingDevicesChecker.isAnyActiveHearingDevice();
        boolean zIsAnyPairedHearingDevice = hearingDevicesChecker.isAnyPairedHearingDevice();
        HearingDevicesTileModel hearingDevicesTileModel = new HearingDevicesTileModel();
        hearingDevicesTileModel.isAnyActiveHearingDevice = zIsAnyActiveHearingDevice;
        hearingDevicesTileModel.isAnyPairedHearingDevice = zIsAnyPairedHearingDevice;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(hearingDevicesTileModel);
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController$Callback
    public final void onBluetoothStateChange() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        HearingDevicesChecker hearingDevicesChecker = this.this$0.hearingDevicesChecker;
        boolean zIsAnyActiveHearingDevice = hearingDevicesChecker.isAnyActiveHearingDevice();
        boolean zIsAnyPairedHearingDevice = hearingDevicesChecker.isAnyPairedHearingDevice();
        HearingDevicesTileModel hearingDevicesTileModel = new HearingDevicesTileModel();
        hearingDevicesTileModel.isAnyActiveHearingDevice = zIsAnyActiveHearingDevice;
        hearingDevicesTileModel.isAnyPairedHearingDevice = zIsAnyPairedHearingDevice;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(hearingDevicesTileModel);
    }
}
