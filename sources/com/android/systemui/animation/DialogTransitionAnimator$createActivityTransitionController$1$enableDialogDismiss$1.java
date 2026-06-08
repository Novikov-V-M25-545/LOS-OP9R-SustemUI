package com.android.systemui.animation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 implements Runnable {
    public /* synthetic */ AnimatedDialog $tmp0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$tmp0.onDialogDismissed();
    }
}
