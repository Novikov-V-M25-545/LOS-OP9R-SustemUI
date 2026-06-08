package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        this.this$0.updateCurrentAnimatedView();
    }
}
