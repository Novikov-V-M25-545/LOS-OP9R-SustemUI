package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda3 f$0;
    public /* synthetic */ ExpandableView f$1;
    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda1 f$2;

    @Override // java.lang.Runnable
    public final void run() {
        StackStateAnimator$$ExternalSyntheticLambda3 stackStateAnimator$$ExternalSyntheticLambda3 = this.f$0;
        ExpandableView expandableView = this.f$1;
        StackStateAnimator$$ExternalSyntheticLambda1 stackStateAnimator$$ExternalSyntheticLambda1 = this.f$2;
        if (stackStateAnimator$$ExternalSyntheticLambda3 != null) {
            stackStateAnimator$$ExternalSyntheticLambda3.run();
        }
        expandableView.mInRemovalAnimation = false;
        ExpandableViewState expandableViewState = expandableView.mViewState;
        int i = ViewState.TAG_ANIMATOR_TRANSLATION_X;
        expandableViewState.getClass();
        ViewState.skipAnimationToEnd(expandableView, i);
        PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
        ViewState.skipAnimationToEnd(expandableView, R.id.translation_y_animator_tag);
        ViewState.skipAnimationToEnd(expandableView, ViewState.TAG_ANIMATOR_TRANSLATION_Z);
        ViewState.skipAnimationToEnd(expandableView, ViewState.TAG_ANIMATOR_ALPHA);
        PhysicsProperty physicsProperty = ExpandableView.HEIGHT_PROPERTY;
        ViewState.skipAnimationToEnd(expandableView, R.id.height_animator_tag);
        ViewState.skipAnimationToEnd(expandableView, R.id.top_inset_animator_tag);
        if (stackStateAnimator$$ExternalSyntheticLambda1 != null) {
            stackStateAnimator$$ExternalSyntheticLambda1.run();
        }
    }
}
