package com.android.systemui.accessibility.extradim;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraDimDialogReceiver extends BroadcastReceiver {
    public final ExtraDimDialogManager extraDimDialogManager;

    public ExtraDimDialogReceiver(ExtraDimDialogManager extraDimDialogManager) {
        this.extraDimDialogManager = extraDimDialogManager;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context.getResources().getBoolean(R.bool.config_forceSystemPackagesQueryable) && "com.android.systemui.action.LAUNCH_REMOVE_EXTRA_DIM_DIALOG".equals(intent.getAction())) {
            this.extraDimDialogManager.dismissKeyguardIfNeededAndShowDialog(null);
        }
    }
}
