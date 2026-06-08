package com.android.systemui.bluetooth.ui.viewModel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothDetailsContentViewModel$createBluetoothTileDialog$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BluetoothDetailsContentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentViewModel$createBluetoothTileDialog$1(BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = bluetoothDetailsContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return BluetoothDetailsContentViewModel.access$createBluetoothTileDialog(this.this$0, this);
    }
}
