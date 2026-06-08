package com.android.wm.shell.startingsurface;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.window.SplashScreenView;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.startingsurface.SplashScreenExitAnimationUtils;
import com.android.wm.shell.shared.startingsurface.SplashScreenExitAnimationUtils$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.startingsurface.SplashScreenExitAnimationUtils$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenContentDrawer$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ SplashscreenContentDrawer f$0;
    public /* synthetic */ SplashScreenView f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ Rect f$3;
    public /* synthetic */ Runnable f$4;
    public /* synthetic */ float f$5;

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        SplashScreenExitAnimationUtils.ShiftUpAnimation shiftUpAnimation;
        View view;
        ValueAnimator valueAnimatorOfFloat;
        SplashscreenContentDrawer splashscreenContentDrawer = this.f$0;
        SplashScreenView splashScreenView = this.f$1;
        SurfaceControl surfaceControl = this.f$2;
        Rect rect = this.f$3;
        Runnable runnable = this.f$4;
        float f2 = this.f$5;
        Context context = splashscreenContentDrawer.mContext;
        int i2 = splashscreenContentDrawer.mMainWindowShiftLength;
        TransactionPool transactionPool = splashscreenContentDrawer.mTransactionPool;
        SplashScreenExitAnimation splashScreenExitAnimation = new SplashScreenExitAnimation();
        Rect rect2 = new Rect();
        splashScreenExitAnimation.mSplashScreenView = splashScreenView;
        if (rect != null) {
            rect2.set(rect);
        }
        View iconView = splashScreenView.getIconView();
        if (iconView == null || iconView.getLayoutParams().width == 0 || iconView.getLayoutParams().height == 0) {
            splashScreenExitAnimation.mIconFadeOutDuration = 0;
            splashScreenExitAnimation.mIconStartAlpha = 0.0f;
            splashScreenExitAnimation.mBrandingStartAlpha = 0.0f;
            splashScreenExitAnimation.mAppRevealDelay = 0;
        } else {
            iconView.setLayerType(2, null);
            View brandingView = splashScreenView.getBrandingView();
            if (brandingView != null) {
                splashScreenExitAnimation.mBrandingStartAlpha = brandingView.getAlpha();
            } else {
                splashScreenExitAnimation.mBrandingStartAlpha = 0.0f;
            }
            splashScreenExitAnimation.mIconFadeOutDuration = context.getResources().getInteger(R.integer.starting_window_app_reveal_icon_fade_out_duration);
            splashScreenExitAnimation.mAppRevealDelay = context.getResources().getInteger(R.integer.starting_window_app_reveal_anim_delay);
            splashScreenExitAnimation.mIconStartAlpha = iconView.getAlpha();
        }
        int integer = context.getResources().getInteger(R.integer.starting_window_app_reveal_anim_duration);
        int integer2 = context.getResources().getInteger(R.integer.starting_window_exit_animation_type);
        int iMax = Math.max(splashScreenExitAnimation.mIconFadeOutDuration, splashScreenExitAnimation.mAppRevealDelay + integer);
        splashScreenExitAnimation.mFinishCallback = runnable;
        VarHandle.storeStoreFence();
        int i3 = splashScreenExitAnimation.mIconFadeOutDuration;
        float f3 = splashScreenExitAnimation.mIconStartAlpha;
        float f4 = splashScreenExitAnimation.mBrandingStartAlpha;
        int i4 = splashScreenExitAnimation.mAppRevealDelay;
        Interpolator interpolator = SplashScreenExitAnimationUtils.ICON_INTERPOLATOR;
        if (integer2 == 1) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(iMax);
            valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
            SplashScreenExitAnimationUtils$$ExternalSyntheticLambda0 splashScreenExitAnimationUtils$$ExternalSyntheticLambda0 = new SplashScreenExitAnimationUtils$$ExternalSyntheticLambda0();
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$0 = i3;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$1 = iMax;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$2 = splashScreenView;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$3 = f3;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$4 = f4;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$5 = i4;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda0.f$6 = integer;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(splashScreenExitAnimationUtils$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.addListener(splashScreenExitAnimation);
        } else {
            int height = splashScreenView.getHeight();
            int width = splashScreenView.getWidth() / 2;
            int iSqrt = (int) (((double) (((int) Math.sqrt((width * width) + (height * height))) * 1.25f)) + 0.5d);
            int[] iArr = {-1, -1, 0};
            float[] fArr = {0.0f, 0.8f, 1.0f};
            SplashScreenExitAnimationUtils.RadialVanishAnimation radialVanishAnimation = new SplashScreenExitAnimationUtils.RadialVanishAnimation(splashScreenView.getContext());
            Point point = new Point();
            radialVanishAnimation.mCircleCenter = point;
            radialVanishAnimation.mVanishMatrix = new Matrix();
            Paint paint = new Paint(1);
            radialVanishAnimation.mVanishPaint = paint;
            radialVanishAnimation.mView = splashScreenView;
            splashScreenView.addView(radialVanishAnimation);
            if (radialVanishAnimation.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                f = f4;
                i = 0;
                ((ViewGroup.MarginLayoutParams) radialVanishAnimation.getLayoutParams()).setMargins(0, 0, 0, 0);
            } else {
                f = f4;
                i = 0;
            }
            paint.setAlpha(i);
            VarHandle.storeStoreFence();
            point.set(width, i);
            radialVanishAnimation.mFinishRadius = iSqrt;
            paint.setShader(new RadialGradient(0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP));
            paint.setBlendMode(BlendMode.DST_OUT);
            if (surfaceControl == null || !surfaceControl.isValid()) {
                shiftUpAnimation = null;
                view = null;
            } else {
                view = new View(splashScreenView.getContext());
                view.setBackgroundColor(splashScreenView.getInitBackgroundColor());
                splashScreenView.addView(view, new ViewGroup.LayoutParams(-1, i2));
                shiftUpAnimation = new SplashScreenExitAnimationUtils.ShiftUpAnimation();
                shiftUpAnimation.mTmpTransform = new Matrix();
                float f5 = rect2.top;
                shiftUpAnimation.mFromYDelta = f5 - Math.max(f5, f2);
                shiftUpAnimation.mToYDelta = -i2;
                shiftUpAnimation.mOccludeHoleView = view;
                shiftUpAnimation.mApplier = new SyncRtSurfaceTransactionApplier(view);
                shiftUpAnimation.mFirstWindowSurface = surfaceControl;
                shiftUpAnimation.mSplashScreenView = splashScreenView;
                shiftUpAnimation.mTransactionPool = transactionPool;
                shiftUpAnimation.mFirstWindowFrame = rect2;
                shiftUpAnimation.mMainWindowShiftLength = i2;
                VarHandle.storeStoreFence();
            }
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(iMax);
            valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
            valueAnimatorOfFloat.addListener(splashScreenExitAnimation);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.shared.startingsurface.SplashScreenExitAnimationUtils.1
                public final /* synthetic */ View val$finalOccludeHoleView;
                public final /* synthetic */ RadialVanishAnimation val$radialVanishAnimation;
                public final /* synthetic */ ViewGroup val$splashScreenView;

                public AnonymousClass1(ViewGroup splashScreenView2, RadialVanishAnimation radialVanishAnimation2, View view2) {
                    viewGroup = splashScreenView2;
                    radialVanishAnimation = radialVanishAnimation2;
                    view = view2;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ShiftUpAnimation shiftUpAnimation2 = shiftUpAnimation;
                    if (shiftUpAnimation2 != null) {
                        TransactionPool transactionPool2 = shiftUpAnimation2.mTransactionPool;
                        SurfaceControl surfaceControl2 = shiftUpAnimation2.mFirstWindowSurface;
                        if (surfaceControl2 != null && surfaceControl2.isValid()) {
                            SurfaceControl.Transaction transactionAcquire = transactionPool2.acquire();
                            if (shiftUpAnimation2.mSplashScreenView.isAttachedToWindow()) {
                                transactionAcquire.setFrameTimelineVsync(Choreographer.getSfInstance().getVsyncId());
                                shiftUpAnimation2.mApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(shiftUpAnimation2.mFirstWindowSurface).withWindowCrop((Rect) null).withMergeTransaction(transactionAcquire).build()});
                            } else {
                                transactionAcquire.setWindowCrop(shiftUpAnimation2.mFirstWindowSurface, null);
                                transactionAcquire.apply();
                            }
                            transactionPool2.release(transactionAcquire);
                            Choreographer sfInstance = Choreographer.getSfInstance();
                            SurfaceControl surfaceControl3 = shiftUpAnimation2.mFirstWindowSurface;
                            Objects.requireNonNull(surfaceControl3);
                            SplashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0 splashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0 = new SplashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0();
                            splashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0.f$0 = surfaceControl3;
                            VarHandle.storeStoreFence();
                            sfInstance.postCallback(4, splashScreenExitAnimationUtils$ShiftUpAnimation$$ExternalSyntheticLambda0, null);
                        }
                    }
                    viewGroup.removeView(radialVanishAnimation);
                    viewGroup.removeView(view);
                }
            });
            SplashScreenExitAnimationUtils$$ExternalSyntheticLambda1 splashScreenExitAnimationUtils$$ExternalSyntheticLambda1 = new SplashScreenExitAnimationUtils$$ExternalSyntheticLambda1();
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$0 = i3;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$1 = iMax;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$2 = splashScreenView2;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$3 = f3;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$4 = f;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$5 = i4;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$6 = integer;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$7 = radialVanishAnimation2;
            splashScreenExitAnimationUtils$$ExternalSyntheticLambda1.f$8 = shiftUpAnimation;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(splashScreenExitAnimationUtils$$ExternalSyntheticLambda1);
        }
        valueAnimatorOfFloat.start();
    }
}
