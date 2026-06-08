package com.android.systemui.statusbar.notification.stack;

import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableViewState$$ExternalSyntheticLambda0 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ExpandableView f$0;
    public /* synthetic */ View f$1;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        ExpandableView expandableView = this.f$0;
        View view = this.f$1;
        expandableView.setActualHeightAnimating(false);
        if (z || !(view instanceof ExpandableNotificationRow)) {
            return;
        }
        ((ExpandableNotificationRow) view).mGroupExpansionChanging = false;
    }
}
