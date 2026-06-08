package com.android.systemui.qs.tiles;

import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FontScalingTile$handleClick$runnable$1 implements Runnable {
    public /* synthetic */ boolean $animateFromExpandable;
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ FontScalingTile this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SystemUIDialog systemUIDialogCreateDialog = ((FontScalingDialogDelegate) this.this$0.fontScalingDialogDelegateProvider.get()).createDialog();
        if (!this.$animateFromExpandable) {
            systemUIDialogCreateDialog.show();
            return;
        }
        Expandable expandable = this.$expandable;
        DialogTransitionAnimator.Controller controllerM = expandable != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "font_scaling", expandable) : null;
        if (controllerM == null) {
            systemUIDialogCreateDialog.show();
            return;
        }
        DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
        TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
        dialogTransitionAnimator.show(systemUIDialogCreateDialog, controllerM, false);
    }
}
