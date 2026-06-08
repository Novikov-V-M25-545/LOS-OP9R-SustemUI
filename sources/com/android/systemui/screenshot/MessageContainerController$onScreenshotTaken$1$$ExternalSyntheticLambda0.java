package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MessageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MessageContainerController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        final MessageContainerController messageContainerController = this.f$0;
        if (messageContainerController.animateOut == null) {
            Animator animator = messageContainerController.getAnimator(false);
            animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.screenshot.MessageContainerController$animateOutMessageContainer$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    ViewGroup viewGroup = messageContainerController.container;
                    if (viewGroup == null) {
                        viewGroup = null;
                    }
                    viewGroup.setVisibility(8);
                    messageContainerController.animateOut = null;
                }
            });
            animator.start();
            messageContainerController.animateOut = animator;
        }
        return Unit.INSTANCE;
    }
}
