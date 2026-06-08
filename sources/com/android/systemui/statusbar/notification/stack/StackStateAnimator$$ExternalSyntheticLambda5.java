package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ ExpandableView f$1;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackStateAnimator$$ExternalSyntheticLambda3 stackStateAnimator$$ExternalSyntheticLambda3 = (StackStateAnimator$$ExternalSyntheticLambda3) this.f$0;
                ExpandableView expandableView = this.f$1;
                if (stackStateAnimator$$ExternalSyntheticLambda3 != null) {
                    stackStateAnimator$$ExternalSyntheticLambda3.run();
                }
                expandableView.mInRemovalAnimation = true;
                break;
            default:
                ExpandableView expandableView2 = this.f$1;
                StackStateAnimator$$ExternalSyntheticLambda1 stackStateAnimator$$ExternalSyntheticLambda1 = (StackStateAnimator$$ExternalSyntheticLambda1) this.f$0;
                expandableView2.mInRemovalAnimation = false;
                if (stackStateAnimator$$ExternalSyntheticLambda1 != null) {
                    stackStateAnimator$$ExternalSyntheticLambda1.run();
                }
                break;
        }
    }
}
