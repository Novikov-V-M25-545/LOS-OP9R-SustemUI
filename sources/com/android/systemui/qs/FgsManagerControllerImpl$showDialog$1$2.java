package com.android.systemui.qs;

import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$showDialog$1$2 implements Runnable {
    public /* synthetic */ SystemUIDialog $dialog;
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ FgsManagerControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Expandable expandable = this.$expandable;
        DialogTransitionAnimator.Controller controllerM = expandable != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "active_background_apps", expandable) : null;
        if (controllerM == null) {
            this.$dialog.show();
            return;
        }
        DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
        SystemUIDialog systemUIDialog = this.$dialog;
        systemUIDialog.getClass();
        TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
        dialogTransitionAnimator.show(systemUIDialog, controllerM, false);
    }
}
