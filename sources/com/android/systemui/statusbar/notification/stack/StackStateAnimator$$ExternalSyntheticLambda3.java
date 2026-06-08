package com.android.systemui.statusbar.notification.stack;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackStateAnimator f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackStateAnimator stackStateAnimator = this.f$0;
                stackStateAnimator.mLogger.animationStart(this.f$1, this.f$2, this.f$3);
                break;
            default:
                StackStateAnimator stackStateAnimator2 = this.f$0;
                stackStateAnimator2.mLogger.animationEnd(this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
