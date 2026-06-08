package com.android.systemui.statusbar;

import android.animation.ValueAnimator;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.ScrimController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitShadeLockScreenOverScroller$releaseOverScroll$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitShadeLockScreenOverScroller this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        QS qs = (QS) this.this$0.qSProvider.invoke();
        if (qs != null) {
            qs.setOverScrollAmount(iIntValue);
        }
        ScrimView scrimView = ((ScrimController) this.this$0.scrimController.get()).mNotificationsScrim;
        if (scrimView != null) {
            scrimView.setTranslationY(iIntValue);
        }
        ((NotificationStackScrollLayoutController) this.this$0.nsslControllerProvider.invoke()).setOverScrollAmount(iIntValue);
    }
}
