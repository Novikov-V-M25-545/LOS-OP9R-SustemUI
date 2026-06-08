package com.android.systemui;

import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwipeHelper$$ExternalSyntheticLambda2 implements PhysicsAnimator.EndListener {
    public /* synthetic */ NotificationSwipeHelper f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ float f$3;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.EndListener
    public final void onAnimationEnd(Object obj, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2) {
        NotificationSwipeHelper notificationSwipeHelper = this.f$0;
        View view = this.f$1;
        boolean z3 = this.f$2;
        float f3 = this.f$3;
        notificationSwipeHelper.mSnappingChild = false;
        notificationSwipeHelper.mSnapBackDirection = 0.0f;
        if (!z2) {
            notificationSwipeHelper.updateSwipeProgressFromOffset(view, notificationSwipeHelper.getTranslation(view), z3);
            if ((notificationSwipeHelper.mIsSwiping ? notificationSwipeHelper.mTouchedView : null) == view) {
                notificationSwipeHelper.resetSwipeStates(false);
            }
            if (view == notificationSwipeHelper.mTouchedView && !notificationSwipeHelper.mIsSwiping) {
                notificationSwipeHelper.mTouchedView = null;
            }
        }
        notificationSwipeHelper.onChildSnappedBack(view, f3);
    }
}
