package com.android.systemui.statusbar.phone;

import android.content.DialogInterface;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialog$$ExternalSyntheticLambda3 implements DialogInterface.OnDismissListener {
    public /* synthetic */ SystemUIDialog.DismissReceiver f$0;
    public /* synthetic */ Runnable f$1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        SystemUIDialog.DismissReceiver dismissReceiver = this.f$0;
        Runnable runnable = this.f$1;
        if (dismissReceiver.mRegistered) {
            dismissReceiver.mBroadcastDispatcher.unregisterReceiver(dismissReceiver);
            dismissReceiver.mRegistered = false;
        }
        if (runnable != null) {
            runnable.run();
        }
    }
}
