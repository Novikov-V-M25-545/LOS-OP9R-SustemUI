package com.android.systemui.screenshot;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageContainerController$animateInMessageContainer$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ MessageContainerController this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewGroup viewGroup = this.this$0.container;
        if (viewGroup == null) {
            viewGroup = null;
        }
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        this.this$0.getAnimator(true).start();
        return false;
    }
}
