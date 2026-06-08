package com.android.systemui.accessibility;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.util.Log;
import android.util.Property;
import android.view.IRotationWatcher;
import android.view.IWindowManager;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.util.leak.RotationUtils;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class FullscreenMagnificationController implements ComponentCallbacks {
    public static final boolean DEBUG = Log.isLoggable("FullscreenMagController", 3);
    public static final Region sEmptyRegion = new Region();
    public final AccessibilityManager mAccessibilityManager;
    public int mActivationState;
    public int mBorderOffset;
    public int mBorderStoke;
    public final Configuration mConfiguration;
    public final Context mContext;
    public String mCurrentDisplayUniqueId;
    public final int mDisplayId;
    public final AnonymousClass2 mDisplayListener;
    public final DisplayManager mDisplayManager;
    public final Executor mExecutor;
    public final Handler mHandler;
    public final FullscreenMagnificationController$$ExternalSyntheticLambda0 mHideBorderImmediatelyRunnable;
    public final IWindowManager mIWindowManager;
    public final long mLongAnimationTimeMs;
    public int mRotation;
    public final AnonymousClass1 mRotationWatcher;
    public final Supplier mScvhSupplier;
    public boolean mShouldAttachOverlay;
    public final FullscreenMagnificationController$$ExternalSyntheticLambda0 mShowBorderRunnable;
    ValueAnimator mShowHideBorderAnimator;
    public final SurfaceControl.Transaction mTransaction;
    public final Rect mWindowBounds;
    public final WindowManager mWindowManager;
    public SurfaceControlViewHost mSurfaceControlViewHost = null;
    public SurfaceControl mBorderSurfaceControl = null;
    public View mFullscreenBorder = null;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.FullscreenMagnificationController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ FullscreenMagnificationController this$0;

        public /* synthetic */ AnonymousClass3(FullscreenMagnificationController fullscreenMagnificationController, int i) {
            this.$r8$classId = i;
            this.this$0 = fullscreenMagnificationController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    Handler handler = this.this$0.mHandler;
                    FullscreenMagnificationController$3$$ExternalSyntheticLambda0 fullscreenMagnificationController$3$$ExternalSyntheticLambda0 = new FullscreenMagnificationController$3$$ExternalSyntheticLambda0(0);
                    fullscreenMagnificationController$3$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler.post(fullscreenMagnificationController$3$$ExternalSyntheticLambda0);
                    break;
                default:
                    Handler handler2 = this.this$0.mHandler;
                    FullscreenMagnificationController$3$$ExternalSyntheticLambda0 fullscreenMagnificationController$3$$ExternalSyntheticLambda02 = new FullscreenMagnificationController$3$$ExternalSyntheticLambda0(1);
                    fullscreenMagnificationController$3$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler2.post(fullscreenMagnificationController$3$$ExternalSyntheticLambda02);
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.android.systemui.accessibility.FullscreenMagnificationController$1] */
    public FullscreenMagnificationController(Context context, Handler handler, Executor executor, DisplayManager displayManager, AccessibilityManager accessibilityManager, WindowManager windowManager, IWindowManager iWindowManager, Supplier supplier, SurfaceControl.Transaction transaction) {
        FullscreenMagnificationController$$ExternalSyntheticLambda0 fullscreenMagnificationController$$ExternalSyntheticLambda0 = new FullscreenMagnificationController$$ExternalSyntheticLambda0(0);
        fullscreenMagnificationController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideBorderImmediatelyRunnable = fullscreenMagnificationController$$ExternalSyntheticLambda0;
        FullscreenMagnificationController$$ExternalSyntheticLambda0 fullscreenMagnificationController$$ExternalSyntheticLambda02 = new FullscreenMagnificationController$$ExternalSyntheticLambda0(1);
        fullscreenMagnificationController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShowBorderRunnable = fullscreenMagnificationController$$ExternalSyntheticLambda02;
        this.mRotationWatcher = new IRotationWatcher.Stub() { // from class: com.android.systemui.accessibility.FullscreenMagnificationController.1
            public final void onRotationChanged(int i) {
                FullscreenMagnificationController fullscreenMagnificationController = FullscreenMagnificationController.this;
                boolean z = FullscreenMagnificationController.DEBUG;
                fullscreenMagnificationController.handleScreenRotation();
            }
        };
        this.mShouldAttachOverlay = true;
        this.mActivationState = 0;
        this.mContext = context;
        this.mHandler = handler;
        this.mExecutor = executor;
        this.mAccessibilityManager = accessibilityManager;
        this.mWindowManager = windowManager;
        this.mIWindowManager = iWindowManager;
        this.mWindowBounds = windowManager.getCurrentWindowMetrics().getBounds();
        this.mTransaction = transaction;
        this.mScvhSupplier = supplier;
        updateDimensions();
        this.mDisplayId = context.getDisplayId();
        this.mConfiguration = new Configuration(context.getResources().getConfiguration());
        this.mLongAnimationTimeMs = context.getResources().getInteger(R.integer.config_longAnimTime);
        this.mCurrentDisplayUniqueId = context.getDisplayNoVerify().getUniqueId();
        this.mDisplayManager = displayManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayListener = anonymousClass2;
    }

    public void applyCornerRadiusToBorder() {
        View view = this.mFullscreenBorder;
        if (view == null || !(view.getBackground() instanceof GradientDrawable)) {
            return;
        }
        float windowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(this.mContext);
        GradientDrawable gradientDrawable = (GradientDrawable) this.mFullscreenBorder.getBackground();
        gradientDrawable.setStroke(this.mBorderStoke, this.mContext.getResources().getColor(com.android.wm.shell.R.color.magnification_border_color, this.mContext.getTheme()));
        gradientDrawable.setCornerRadius(windowCornerRadius);
    }

    public void cleanUpBorder() {
        this.mContext.unregisterComponentCallbacks(this);
        this.mDisplayManager.unregisterDisplayListener(this.mDisplayListener);
        SurfaceControlViewHost surfaceControlViewHost = this.mSurfaceControlViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mSurfaceControlViewHost = null;
        }
        SurfaceControl surfaceControl = this.mBorderSurfaceControl;
        if (surfaceControl != null) {
            this.mTransaction.reparent(surfaceControl, null).apply();
            this.mBorderSurfaceControl.release();
            this.mBorderSurfaceControl = null;
        }
        if (this.mFullscreenBorder != null) {
            if (this.mHandler.hasCallbacks(this.mHideBorderImmediatelyRunnable)) {
                this.mHandler.removeCallbacks(this.mHideBorderImmediatelyRunnable);
            }
            if (this.mHandler.hasCallbacks(this.mShowBorderRunnable)) {
                this.mHandler.removeCallbacks(this.mShowBorderRunnable);
            }
            this.mFullscreenBorder = null;
            try {
                this.mIWindowManager.removeRotationWatcher(this.mRotationWatcher);
            } catch (Exception e) {
                Log.w("FullscreenMagController", "Failed to remove rotation watcher", e);
            }
        }
        this.mShouldAttachOverlay = true;
        setState(0);
    }

    public ValueAnimator createHideTargetAnimator(View view) {
        ValueAnimator valueAnimator = this.mShowHideBorderAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(this.mLongAnimationTimeMs);
        objectAnimatorOfFloat.addListener(new AnonymousClass3(this, 1));
        return objectAnimatorOfFloat;
    }

    public ValueAnimator createShowTargetAnimator(View view) {
        ValueAnimator valueAnimator = this.mShowHideBorderAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setDuration(this.mLongAnimationTimeMs);
        objectAnimatorOfFloat.addListener(new AnonymousClass3(this, 0));
        return objectAnimatorOfFloat;
    }

    public int getState() {
        return this.mActivationState;
    }

    public final void handleScreenRotation() {
        if (this.mFullscreenBorder != null) {
            if (this.mHandler.hasCallbacks(this.mShowBorderRunnable)) {
                this.mHandler.removeCallbacks(this.mShowBorderRunnable);
            }
            this.mHandler.postAtFrontOfQueue(this.mHideBorderImmediatelyRunnable);
            this.mHandler.postDelayed(this.mShowBorderRunnable, this.mLongAnimationTimeMs);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int iDiff = configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
        onConfigurationChanged(iDiff);
    }

    public final void setState(int i) {
        if (DEBUG) {
            Log.d("FullscreenMagController", "setState from " + this.mActivationState + " to " + i);
        }
        this.mActivationState = i;
    }

    public final void updateDimensions() {
        this.mBorderOffset = this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.magnifier_border_width_fullscreen_with_offset) - this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.magnifier_border_width_fullscreen);
        this.mBorderStoke = this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.magnifier_border_width_fullscreen_with_offset);
    }

    public void onConfigurationChanged(int i) {
        boolean z;
        if ((i & LineageHardwareManager.FEATURE_AUTO_CONTRAST) == 0 && (i & LineageHardwareManager.FEATURE_VIBRATOR) == 0 && (i & 128) == 0) {
            z = false;
        } else {
            updateDimensions();
            this.mWindowBounds.set(this.mWindowManager.getCurrentWindowMetrics().getBounds());
            z = true;
        }
        if (this.mFullscreenBorder == null) {
            return;
        }
        if (z) {
            this.mSurfaceControlViewHost.relayout((this.mBorderOffset * 2) + this.mWindowBounds.width(), (this.mBorderOffset * 2) + this.mWindowBounds.height());
            SurfaceControl.Transaction transaction = this.mTransaction;
            SurfaceControl surfaceControl = this.mBorderSurfaceControl;
            int i2 = this.mBorderOffset;
            transaction.setPosition(surfaceControl, -i2, -i2).apply();
        }
        int rotation = RotationUtils.getRotation(this.mContext);
        if (rotation != this.mRotation) {
            this.mRotation = rotation;
            handleScreenRotation();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.FullscreenMagnificationController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DisplayManager.DisplayListener {
        public /* synthetic */ FullscreenMagnificationController this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            String uniqueId = this.this$0.mContext.getDisplayNoVerify().getUniqueId();
            if (uniqueId.equals(this.this$0.mCurrentDisplayUniqueId)) {
                return;
            }
            FullscreenMagnificationController fullscreenMagnificationController = this.this$0;
            fullscreenMagnificationController.mCurrentDisplayUniqueId = uniqueId;
            Handler handler = fullscreenMagnificationController.mHandler;
            FullscreenMagnificationController$$ExternalSyntheticLambda0 fullscreenMagnificationController$$ExternalSyntheticLambda0 = new FullscreenMagnificationController$$ExternalSyntheticLambda0(2);
            fullscreenMagnificationController$$ExternalSyntheticLambda0.f$0 = fullscreenMagnificationController;
            VarHandle.storeStoreFence();
            handler.post(fullscreenMagnificationController$$ExternalSyntheticLambda0);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
