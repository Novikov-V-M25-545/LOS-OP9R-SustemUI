package com.android.systemui.dreams;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarView;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController;
import com.android.systemui.complication.ComplicationHostViewController;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.statusbar.CrossFadeHelper;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayAnimationsController {
    public DreamViewModel dreamViewModel;
    public Logger logger;
    public Animator mAnimator;
    public BlurUtils mBlurUtils;
    public ComplicationHostViewController mComplicationHostViewController;
    public Map mCurrentAlphaAtPosition;
    public float mCurrentBlurRadius;
    public int mDreamBlurRadius;
    public long mDreamInBlurAnimDurationMs;
    public long mDreamInComplicationsAnimDurationMs;
    public int mDreamInTranslationYDistance;
    public long mDreamInTranslationYDurationMs;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 mLifecycleFlowHandle;
    public DreamOverlayStateController mOverlayStateController;
    public AmbientStatusBarViewController mStatusBarViewController;
    public View view;

    public static final void access$setElementsAlphaAtPosition(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, int i, boolean z) {
        dreamOverlayAnimationsController.mCurrentAlphaAtPosition.put(Integer.valueOf(i), Float.valueOf(f));
        for (View view : dreamOverlayAnimationsController.mComplicationHostViewController.getViewsAtPosition(i)) {
            if (z) {
                CrossFadeHelper.fadeOut(view, 1 - f, false);
            } else {
                CrossFadeHelper.fadeIn(view, f, false);
            }
        }
        if (i == 1) {
            AmbientStatusBarViewController ambientStatusBarViewController = dreamOverlayAnimationsController.mStatusBarViewController;
            ambientStatusBarViewController.updateVisibility();
            if (((AmbientStatusBarView) ambientStatusBarViewController.mView).getVisibility() != 0) {
                return;
            }
            if (z) {
                CrossFadeHelper.fadeOut(ambientStatusBarViewController.mView, 1.0f - f, false);
            } else {
                CrossFadeHelper.fadeIn(ambientStatusBarViewController.mView, f, false);
            }
        }
    }

    public static final void access$setElementsTranslationYAtPosition(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, int i) {
        Iterator it = dreamOverlayAnimationsController.mComplicationHostViewController.getViewsAtPosition(i).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setTranslationY(f);
        }
        if (i == 1) {
            ((AmbientStatusBarView) dreamOverlayAnimationsController.mStatusBarViewController.mView).setTranslationY(f);
        }
    }

    public static Animator alphaAnimator$default(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, float f2, long j, int i, Interpolator interpolator, int i2) {
        if ((i2 & 16) != 0) {
            i = 3;
        }
        if ((i2 & 32) != 0) {
            interpolator = Interpolators.LINEAR;
        }
        dreamOverlayAnimationsController.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        DreamOverlayAnimationsController$alphaAnimator$1$1 dreamOverlayAnimationsController$alphaAnimator$1$1 = new DreamOverlayAnimationsController$alphaAnimator$1$1();
        dreamOverlayAnimationsController$alphaAnimator$1$1.$positions = i;
        dreamOverlayAnimationsController$alphaAnimator$1$1.this$0 = dreamOverlayAnimationsController;
        dreamOverlayAnimationsController$alphaAnimator$1$1.$to = f2;
        dreamOverlayAnimationsController$alphaAnimator$1$1.$from = f;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dreamOverlayAnimationsController$alphaAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public static Animator translationYAnimator$default(DreamOverlayAnimationsController dreamOverlayAnimationsController, float f, float f2, long j, Interpolator interpolator, int i) {
        dreamOverlayAnimationsController.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        DreamOverlayAnimationsController$translationYAnimator$1$1 dreamOverlayAnimationsController$translationYAnimator$1$1 = new DreamOverlayAnimationsController$translationYAnimator$1$1();
        dreamOverlayAnimationsController$translationYAnimator$1$1.this$0 = dreamOverlayAnimationsController;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dreamOverlayAnimationsController$translationYAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public final void cancelAnimations() {
        Animator animator = this.mAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.mAnimator = null;
        DreamOverlayStateController dreamOverlayStateController = this.mOverlayStateController;
        dreamOverlayStateController.getClass();
        dreamOverlayStateController.modifyState(1, 8);
    }
}
