package com.android.wm.shell.shared.bubbles;

import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DropTargetManager$doOnEnd$1 extends AnimatorListenerAdapter {
    public /* synthetic */ Function0 $onEnd;

    @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd$1(Animator animator) {
        this.$onEnd.invoke();
    }
}
