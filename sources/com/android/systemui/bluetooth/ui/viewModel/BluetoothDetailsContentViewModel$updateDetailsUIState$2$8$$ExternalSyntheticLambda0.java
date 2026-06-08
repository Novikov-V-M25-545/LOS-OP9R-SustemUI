package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Intent;
import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager;
import com.android.systemui.bluetooth.qsdialog.DeviceItemClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothDetailsContentViewModel$updateDetailsUIState$2$8$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BluetoothDetailsContentViewModel f$0;
    public /* synthetic */ DeviceItemClick f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = this.f$0;
        DeviceItemClick deviceItemClick = this.f$1;
        Intent intent = (Intent) obj;
        BluetoothDetailsContentManager bluetoothDetailsContentManager = bluetoothDetailsContentViewModel.contentManager;
        if (bluetoothDetailsContentManager == null) {
            bluetoothDetailsContentManager = null;
        }
        bluetoothDetailsContentManager.startSettingsActivity(intent, deviceItemClick.clickedView);
        return Unit.INSTANCE;
    }
}
