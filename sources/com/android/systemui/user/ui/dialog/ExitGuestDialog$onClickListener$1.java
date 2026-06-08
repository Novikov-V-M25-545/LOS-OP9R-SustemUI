package com.android.systemui.user.ui.dialog;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ExitGuestDialog$onClickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ExitGuestDialog this$0;

    /* JADX WARN: Type inference failed for: r4v10, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.FunctionReferenceImpl] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.FunctionReferenceImpl] */
    /* JADX WARN: Type inference failed for: r4v7, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.this$0.falsingManager.isFalseTap(i == -2 ? 0 : 2)) {
            return;
        }
        ExitGuestDialog exitGuestDialog = this.this$0;
        if (exitGuestDialog.isGuestEphemeral) {
            if (i == -2) {
                exitGuestDialog.cancel();
                return;
            } else {
                if (i != -1) {
                    return;
                }
                exitGuestDialog.dialogTransitionAnimator.dismissStack(exitGuestDialog);
                ExitGuestDialog exitGuestDialog2 = this.this$0;
                exitGuestDialog2.onExitGuestUserListener.function.invoke(Integer.valueOf(exitGuestDialog2.guestUserId), Integer.valueOf(exitGuestDialog2.targetUserId), Boolean.FALSE);
                return;
            }
        }
        if (i == -3) {
            exitGuestDialog.cancel();
            return;
        }
        if (i == -2) {
            exitGuestDialog.dialogTransitionAnimator.dismissStack(exitGuestDialog);
            ExitGuestDialog exitGuestDialog3 = this.this$0;
            exitGuestDialog3.onExitGuestUserListener.function.invoke(Integer.valueOf(exitGuestDialog3.guestUserId), Integer.valueOf(exitGuestDialog3.targetUserId), Boolean.TRUE);
        } else {
            if (i != -1) {
                return;
            }
            exitGuestDialog.dialogTransitionAnimator.dismissStack(exitGuestDialog);
            ExitGuestDialog exitGuestDialog4 = this.this$0;
            exitGuestDialog4.onExitGuestUserListener.function.invoke(Integer.valueOf(exitGuestDialog4.guestUserId), Integer.valueOf(exitGuestDialog4.targetUserId), Boolean.FALSE);
        }
    }
}
