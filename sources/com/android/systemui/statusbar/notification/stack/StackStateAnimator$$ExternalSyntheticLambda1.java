package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableView f$0;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ExpandableView expandableView = this.f$0;
        switch (i) {
            case 0:
                expandableView.mInRemovalAnimation = true;
                break;
            case 1:
                expandableView.removeFromTransientContainer();
                break;
            case 2:
                expandableView.mInRemovalAnimation = true;
                break;
            default:
                expandableView.mInRemovalAnimation = false;
                expandableView.removeFromTransientContainer();
                break;
        }
    }
}
