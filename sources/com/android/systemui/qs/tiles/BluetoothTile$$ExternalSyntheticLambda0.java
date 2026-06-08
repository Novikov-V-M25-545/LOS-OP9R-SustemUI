package com.android.systemui.qs.tiles;

import com.android.systemui.animation.Expandable;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsViewModel;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothTile f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BluetoothTile$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BluetoothTile bluetoothTile = this.f$0;
                Consumer consumer = (Consumer) this.f$1;
                BluetoothTile$$ExternalSyntheticLambda5 bluetoothTile$$ExternalSyntheticLambda5 = new BluetoothTile$$ExternalSyntheticLambda5();
                bluetoothTile$$ExternalSyntheticLambda5.f$0 = bluetoothTile;
                VarHandle.storeStoreFence();
                BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = (BluetoothDetailsContentViewModel) bluetoothTile.mDetailsContentViewModel.get();
                BluetoothDetailsViewModel bluetoothDetailsViewModel = new BluetoothDetailsViewModel();
                bluetoothDetailsViewModel.onSettingsClick = bluetoothTile$$ExternalSyntheticLambda5;
                bluetoothDetailsViewModel.detailsContentViewModel = bluetoothDetailsContentViewModel;
                VarHandle.storeStoreFence();
                consumer.accept(bluetoothDetailsViewModel);
                break;
            default:
                BluetoothTile bluetoothTile2 = this.f$0;
                Expandable expandable = (Expandable) this.f$1;
                if (!((FeatureFlagsClassicDebug) bluetoothTile2.mFeatureFlags).isEnabledInternal(Flags.BLUETOOTH_QS_TILE_DIALOG)) {
                    bluetoothTile2.toggleBluetooth();
                } else {
                    ((BluetoothDetailsContentViewModel) bluetoothTile2.mDetailsContentViewModel.get()).showDialog(expandable);
                }
                break;
        }
    }
}
