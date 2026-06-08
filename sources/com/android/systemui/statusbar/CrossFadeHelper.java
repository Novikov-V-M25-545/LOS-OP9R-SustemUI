package com.android.systemui.statusbar;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CrossFadeHelper {
    public static void fadeIn(View view, long j) {
        view.animate().cancel();
        if (view.getVisibility() == 4) {
            view.setAlpha(0.0f);
            view.setVisibility(0);
        }
        view.animate().alpha(1.0f).setDuration(j).setStartDelay(0).setInterpolator(Interpolators.ALPHA_IN).withEndAction(null);
        if (!view.hasOverlappingRendering() || view.getLayerType() == 2) {
            return;
        }
        view.animate().withLayer();
    }

    public static void fadeOut(View view, long j, Runnable runnable) {
        view.animate().cancel();
        ViewPropertyAnimator startDelay = view.animate().alpha(0.0f).setDuration(j).setInterpolator(Interpolators.ALPHA_OUT).setStartDelay(0);
        CrossFadeHelper$$ExternalSyntheticLambda0 crossFadeHelper$$ExternalSyntheticLambda0 = new CrossFadeHelper$$ExternalSyntheticLambda0();
        crossFadeHelper$$ExternalSyntheticLambda0.f$0 = runnable;
        crossFadeHelper$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        startDelay.withEndAction(crossFadeHelper$$ExternalSyntheticLambda0);
        if (view.hasOverlappingRendering()) {
            view.animate().withLayer();
        }
    }

    public static void updateLayerType(View view, float f) {
        if (!view.hasOverlappingRendering() || f <= 0.0f || f >= 1.0f) {
            if (view.getLayerType() != 2 || view.getTag(R.id.cross_fade_layer_type_changed_tag) == null) {
                return;
            }
            view.setLayerType(0, null);
            return;
        }
        if (view.getLayerType() != 2) {
            view.setLayerType(2, null);
            view.setTag(R.id.cross_fade_layer_type_changed_tag, Boolean.TRUE);
        }
    }

    public static void fadeOut(View view, Animator.AnimatorListener animatorListener) {
        view.animate().cancel();
        ViewPropertyAnimator startDelay = view.animate().alpha(0.0f).setDuration(210L).setInterpolator(Interpolators.ALPHA_OUT).setStartDelay(0);
        CrossFadeHelper$$ExternalSyntheticLambda1 crossFadeHelper$$ExternalSyntheticLambda1 = new CrossFadeHelper$$ExternalSyntheticLambda1();
        crossFadeHelper$$ExternalSyntheticLambda1.f$0 = view;
        VarHandle.storeStoreFence();
        startDelay.withEndAction(crossFadeHelper$$ExternalSyntheticLambda1).setListener(animatorListener);
        if (view.hasOverlappingRendering()) {
            view.animate().withLayer();
        }
    }

    public static void fadeIn(View view, Animator.AnimatorListener animatorListener) {
        view.animate().cancel();
        if (view.getVisibility() == 4) {
            view.setAlpha(0.0f);
            view.setVisibility(0);
        }
        view.animate().alpha(1.0f).setDuration(210L).setStartDelay(0).setInterpolator(Interpolators.ALPHA_IN).setListener(animatorListener);
        if (!view.hasOverlappingRendering() || view.getLayerType() == 2) {
            return;
        }
        view.animate().withLayer();
    }

    public static void fadeOut(View view, float f, boolean z) {
        view.animate().cancel();
        if (f == 1.0f && view.getVisibility() != 8) {
            view.setVisibility(4);
        } else if (view.getVisibility() == 4) {
            view.setVisibility(0);
        }
        if (z) {
            f = Math.min(f / 0.5833333f, 1.0f);
        }
        float interpolation = ((PathInterpolator) Interpolators.ALPHA_OUT).getInterpolation(1.0f - f);
        view.setAlpha(interpolation);
        updateLayerType(view, interpolation);
    }

    public static void fadeIn(View view, float f, boolean z) {
        view.animate().cancel();
        if (view.getVisibility() == 4) {
            view.setVisibility(0);
        }
        if (z) {
            f = Math.min(f / 0.5833333f, 1.0f);
        }
        float interpolation = ((PathInterpolator) Interpolators.ALPHA_IN).getInterpolation(f);
        view.setAlpha(interpolation);
        updateLayerType(view, interpolation);
    }
}
