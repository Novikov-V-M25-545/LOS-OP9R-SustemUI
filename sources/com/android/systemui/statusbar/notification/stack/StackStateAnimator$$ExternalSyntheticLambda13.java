package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ StackStateAnimator f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ExpandableView f$3;
    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda1 f$4;

    @Override // java.lang.Runnable
    public final void run() {
        StackStateAnimator stackStateAnimator = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        ExpandableView expandableView = this.f$3;
        StackStateAnimator$$ExternalSyntheticLambda1 stackStateAnimator$$ExternalSyntheticLambda1 = this.f$4;
        stackStateAnimator.mLogger.animationEnd(str, "ANIMATION_TYPE_HEADS_UP_CYCLING_OUT", z);
        expandableView.mInRemovalAnimation = false;
        if (stackStateAnimator$$ExternalSyntheticLambda1 != null) {
            stackStateAnimator$$ExternalSyntheticLambda1.run();
        }
    }
}
