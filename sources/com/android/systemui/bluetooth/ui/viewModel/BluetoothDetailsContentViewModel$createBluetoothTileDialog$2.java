package com.android.systemui.bluetooth.ui.viewModel;

import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsContentViewModel$createBluetoothTileDialog$2 implements Runnable {
    public /* synthetic */ BluetoothDetailsContentViewModel this$0;

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = this.this$0;
        Job job = bluetoothDetailsContentViewModel.job;
        if (job != null) {
            job.cancel(null);
        }
        bluetoothDetailsContentViewModel.job = null;
    }
}
