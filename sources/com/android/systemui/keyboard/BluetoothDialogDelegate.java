package com.android.systemui.keyboard;

import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDialogDelegate implements SystemUIDialog.Delegate {
    public SystemUIDialog.Factory mSystemUIDialogFactory;

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.mSystemUIDialogFactory;
        SystemUIDialog systemUIDialogCreate = factory.create(factory.mContext, this);
        systemUIDialogCreate.getWindow().setType(2008);
        SystemUIDialog.setShowForAllUsers(systemUIDialogCreate);
        return systemUIDialogCreate;
    }
}
