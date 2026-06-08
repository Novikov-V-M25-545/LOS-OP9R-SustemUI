package com.android.systemui.statusbar.phone;

import android.content.DialogInterface;
import android.widget.Button;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialog$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ DialogInterface.OnClickListener f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SystemUIDialog systemUIDialog = this.f$0;
        int i = this.f$1;
        DialogInterface.OnClickListener onClickListener = this.f$2;
        Button button = systemUIDialog.getButton(i);
        SystemUIDialog$$ExternalSyntheticLambda5 systemUIDialog$$ExternalSyntheticLambda5 = new SystemUIDialog$$ExternalSyntheticLambda5();
        systemUIDialog$$ExternalSyntheticLambda5.f$0 = systemUIDialog;
        systemUIDialog$$ExternalSyntheticLambda5.f$1 = onClickListener;
        systemUIDialog$$ExternalSyntheticLambda5.f$2 = i;
        VarHandle.storeStoreFence();
        button.setOnClickListener(systemUIDialog$$ExternalSyntheticLambda5);
    }
}
