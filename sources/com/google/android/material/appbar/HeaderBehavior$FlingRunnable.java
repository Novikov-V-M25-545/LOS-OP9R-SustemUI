package com.google.android.material.appbar;

import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeaderBehavior$FlingRunnable implements Runnable {
    public View layout;
    public CoordinatorLayout parent;
    public /* synthetic */ AppBarLayout.BaseBehavior this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OverScroller overScroller;
        if (this.layout == null || (overScroller = this.this$0.scroller) == null) {
            return;
        }
        if (overScroller.computeScrollOffset()) {
            AppBarLayout.BaseBehavior baseBehavior = this.this$0;
            baseBehavior.setHeaderTopBottomOffset(this.parent, this.layout, baseBehavior.scroller.getCurrY());
            this.layout.postOnAnimation(this);
            return;
        }
        AppBarLayout.BaseBehavior baseBehavior2 = this.this$0;
        CoordinatorLayout coordinatorLayout = this.parent;
        AppBarLayout appBarLayout = (AppBarLayout) this.layout;
        baseBehavior2.snapToChildIfNeeded(coordinatorLayout, appBarLayout);
        if (appBarLayout.liftOnScroll) {
            appBarLayout.setLiftedState(appBarLayout.shouldLift(AppBarLayout.BaseBehavior.findFirstScrollingChild(coordinatorLayout)));
        }
    }
}
