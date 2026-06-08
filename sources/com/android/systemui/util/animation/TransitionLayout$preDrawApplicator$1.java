package com.android.systemui.util.animation;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TransitionLayout$preDrawApplicator$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ TransitionLayout this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        TransitionLayout transitionLayout = this.this$0;
        transitionLayout.updateScheduled = false;
        transitionLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        TransitionLayout transitionLayout2 = this.this$0;
        transitionLayout2.isPreDrawApplicatorRegistered = false;
        transitionLayout2.applyCurrentState();
        return true;
    }
}
