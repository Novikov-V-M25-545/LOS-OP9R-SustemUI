package com.android.systemui.bluetooth.qsdialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothDetailsContentManager$updateDetailsUI$1$6$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SystemUIDialog f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SystemUIDialog systemUIDialog = this.f$0;
        if (systemUIDialog != null) {
            systemUIDialog.cancel();
        }
        return Unit.INSTANCE;
    }
}
