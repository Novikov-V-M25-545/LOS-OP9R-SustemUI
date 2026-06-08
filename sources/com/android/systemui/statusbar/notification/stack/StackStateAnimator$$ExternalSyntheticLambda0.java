package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackStateAnimator f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ExpandableView f$3;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackStateAnimator stackStateAnimator = this.f$0;
                String str = this.f$1;
                boolean z = this.f$2;
                ExpandableView expandableView = this.f$3;
                stackStateAnimator.mLogger.animationStart(str, "ANIMATION_TYPE_REMOVE", z);
                expandableView.mInRemovalAnimation = true;
                break;
            case 1:
                StackStateAnimator stackStateAnimator2 = this.f$0;
                String str2 = this.f$1;
                boolean z2 = this.f$2;
                ExpandableView expandableView2 = this.f$3;
                stackStateAnimator2.mLogger.animationStart(str2, "ANIMATION_TYPE_HEADS_UP_CYCLING_OUT", z2);
                expandableView2.mInRemovalAnimation = true;
                break;
            default:
                StackStateAnimator stackStateAnimator3 = this.f$0;
                String str3 = this.f$1;
                boolean z3 = this.f$2;
                ExpandableView expandableView3 = this.f$3;
                stackStateAnimator3.mLogger.animationEnd(str3, "ANIMATION_TYPE_REMOVE", z3);
                expandableView3.mInRemovalAnimation = false;
                expandableView3.removeFromTransientContainer();
                break;
        }
    }
}
