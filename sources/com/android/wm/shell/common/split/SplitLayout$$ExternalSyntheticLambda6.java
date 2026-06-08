package com.android.wm.shell.common.split;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.PathInterpolator;
import com.android.wm.shell.shared.animation.Interpolators;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda6 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitLayout f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ float f$11;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$14;
    public /* synthetic */ float f$15;
    public /* synthetic */ float f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ SplitDecorManager f$18;
    public /* synthetic */ SurfaceControl f$19;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$20;
    public /* synthetic */ boolean f$21;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ Rect f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        boolean z;
        SurfaceControl surfaceControl;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        SplitLayout splitLayout = this.f$0;
        SurfaceControl surfaceControl2 = this.f$1;
        boolean z3 = this.f$2;
        SurfaceControl.Transaction transaction = this.f$3;
        float f6 = this.f$4;
        Rect rect = this.f$5;
        float f7 = this.f$6;
        float f8 = this.f$7;
        float f9 = this.f$8;
        float f10 = this.f$9;
        boolean z4 = this.f$10;
        float f11 = this.f$11;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$14;
        float f12 = this.f$15;
        float f13 = this.f$16;
        boolean z5 = this.f$17;
        SplitDecorManager splitDecorManager = this.f$18;
        SurfaceControl surfaceControl3 = this.f$19;
        boolean z6 = this.f$20;
        boolean z7 = this.f$21;
        if (surfaceControl2 == null) {
            return;
        }
        if (z3) {
            transaction.setCornerRadius(surfaceControl2, f6);
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float interpolation = ((PathInterpolator) Interpolators.EMPHASIZED).getInterpolation(fFloatValue);
        float f14 = (f7 * interpolation) + rect.left;
        float f15 = (interpolation * f8) + rect.top;
        int iWidth = (int) ((f9 * interpolation) + rect.width());
        int iHeight = (int) ((interpolation * f10) + rect.height());
        if (z4) {
            float f16 = iHeight;
            float f17 = f11 / f16;
            float f18 = iWidth;
            float f19 = f11 / f18;
            if (fFloatValue <= 0.166f) {
                f = 1.0f;
                float interpolation2 = ((PathInterpolator) SplitLayout.SHRINK_INTERPOLATOR).getInterpolation(fFloatValue / 0.166f);
                float f20 = f17 * interpolation2;
                f4 = 1.0f - f20;
                float f21 = f19 * interpolation2;
                f5 = 1.0f - f21;
                f2 = (f20 * f18) / 2.0f;
                f3 = (f21 * f16) / 2.0f;
            } else {
                f = 1.0f;
                float interpolation3 = 1.0f - ((PathInterpolator) SplitLayout.GROW_INTERPOLATOR).getInterpolation((fFloatValue - 0.166f) / 0.834f);
                float f22 = f17 * interpolation3;
                float f23 = 1.0f - f22;
                float f24 = f19 * interpolation3;
                float f25 = 1.0f - f24;
                f2 = (f22 * f18) / 2.0f;
                f3 = (f24 * f16) / 2.0f;
                f4 = f23;
                f5 = f25;
            }
            f14 += f2;
            f15 += f3;
            iWidth = (int) (f18 * f4);
            iHeight = (int) (f16 * f5);
            transaction.setScale(surfaceControl2, f4, f5);
        } else {
            f = 1.0f;
        }
        float f26 = f15;
        if (runningTaskInfo != null) {
            transaction.setLayer(surfaceControl2, z4 ? -20 : 10);
        } else {
            transaction.setLayer(surfaceControl2, 0);
        }
        if (f12 == 0.0f && f13 == 0.0f) {
            transaction.setPosition(surfaceControl2, f14, f26);
            splitLayout.mTempRect.set((int) f14, (int) f26, (int) (f14 + iWidth), (int) (f26 + iHeight));
            transaction.setWindowCrop(surfaceControl2, iWidth, iHeight);
            if (z5) {
                surfaceControl = surfaceControl3;
                z = z6;
                splitDecorManager.drawNextVeilFrameForSwapAnimation(runningTaskInfo, splitLayout.mTempRect, transaction, z4, surfaceControl2, 0.0f, 0.0f);
            } else {
                z = z6;
                surfaceControl = surfaceControl3;
            }
            z2 = false;
        } else {
            z = z6;
            surfaceControl = surfaceControl3;
            int i = (int) (interpolation * f12);
            int i2 = (int) (interpolation * f13);
            float f27 = i;
            float f28 = i2;
            transaction.setPosition(surfaceControl2, f14 + f27, f26 + f28);
            z2 = false;
            splitLayout.mTempRect.set(0, 0, iWidth, iHeight);
            splitLayout.mTempRect.offsetTo(-i, -i2);
            transaction.setCrop(surfaceControl2, splitLayout.mTempRect);
            if (z5) {
                splitDecorManager.drawNextVeilFrameForSwapAnimation(runningTaskInfo, splitLayout.mTempRect, transaction, z4, surfaceControl2, f27, f28);
            }
        }
        if (splitLayout.mSplitState.currentStateHasOffscreenApps() && surfaceControl != null) {
            float f29 = z ? interpolation * 0.32f : 0.0f;
            if (z7) {
                f29 = (f - interpolation) * 0.32f;
            }
            float f30 = f29;
            transaction.setAlpha(surfaceControl, f30);
            transaction.setVisibility(surfaceControl, f30 > 0.001f ? true : z2);
        }
        transaction.apply();
    }
}
