package com.android.systemui.statusbar.notification.stack;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableViewState$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ExpandableView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z = this.f$0;
        ExpandableView expandableView = this.f$1;
        if (z) {
            expandableView.setClipTopAmount(((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else {
            expandableView.setClipBottomAmount(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }
}
