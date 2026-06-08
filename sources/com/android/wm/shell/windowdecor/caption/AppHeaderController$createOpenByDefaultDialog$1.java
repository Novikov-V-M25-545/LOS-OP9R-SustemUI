package com.android.wm.shell.windowdecor.caption;

import com.android.wm.shell.apptoweb.OpenByDefaultDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHeaderController$createOpenByDefaultDialog$1 implements OpenByDefaultDialog.DialogLifecycleListener {
    public /* synthetic */ AppHeaderController this$0;

    @Override // com.android.wm.shell.apptoweb.OpenByDefaultDialog.DialogLifecycleListener
    public final void onDialogDismissed() {
        this.this$0.openByDefaultDialog = null;
    }
}
