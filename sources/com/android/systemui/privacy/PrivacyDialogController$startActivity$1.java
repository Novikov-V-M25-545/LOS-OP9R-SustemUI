package com.android.systemui.privacy;

import android.app.ActivityManager;
import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogController$startActivity$1 implements ActivityStarter.Callback {
    public /* synthetic */ PrivacyDialogController this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.Callback
    public final void onActivityStarted(int i) {
        PrivacyDialogController privacyDialogController = this.this$0;
        if (ActivityManager.isStartResultSuccessful(i)) {
            PrivacyDialog privacyDialog = privacyDialogController.dialog;
            if (privacyDialog != null) {
                privacyDialog.dismiss();
                return;
            }
            return;
        }
        PrivacyDialog privacyDialog2 = privacyDialogController.dialog;
        if (privacyDialog2 != null) {
            privacyDialog2.show();
        }
    }
}
