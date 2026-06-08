package com.android.systemui.animation;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator$animateViewIn$onAnimationEnd$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewHierarchyAnimator$Companion$animateRemoval$endRunnable$1 implements Runnable {
    public /* synthetic */ ChipbarCoordinator$animateViewIn$onAnimationEnd$1 $onAnimationEnd;
    public /* synthetic */ ViewGroup $parent;
    public /* synthetic */ View $rootView;
    public /* synthetic */ boolean $viewHasSiblings;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$viewHasSiblings) {
            this.$parent.getOverlay().remove(this.$rootView);
        } else {
            this.$parent.removeView(this.$rootView);
        }
        this.$onAnimationEnd.run();
    }
}
