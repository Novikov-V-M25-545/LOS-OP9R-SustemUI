package com.android.systemui.user.ui.dialog;

import android.content.DialogInterface;
import com.android.systemui.animation.DialogTransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogShowerImpl implements DialogInterface {
    public UserSwitchDialog animateFrom;
    public DialogTransitionAnimator dialogTransitionAnimator;

    @Override // android.content.DialogInterface
    public final void cancel() {
        this.animateFrom.cancel();
    }

    @Override // android.content.DialogInterface
    public final void dismiss() {
        this.animateFrom.dismiss();
    }
}
