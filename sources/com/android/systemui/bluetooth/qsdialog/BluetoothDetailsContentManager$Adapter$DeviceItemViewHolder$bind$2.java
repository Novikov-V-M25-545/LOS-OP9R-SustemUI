package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import com.android.systemui.bluetooth.qsdialog.DeviceItemClick;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 implements View.OnClickListener {
    public /* synthetic */ DeviceItem $item;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothDetailsContentManager this$0;

    public /* synthetic */ BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                StateFlowImpl stateFlowImpl = this.this$0.mutableDeviceItemClick;
                DeviceItem deviceItem = this.$item;
                view.getClass();
                stateFlowImpl.updateState(null, new DeviceItemClick(deviceItem, view, DeviceItemClick.Target.ACTION_ICON));
                break;
            default:
                StateFlowImpl stateFlowImpl2 = this.this$0.mutableDeviceItemClick;
                DeviceItem deviceItem2 = this.$item;
                view.getClass();
                stateFlowImpl2.updateState(null, new DeviceItemClick(deviceItem2, view, DeviceItemClick.Target.ENTIRE_ROW));
                this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.DEVICE_CLICKED);
                break;
        }
    }
}
