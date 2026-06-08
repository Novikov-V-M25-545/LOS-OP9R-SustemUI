package com.android.wm.shell.compatui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.IntProperty;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.Animation;
import com.android.internal.policy.TransitionAnimation;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogAnimationController {
    public static final AnonymousClass3 DRAWABLE_ALPHA = new AnonymousClass3("alpha");
    public final int mAnimStyleResId;
    public Animator mBackgroundDimAnimator;
    public Animation mDialogAnimation;
    public final String mPackageName;
    public final String mTag;
    public final TransitionAnimation mTransitionAnimation;

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.DialogAnimationController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public AnonymousClass2() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            DialogAnimationController.this.mBackgroundDimAnimator = null;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.DialogAnimationController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends IntProperty {
        @Override // android.util.Property
        public final Integer get(Object obj) {
            return Integer.valueOf(((Drawable) obj).getAlpha());
        }

        @Override // android.util.IntProperty
        public final void setValue(Object obj, int i) {
            ((Drawable) obj).setAlpha(i);
        }
    }

    public DialogAnimationController(Context context, String str) {
        this.mTransitionAnimation = new TransitionAnimation(context, false, str);
        this.mAnimStyleResId = new ContextThemeWrapper(context, R.style.ThemeOverlay.Material.Dialog).getTheme().obtainStyledAttributes(com.android.internal.R.styleable.Window).getResourceId(8, 0);
        this.mPackageName = context.getPackageName();
        this.mTag = str;
    }

    public final void cancelAnimation() {
        Animation animation = this.mDialogAnimation;
        if (animation != null) {
            animation.cancel();
            this.mDialogAnimation = null;
        }
        Animator animator = this.mBackgroundDimAnimator;
        if (animator != null) {
            animator.cancel();
            this.mBackgroundDimAnimator = null;
        }
    }

    public final Animation loadAnimation(int i) {
        Animation animationLoadAnimationAttr = this.mTransitionAnimation.loadAnimationAttr(this.mPackageName, this.mAnimStyleResId, i, false);
        if (animationLoadAnimationAttr == null) {
            InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Failed to load animation ", this.mTag);
        }
        return animationLoadAnimationAttr;
    }

    public final void startEnterAnimation(DialogContainerSupplier dialogContainerSupplier, Runnable runnable) {
        cancelAnimation();
        View dialogContainerView = dialogContainerSupplier.getDialogContainerView();
        Animation animationLoadAnimation = loadAnimation(0);
        this.mDialogAnimation = animationLoadAnimation;
        if (animationLoadAnimation == null) {
            runnable.run();
            return;
        }
        DialogAnimationController$$ExternalSyntheticLambda0 dialogAnimationController$$ExternalSyntheticLambda0 = new DialogAnimationController$$ExternalSyntheticLambda0();
        dialogAnimationController$$ExternalSyntheticLambda0.f$0 = dialogContainerView;
        VarHandle.storeStoreFence();
        DialogAnimationController$$ExternalSyntheticLambda1 dialogAnimationController$$ExternalSyntheticLambda1 = new DialogAnimationController$$ExternalSyntheticLambda1();
        dialogAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        dialogAnimationController$$ExternalSyntheticLambda1.f$1 = runnable;
        VarHandle.storeStoreFence();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$startCallback = dialogAnimationController$$ExternalSyntheticLambda0;
        anonymousClass1.val$endCallback = dialogAnimationController$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        animationLoadAnimation.setAnimationListener(anonymousClass1);
        Drawable backgroundDimDrawable = dialogContainerSupplier.getBackgroundDimDrawable();
        long duration = this.mDialogAnimation.getDuration();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(backgroundDimDrawable, DRAWABLE_ALPHA, 204);
        objectAnimatorOfInt.setDuration(duration);
        this.mBackgroundDimAnimator = objectAnimatorOfInt;
        objectAnimatorOfInt.addListener(new AnonymousClass2());
        this.mDialogAnimation.setStartOffset(300L);
        this.mBackgroundDimAnimator.setStartDelay(300L);
        dialogContainerView.startAnimation(this.mDialogAnimation);
        this.mBackgroundDimAnimator.start();
    }

    public final void startExitAnimation(DialogContainerSupplier dialogContainerSupplier, Runnable runnable) {
        cancelAnimation();
        View dialogContainerView = dialogContainerSupplier.getDialogContainerView();
        Animation animationLoadAnimation = loadAnimation(1);
        this.mDialogAnimation = animationLoadAnimation;
        if (animationLoadAnimation == null) {
            runnable.run();
            return;
        }
        DialogAnimationController$$ExternalSyntheticLambda2 dialogAnimationController$$ExternalSyntheticLambda2 = new DialogAnimationController$$ExternalSyntheticLambda2();
        DialogAnimationController$$ExternalSyntheticLambda3 dialogAnimationController$$ExternalSyntheticLambda3 = new DialogAnimationController$$ExternalSyntheticLambda3();
        dialogAnimationController$$ExternalSyntheticLambda3.f$0 = this;
        dialogAnimationController$$ExternalSyntheticLambda3.f$1 = dialogContainerView;
        dialogAnimationController$$ExternalSyntheticLambda3.f$2 = runnable;
        VarHandle.storeStoreFence();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$startCallback = dialogAnimationController$$ExternalSyntheticLambda2;
        anonymousClass1.val$endCallback = dialogAnimationController$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        animationLoadAnimation.setAnimationListener(anonymousClass1);
        Drawable backgroundDimDrawable = dialogContainerSupplier.getBackgroundDimDrawable();
        long duration = this.mDialogAnimation.getDuration();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(backgroundDimDrawable, DRAWABLE_ALPHA, 0);
        objectAnimatorOfInt.setDuration(duration);
        this.mBackgroundDimAnimator = objectAnimatorOfInt;
        objectAnimatorOfInt.addListener(new AnonymousClass2());
        dialogContainerView.startAnimation(this.mDialogAnimation);
        this.mBackgroundDimAnimator.start();
    }

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.DialogAnimationController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Animation.AnimationListener {
        public /* synthetic */ Runnable val$endCallback;
        public /* synthetic */ Runnable val$startCallback;

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            this.val$endCallback.run();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            this.val$startCallback.run();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }
    }
}
