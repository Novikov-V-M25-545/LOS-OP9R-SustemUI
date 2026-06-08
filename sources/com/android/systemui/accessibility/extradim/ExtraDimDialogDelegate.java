package com.android.systemui.accessibility.extradim;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraDimDialogDelegate implements SystemUIDialog.Delegate {
    public AccessibilityManager accessibilityManager;
    public CoroutineScope applicationScope;
    public CoroutineDispatcher backgroundDispatcher;
    public Context context;
    public ExtraDimDialogDelegate$onClickListener$1 onClickListener;
    public SystemUIDialog.Factory systemUIDialogFactory;
    public UserTracker userTracker;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setTitle(R.string.accessibility_deprecate_extra_dim_dialog_title);
        systemUIDialog.setView(LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.accessibility_deprecate_extra_dim_dialog, (ViewGroup) null));
        systemUIDialog.setPositiveButton(R.string.accessibility_deprecate_extra_dim_dialog_button, this.onClickListener);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.systemUIDialogFactory;
        SystemUIDialog systemUIDialogCreate = factory.create(factory.mContext, this);
        systemUIDialogCreate.setCanceledOnTouchOutside(false);
        return systemUIDialogCreate;
    }
}
