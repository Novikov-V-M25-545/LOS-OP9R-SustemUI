package com.android.systemui;

import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwipeHelper$$ExternalSyntheticLambda1 implements PhysicsAnimator.UpdateListener {
    public /* synthetic */ NotificationSwipeHelper f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj) {
        NotificationSwipeHelper notificationSwipeHelper = this.f$0;
        boolean z = this.f$1;
        float f = this.f$2;
        View view = (View) obj;
        float translation = notificationSwipeHelper.getTranslation(view);
        notificationSwipeHelper.updateSwipeProgressFromOffset(view, translation, z);
        float f2 = notificationSwipeHelper.mSnapBackDirection;
        if ((f2 <= 0.0f || translation >= f) && (f2 >= 0.0f || translation <= f)) {
            return;
        }
        ((NotificationStackScrollLayoutController.AnonymousClass8) ((SwipeHelper) notificationSwipeHelper).mCallback).this$0.mMagneticNotificationRowManager.resetRoundness();
        notificationSwipeHelper.mSnapBackDirection = 0.0f;
    }
}
