package com.android.wm.shell.common.split;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.util.Log;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SurfaceUtils;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitDecorManager extends WindowlessWindowManager {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Map mAnimFinishCallbacks;
    public SurfaceControl mBackgroundLeash;
    public ValueAnimator mFadeAnimator;
    public SurfaceControl mGapBackgroundLeash;
    public SurfaceControl mHostLeash;
    public Drawable mIcon;
    public SurfaceControl mIconLeash;
    public IconProvider mIconProvider;
    public int mIconSize;
    public Rect mInstantaneousBounds;
    public boolean mIsCurrentlyChanging;
    public int mOffsetX;
    public int mOffsetY;
    public Rect mOldMainBounds;
    public Rect mOldSideBounds;
    public int mRunningAnimationCount;
    public SurfaceControl mScreenshot;
    public ValueAnimator mScreenshotAnimator;
    public boolean mShown;
    public ImageView mVeilIconView;
    public SurfaceControlViewHost mViewHost;

    public static float[] getResizingBackgroundColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int backgroundColor = runningTaskInfo.taskDescription.getBackgroundColor();
        if (backgroundColor == -1) {
            backgroundColor = -1;
        }
        return Color.valueOf(backgroundColor).getComponents();
    }

    public final void cancelRunningAnimations() {
        ValueAnimator valueAnimator = this.mFadeAnimator;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.mFadeAnimator.cancel();
            }
            this.mFadeAnimator = null;
        }
        ValueAnimator valueAnimator2 = this.mScreenshotAnimator;
        if (valueAnimator2 != null) {
            if (valueAnimator2.isRunning()) {
                this.mScreenshotAnimator.cancel();
            }
            this.mScreenshotAnimator = null;
        }
    }

    public final void drawNextVeilFrameForSwapAnimation(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, SurfaceControl.Transaction transaction, boolean z, SurfaceControl surfaceControl, float f, float f2) {
        ActivityInfo activityInfo;
        ValueAnimator valueAnimator;
        if (this.mVeilIconView == null) {
            return;
        }
        if (!this.mIsCurrentlyChanging) {
            this.mIsCurrentlyChanging = true;
        }
        this.mInstantaneousBounds.set(rect);
        this.mOffsetX = (int) f;
        this.mOffsetY = (int) f2;
        transaction.setLayer(surfaceControl, z ? -10 : 20);
        if (!this.mShown && (valueAnimator = this.mFadeAnimator) != null && valueAnimator.isRunning()) {
            this.mFadeAnimator.cancel();
        }
        if (this.mBackgroundLeash == null) {
            SurfaceControl surfaceControlMakeColorLayer = SurfaceUtils.makeColorLayer(this.mHostLeash, "ResizingBackground");
            this.mBackgroundLeash = surfaceControlMakeColorLayer;
            transaction.setColor(surfaceControlMakeColorLayer, getResizingBackgroundColor(runningTaskInfo)).setLayer(this.mBackgroundLeash, 2147483646);
        }
        if (this.mIcon == null && (activityInfo = runningTaskInfo.topActivityInfo) != null) {
            Drawable icon = this.mIconProvider.getIcon(activityInfo);
            this.mIcon = icon;
            this.mVeilIconView.setImageDrawable(icon);
            this.mVeilIconView.setVisibility(0);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mViewHost.getView().getLayoutParams();
            int i = this.mIconSize;
            layoutParams.width = i;
            layoutParams.height = i;
            this.mViewHost.relayout(layoutParams);
            transaction.setLayer(this.mIconLeash, Integer.MAX_VALUE);
        }
        transaction.setPosition(this.mIconLeash, ((rect.width() / 2) - (this.mIconSize / 2)) - this.mOffsetX, ((rect.height() / 2) - (this.mIconSize / 2)) - this.mOffsetY);
        if (this.mShown) {
            return;
        }
        startFadeAnimation(true, false, null, false);
        this.mShown = true;
    }

    public final void fadeOutDecor(Runnable runnable, boolean z) {
        if (!this.mShown) {
            runnable.run();
            return;
        }
        ValueAnimator valueAnimator = this.mFadeAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mFadeAnimator.cancel();
        }
        startFadeAnimation(false, true, runnable, z);
        this.mShown = false;
    }

    public final void fadeOutVeilAndCleanUp(SurfaceControl.Transaction transaction) {
        if (this.mVeilIconView == null) {
            return;
        }
        transaction.setPosition(this.mIconLeash, (this.mInstantaneousBounds.width() / 2.0f) - (this.mIconSize / 2.0f), (this.mInstantaneousBounds.height() / 2.0f) - (this.mIconSize / 2.0f));
        this.mIsCurrentlyChanging = false;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mInstantaneousBounds.setEmpty();
        fadeOutDecor(new SplitDecorManager$$ExternalSyntheticLambda0(), true);
    }

    public final SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setContainerLayer().setName("SplitDecorManager").setHidden(true).setParent(this.mHostLeash).setCallsite("SplitDecorManager#attachToParentSurface").build();
        this.mIconLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public final void inflate(Context context, SurfaceControl surfaceControl) {
        if (this.mIconLeash == null || this.mViewHost == null) {
            Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
            this.mHostLeash = surfaceControl;
            this.mViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), this, "SplitDecorManager");
            this.mIconSize = contextCreateWindowContext.getResources().getDimensionPixelSize(R.dimen.split_icon_size);
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.split_decor, (ViewGroup) null);
            this.mVeilIconView = (ImageView) frameLayout.findViewById(R.id.split_resizing_icon);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2038, 24, -3);
            int i = this.mIconSize;
            layoutParams.width = i;
            layoutParams.height = i;
            layoutParams.token = new Binder();
            layoutParams.setTitle("SplitDecorManager");
            layoutParams.privateFlags |= 536870976;
            layoutParams.inputFeatures |= 1;
            this.mViewHost.setView(frameLayout, layoutParams);
        }
    }

    public final void onResized(SurfaceControl.Transaction transaction, final Consumer consumer) {
        SplitDecorManager$$ExternalSyntheticLambda1 splitDecorManager$$ExternalSyntheticLambda1 = (consumer == null || this.mRunningAnimationCount <= 0) ? null : new SplitDecorManager$$ExternalSyntheticLambda1();
        final int i = 1;
        if (splitDecorManager$$ExternalSyntheticLambda1 != null) {
            this.mRunningAnimationCount++;
            this.mAnimFinishCallbacks.put(splitDecorManager$$ExternalSyntheticLambda1, Boolean.FALSE);
        }
        ValueAnimator valueAnimator = this.mScreenshotAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mScreenshotAnimator.cancel();
        }
        if (consumer != null) {
            this.mAnimFinishCallbacks.put(consumer, Boolean.FALSE);
        }
        SurfaceControl surfaceControl = this.mScreenshot;
        final int i2 = 0;
        if (surfaceControl != null) {
            transaction.setPosition(surfaceControl, this.mOffsetX, this.mOffsetY);
            final SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.mScreenshotAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(133L);
            ValueAnimator valueAnimator2 = this.mScreenshotAnimator;
            SplitDecorManager$$ExternalSyntheticLambda4 splitDecorManager$$ExternalSyntheticLambda4 = new SplitDecorManager$$ExternalSyntheticLambda4();
            splitDecorManager$$ExternalSyntheticLambda4.f$0 = this;
            splitDecorManager$$ExternalSyntheticLambda4.f$1 = transaction2;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(splitDecorManager$$ExternalSyntheticLambda4);
            this.mScreenshotAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.common.split.SplitDecorManager.1
                public final /* synthetic */ SplitDecorManager this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i2) {
                        case 0:
                            SplitDecorManager splitDecorManager = this.this$0;
                            splitDecorManager.mRunningAnimationCount--;
                            transaction2.remove(splitDecorManager.mScreenshot);
                            transaction2.apply();
                            transaction2.close();
                            SplitDecorManager splitDecorManager2 = this.this$0;
                            splitDecorManager2.mScreenshot = null;
                            splitDecorManager2.updateCallbackStatus(consumer, true);
                            break;
                        default:
                            this.this$0.releaseDecor(transaction2);
                            transaction2.apply();
                            transaction2.close();
                            this.this$0.updateCallbackStatus(consumer, true);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    switch (i2) {
                        case 0:
                            this.this$0.mRunningAnimationCount++;
                            break;
                        default:
                            super.onAnimationStart(animator);
                            break;
                    }
                }
            });
            this.mScreenshotAnimator.start();
        }
        if (this.mVeilIconView == null) {
            updateCallbackStatus(consumer, false);
        } else {
            this.mIsCurrentlyChanging = false;
            this.mOffsetX = 0;
            this.mOffsetY = 0;
            this.mOldMainBounds.setEmpty();
            this.mOldSideBounds.setEmpty();
            this.mInstantaneousBounds.setEmpty();
            ValueAnimator valueAnimator3 = this.mFadeAnimator;
            if (valueAnimator3 != null && valueAnimator3.isRunning() && !this.mShown) {
                final SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
                this.mFadeAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.common.split.SplitDecorManager.1
                    public final /* synthetic */ SplitDecorManager this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i) {
                            case 0:
                                SplitDecorManager splitDecorManager = this.this$0;
                                splitDecorManager.mRunningAnimationCount--;
                                transaction3.remove(splitDecorManager.mScreenshot);
                                transaction3.apply();
                                transaction3.close();
                                SplitDecorManager splitDecorManager2 = this.this$0;
                                splitDecorManager2.mScreenshot = null;
                                splitDecorManager2.updateCallbackStatus(consumer, true);
                                break;
                            default:
                                this.this$0.releaseDecor(transaction3);
                                transaction3.apply();
                                transaction3.close();
                                this.this$0.updateCallbackStatus(consumer, true);
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        switch (i) {
                            case 0:
                                this.this$0.mRunningAnimationCount++;
                                break;
                            default:
                                super.onAnimationStart(animator);
                                break;
                        }
                    }
                });
            } else if (this.mShown) {
                if (consumer != null) {
                    this.mAnimFinishCallbacks.put(consumer, Boolean.TRUE);
                }
                fadeOutDecor(new SplitDecorManager$$ExternalSyntheticLambda0(), false);
            } else {
                releaseDecor(transaction);
                updateCallbackStatus(consumer, false);
            }
        }
        if (splitDecorManager$$ExternalSyntheticLambda1 != null) {
            this.mRunningAnimationCount--;
            updateCallbackStatus(splitDecorManager$$ExternalSyntheticLambda1, false);
        }
    }

    public final void release(SurfaceControl.Transaction transaction) {
        cancelRunningAnimations();
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mViewHost = null;
        }
        SurfaceControl surfaceControl = this.mIconLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mIconLeash = null;
        }
        SurfaceControl surfaceControl2 = this.mBackgroundLeash;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
            this.mBackgroundLeash = null;
        }
        SurfaceControl surfaceControl3 = this.mGapBackgroundLeash;
        if (surfaceControl3 != null) {
            transaction.remove(surfaceControl3);
            this.mGapBackgroundLeash = null;
        }
        SurfaceControl surfaceControl4 = this.mScreenshot;
        if (surfaceControl4 != null) {
            transaction.remove(surfaceControl4);
            this.mScreenshot = null;
        }
        this.mHostLeash = null;
        this.mIcon = null;
        this.mVeilIconView = null;
        this.mIsCurrentlyChanging = false;
        this.mShown = false;
        this.mOldMainBounds.setEmpty();
        this.mOldSideBounds.setEmpty();
        this.mInstantaneousBounds.setEmpty();
    }

    public final void releaseDecor(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mBackgroundLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mBackgroundLeash = null;
        }
        SurfaceControl surfaceControl2 = this.mGapBackgroundLeash;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
            this.mGapBackgroundLeash = null;
        }
        if (this.mIcon != null) {
            this.mVeilIconView.setVisibility(8);
            this.mVeilIconView.setImageDrawable(null);
            transaction.hide(this.mIconLeash);
            this.mIcon = null;
        }
    }

    public final void startFadeAnimation(final boolean z, final boolean z2, Runnable runnable, boolean z3) {
        final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        final SplitDecorManager$$ExternalSyntheticLambda2 splitDecorManager$$ExternalSyntheticLambda2 = new SplitDecorManager$$ExternalSyntheticLambda2();
        splitDecorManager$$ExternalSyntheticLambda2.f$0 = runnable;
        VarHandle.storeStoreFence();
        this.mAnimFinishCallbacks.put(splitDecorManager$$ExternalSyntheticLambda2, Boolean.FALSE);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mFadeAnimator = valueAnimatorOfFloat;
        if (z3) {
            valueAnimatorOfFloat.setStartDelay(300L);
        }
        this.mFadeAnimator.setDuration(133L);
        ValueAnimator valueAnimator = this.mFadeAnimator;
        SplitDecorManager$$ExternalSyntheticLambda3 splitDecorManager$$ExternalSyntheticLambda3 = new SplitDecorManager$$ExternalSyntheticLambda3();
        splitDecorManager$$ExternalSyntheticLambda3.f$0 = this;
        splitDecorManager$$ExternalSyntheticLambda3.f$1 = transaction;
        splitDecorManager$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(splitDecorManager$$ExternalSyntheticLambda3);
        this.mFadeAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitDecorManager.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SplitDecorManager splitDecorManager = SplitDecorManager.this;
                splitDecorManager.mRunningAnimationCount--;
                if (!z) {
                    SurfaceControl surfaceControl = splitDecorManager.mBackgroundLeash;
                    if (surfaceControl != null) {
                        transaction.hide(surfaceControl);
                    }
                    SurfaceControl surfaceControl2 = SplitDecorManager.this.mIconLeash;
                    if (surfaceControl2 != null) {
                        transaction.hide(surfaceControl2);
                    }
                }
                if (z2) {
                    SplitDecorManager.this.releaseDecor(transaction);
                }
                transaction.apply();
                transaction.close();
                SplitDecorManager.this.updateCallbackStatus(splitDecorManager$$ExternalSyntheticLambda2, true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                SplitDecorManager splitDecorManager = SplitDecorManager.this;
                splitDecorManager.mRunningAnimationCount++;
                if (z) {
                    transaction.show(splitDecorManager.mBackgroundLeash).show(SplitDecorManager.this.mIconLeash);
                }
                SurfaceControl surfaceControl = SplitDecorManager.this.mGapBackgroundLeash;
                if (surfaceControl != null) {
                    transaction.setVisibility(surfaceControl, z);
                }
                transaction.apply();
            }
        });
        this.mFadeAnimator.start();
    }

    public final void updateCallbackStatus(Consumer consumer, boolean z) {
        if (consumer == null) {
            return;
        }
        if (this.mAnimFinishCallbacks.get(consumer) == null) {
            Log.e("SplitDecorManager", "Finish callback not found!");
            return;
        }
        this.mAnimFinishCallbacks.put(consumer, Boolean.valueOf(z));
        if (this.mRunningAnimationCount != 0) {
            return;
        }
        for (Map.Entry entry : ((HashMap) this.mAnimFinishCallbacks).entrySet()) {
            ((Consumer) entry.getKey()).accept((Boolean) entry.getValue());
        }
        this.mAnimFinishCallbacks.clear();
    }
}
