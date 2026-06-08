package com.android.systemui.animation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimatedDialog$start$3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $tmp0;

    public /* synthetic */ AnimatedDialog$start$3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((AnimatedDialog) this.$tmp0).onDialogDismissed();
                break;
            case 1:
                ((AnimatedDialog) this.$tmp0).moveSourceDrawingToDialog();
                break;
            case 2:
                ((AnimatedDialog) this.$tmp0).onDialogDismissed();
                break;
            default:
                ((AnimatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0) this.$tmp0).invoke();
                break;
        }
    }
}
