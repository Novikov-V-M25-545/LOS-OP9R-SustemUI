package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.Guideline;
import com.android.systemui.screenshot.message.ProfileMessageController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageContainerController {
    public Animator animateOut;
    public ViewGroup container;
    public ViewGroup detectionNoticeView;
    public Guideline guideline;
    public CoroutineScope mainScope;
    public ProfileMessageController profileMessageController;
    public ScreenshotDetectionController screenshotDetectionController;
    public ViewGroup workProfileFirstRunView;

    public static final void access$animateInMessageContainer(MessageContainerController messageContainerController) {
        ViewGroup viewGroup = messageContainerController.container;
        if (viewGroup == null) {
            viewGroup = null;
        }
        if (viewGroup.getVisibility() == 0) {
            return;
        }
        ViewGroup viewGroup2 = messageContainerController.container;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        }
        viewGroup2.setVisibility(0);
        ViewGroup viewGroup3 = messageContainerController.container;
        ViewTreeObserver viewTreeObserver = (viewGroup3 != null ? viewGroup3 : null).getViewTreeObserver();
        MessageContainerController$animateInMessageContainer$1 messageContainerController$animateInMessageContainer$1 = new MessageContainerController$animateInMessageContainer$1();
        messageContainerController$animateInMessageContainer$1.this$0 = messageContainerController;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(messageContainerController$animateInMessageContainer$1);
    }

    public final Animator getAnimator(boolean z) {
        ViewGroup viewGroup = this.container;
        if (viewGroup == null) {
            viewGroup = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        ViewGroup viewGroup2 = this.container;
        int height = (viewGroup2 != null ? viewGroup2 : null).getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        ValueAnimator valueAnimatorOfFloat = z ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        MessageContainerController$getAnimator$1$1 messageContainerController$getAnimator$1$1 = new MessageContainerController$getAnimator$1$1();
        messageContainerController$getAnimator$1$1.this$0 = this;
        messageContainerController$getAnimator$1$1.$offset = height;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(messageContainerController$getAnimator$1$1);
        return valueAnimatorOfFloat;
    }
}
