package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialogManager$$ExternalSyntheticLambda2 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Dialog dialog = (Dialog) obj;
        if (!(dialog instanceof SystemUIDialog)) {
            dialog.dismiss();
            return;
        }
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        systemUIDialog.dismiss();
    }
}
