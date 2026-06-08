package com.android.systemui.statusbar;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.MathUtils;
import com.android.app.animation.Interpolators;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleShadeLockScreenOverScroller implements LockScreenShadeOverScroller {
    public Context context;
    public float expansionDragDownAmount;
    public int maxOverScrollAmount;
    public NotificationStackScrollLayoutController nsslController;
    public StatusBarStateControllerImpl statusBarStateController;
    public int totalDistanceForFullShadeTransition;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.SingleShadeLockScreenOverScroller$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ SingleShadeLockScreenOverScroller this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            SingleShadeLockScreenOverScroller singleShadeLockScreenOverScroller = this.this$0;
            Resources resources = singleShadeLockScreenOverScroller.context.getResources();
            singleShadeLockScreenOverScroller.totalDistanceForFullShadeTransition = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_distance);
            singleShadeLockScreenOverScroller.maxOverScrollAmount = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_max_over_scroll_amount);
        }
    }

    @Override // com.android.systemui.statusbar.LockScreenShadeOverScroller
    public final void setExpansionDragDownAmount(float f) {
        float overshootInterpolation;
        if (f == this.expansionDragDownAmount) {
            return;
        }
        this.expansionDragDownAmount = f;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
        if (this.statusBarStateController.mState == 1) {
            float height = notificationStackScrollLayoutController.mView.getHeight();
            overshootInterpolation = Interpolators.getOvershootInterpolation(MathUtils.saturate(this.expansionDragDownAmount / height), this.totalDistanceForFullShadeTransition / height) * this.maxOverScrollAmount;
        } else {
            overshootInterpolation = 0.0f;
        }
        notificationStackScrollLayoutController.setOverScrollAmount((int) overshootInterpolation);
    }
}
