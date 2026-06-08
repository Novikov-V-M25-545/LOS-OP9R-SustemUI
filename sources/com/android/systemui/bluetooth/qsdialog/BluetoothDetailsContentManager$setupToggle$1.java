package com.android.systemui.bluetooth.qsdialog;

import android.widget.CompoundButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsContentManager$setupToggle$1 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothDetailsContentManager this$0;

    public /* synthetic */ BluetoothDetailsContentManager$setupToggle$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mutableBluetoothStateToggle.updateState(null, Boolean.valueOf(z));
                compoundButton.setEnabled(false);
                compoundButton.setAlpha(0.3f);
                this.this$0.logger.logBluetoothState(BluetoothStateStage.USER_TOGGLED, String.valueOf(z));
                this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_TOGGLE_CLICKED);
                break;
            default:
                this.this$0.mutableBluetoothAutoOnToggle.updateState(null, Boolean.valueOf(z));
                this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_AUTO_ON_TOGGLE_CLICKED);
                break;
        }
    }
}
