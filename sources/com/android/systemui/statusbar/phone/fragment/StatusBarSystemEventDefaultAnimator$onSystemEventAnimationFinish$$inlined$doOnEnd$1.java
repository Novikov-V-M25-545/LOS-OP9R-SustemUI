package com.android.systemui.statusbar.phone.fragment;

import androidx.core.animation.Animator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarSystemEventDefaultAnimator this$0;

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel() {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                this.this$0.isAnimationRunning = false;
                break;
        }
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd$1(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.isAnimationRunning = false;
                break;
        }
    }

    private final void onAnimationCancel$com$android$systemui$statusbar$phone$fragment$StatusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1() {
    }

    private final void onAnimationEnd$1$com$android$systemui$statusbar$phone$fragment$StatusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnCancel$1(Animator animator) {
    }
}
