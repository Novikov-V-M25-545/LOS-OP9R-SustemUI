package com.android.wm.shell.back;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.MathUtils;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.window.BackMotionEvent;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.back.CrossActivityBackAnimation;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomCrossActivityBackAnimation extends CrossActivityBackAnimation {
    public Animation closeAnimation;
    public CustomAnimationLoader customAnimationLoader;
    public Animation enterAnimation;
    public Transformation transformation;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationLoadResult {
        public int backgroundColor;
        public Animation closeAnimation;
        public Animation enterAnimation;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final void finishAnimation() {
        Animation animation = this.closeAnimation;
        if (animation != null) {
            animation.reset();
        }
        this.closeAnimation = null;
        Animation animation2 = this.enterAnimation;
        if (animation2 != null) {
            animation2.reset();
        }
        this.enterAnimation = null;
        this.transformation.clear();
        super.finishAnimation();
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final boolean getAllowEnteringYShift() {
        return false;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final long getPostCommitAnimationDuration() {
        Animation animation = this.closeAnimation;
        animation.getClass();
        long duration = animation.getDuration();
        Animation animation2 = this.enterAnimation;
        animation2.getClass();
        return Math.min(2000L, Math.max(duration, animation2.getDuration()));
    }

    public final float getPostCommitProgress(Animation animation, float f) {
        if (animation.getDuration() == 0) {
            return 1.0f;
        }
        return Math.min(1.0f, (getPostCommitAnimationDuration() / Math.min(2000L, animation.getDuration())) * f);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final Transformation getPreCommitEnteringBaseTransformation(float f) {
        this.transformation.clear();
        Animation animation = this.enterAnimation;
        animation.getClass();
        animation.getTransformationAt(f * 0.2f, this.transformation);
        return this.transformation;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final void onPostCommitProgress(float f) {
        SurfaceControl surfaceControl = this.scrimLayer;
        if (surfaceControl != null) {
            this.transaction.setAlpha(surfaceControl, (1.0f - f) * this.maxScrimAlpha);
        }
        if (this.closingTarget == null || this.enteringTarget == null) {
            return;
        }
        Animation animation = this.closeAnimation;
        animation.getClass();
        float postCommitProgress = getPostCommitProgress(animation, f);
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        remoteAnimationTarget.getClass();
        SurfaceControl surfaceControl2 = remoteAnimationTarget.leash;
        RectF rectF = this.currentClosingRect;
        Animation animation2 = this.closeAnimation;
        animation2.getClass();
        CrossActivityBackAnimation.FlingMode flingMode = CrossActivityBackAnimation.FlingMode.FLING_SHRINK;
        this.transformation.clear();
        animation2.getTransformationAt(postCommitProgress, this.transformation);
        applyTransform(surfaceControl2, rectF, this.transformation.getAlpha(), this.transformation, flingMode);
        float f2 = this.gestureProgress * 0.2f;
        Animation animation3 = this.enterAnimation;
        animation3.getClass();
        float fLerp = MathUtils.lerp(f2, 1.0f, getPostCommitProgress(animation3, f));
        RemoteAnimationTarget remoteAnimationTarget2 = this.enteringTarget;
        remoteAnimationTarget2.getClass();
        SurfaceControl surfaceControl3 = remoteAnimationTarget2.leash;
        RectF rectF2 = this.currentEnteringRect;
        Animation animation4 = this.enterAnimation;
        animation4.getClass();
        CrossActivityBackAnimation.FlingMode flingMode2 = CrossActivityBackAnimation.FlingMode.NO_FLING;
        this.transformation.clear();
        animation4.getTransformationAt(fLerp, this.transformation);
        applyTransform(surfaceControl3, rectF2, this.transformation.getAlpha(), this.transformation, flingMode2);
        applyTransaction();
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final void preparePreCommitClosingRectMovement(int i) {
        this.startClosingRect.set(this.backAnimRect);
        this.targetClosingRect.set(this.startClosingRect);
        CrossActivityBackAnimationKt.scaleCentered$default(this.targetClosingRect, 0.9f);
        float f = this.displayBoundsMargin;
        this.targetClosingRect.offset(i != 1 ? (this.startClosingRect.right - this.targetClosingRect.right) - f : (-this.targetClosingRect.left) + f, 0.0f);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final void preparePreCommitEnteringRectMovement() {
        this.startEnteringRect.set(this.startClosingRect);
        this.targetEnteringRect.set(this.startClosingRect);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public final void startBackAnimation(BackMotionEvent backMotionEvent) {
        RemoteAnimationTarget remoteAnimationTarget;
        super.startBackAnimation(backMotionEvent);
        Animation animation = this.closeAnimation;
        if (animation == null || this.enterAnimation == null || (remoteAnimationTarget = this.closingTarget) == null || this.enteringTarget == null) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, "Enter animation or close animation is null.", new Object[0]);
            return;
        }
        remoteAnimationTarget.getClass();
        Rect rect = remoteAnimationTarget.localBounds;
        int iWidth = rect.width();
        int iHeight = rect.height();
        animation.initialize(iWidth, iHeight, iWidth, iHeight);
        Animation animation2 = this.enterAnimation;
        animation2.getClass();
        RemoteAnimationTarget remoteAnimationTarget2 = this.enteringTarget;
        remoteAnimationTarget2.getClass();
        Rect rect2 = remoteAnimationTarget2.localBounds;
        int iWidth2 = rect2.width();
        int iHeight2 = rect2.height();
        animation2.initialize(iWidth2, iHeight2, iWidth2, iHeight2);
    }
}
