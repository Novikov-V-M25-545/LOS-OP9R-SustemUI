package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.SurfaceControl;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.DefaultSurfaceAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRotationAnimation {
    public int mAnimHint;
    public SurfaceControl mAnimLeash;
    public SurfaceControl mBackColorSurface;
    public SurfaceControl mBackEffectSurface;
    public Context mContext;
    public SurfaceControl mRootLeash;
    public Animation mRotateAlphaAnimation;
    public Animation mRotateEnterAnimation;
    public Animation mRotateExitAnimation;
    public SurfaceControl mScreenshotLayer;
    public float mStartLuma;
    public SurfaceControl mSurfaceControl;
    public float[] mTmpFloats;
    public TransactionPool mTransactionPool;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LumaAnimation extends Animation {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LumaAnimationAdapter extends DefaultSurfaceAnimator.AnimationAdapter {
        public float[] mColorArray;
        public AccelerateInterpolator mInterpolation;
        public float mStartLuma;

        @Override // com.android.wm.shell.transition.DefaultSurfaceAnimator.AnimationAdapter
        public final void applyTransformation(long j, ValueAnimator valueAnimator) {
            AccelerateInterpolator accelerateInterpolator = this.mInterpolation;
            float interpolation = accelerateInterpolator != null ? accelerateInterpolator.getInterpolation(valueAnimator.getAnimatedFraction()) : valueAnimator.getAnimatedFraction();
            float f = this.mStartLuma;
            float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(0.0f, f, interpolation, f);
            float[] fArr = this.mColorArray;
            fArr[0] = fM;
            fArr[1] = fM;
            fArr[2] = fM;
            this.mTransaction.setColor(this.mLeash, fArr);
        }
    }
}
