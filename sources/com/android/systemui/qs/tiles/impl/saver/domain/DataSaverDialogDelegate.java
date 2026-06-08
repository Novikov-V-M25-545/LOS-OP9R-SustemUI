package com.android.systemui.qs.tiles.impl.saver.domain;

import android.R;
import android.app.Dialog;
import android.content.SharedPreferences;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverDialogDelegate implements SystemUIDialog.Delegate {
    public CoroutineContext backgroundContext;
    public ShadeDialogContextInteractorImpl contextInteractor;
    public DataSaverControllerImpl dataSaverController;
    public SharedPreferences sharedPreferences;
    public SystemUIDialog.Factory sysuiDialogFactory;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setTitle(R.string.date_and_time);
        systemUIDialog.setMessage(R.string.data_usage_wifi_limit_snoozed_title);
        DataSaverDialogDelegate$beforeCreate$1$1 dataSaverDialogDelegate$beforeCreate$1$1 = new DataSaverDialogDelegate$beforeCreate$1$1();
        dataSaverDialogDelegate$beforeCreate$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog.setPositiveButton(R.string.data_usage_wifi_limit_title, dataSaverDialogDelegate$beforeCreate$1$1);
        systemUIDialog.setNeutralButton(R.string.cancel, null, true);
        SystemUIDialog.setShowForAllUsers(systemUIDialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        return this.sysuiDialogFactory.create(this.contextInteractor.getContext(), this);
    }
}
