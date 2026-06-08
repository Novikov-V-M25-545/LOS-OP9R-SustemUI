package com.android.wm.shell.activityembedding;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.window.TransitionInfo;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.internal.policy.TransitionAnimation;
import com.android.wm.shell.shared.TransitionUtil;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityEmbeddingAnimationSpec {
    public Interpolator mFastOutExtraSlowInInterpolator;
    public LinearInterpolator mLinearInterpolator;
    public TransitionAnimation mTransitionAnimation;
    public float mTransitionAnimationScaleSetting;

    public final Animation loadCustomAnimation(TransitionInfo.AnimationOptions animationOptions, int i) {
        int changeResId;
        if (animationOptions == null || animationOptions.getType() != 1) {
            return null;
        }
        if (TransitionUtil.isOpeningType(i)) {
            changeResId = animationOptions.getEnterResId();
        } else if (TransitionUtil.isClosingType(i)) {
            changeResId = animationOptions.getExitResId();
        } else if (i == 6) {
            changeResId = animationOptions.getChangeResId();
        } else {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Unknown transit type:", "ActivityEmbeddingAnimSpec");
            changeResId = -1;
        }
        if (changeResId == -1) {
            return null;
        }
        Animation animationLoadDefaultAnimationRes = this.mTransitionAnimation.loadDefaultAnimationRes(changeResId);
        return animationLoadDefaultAnimationRes != null ? animationLoadDefaultAnimationRes : new AlphaAnimation(1.0f, 1.0f);
    }
}
