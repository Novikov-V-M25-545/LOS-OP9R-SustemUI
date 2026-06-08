package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.view.SurfaceControl;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.bubbles.DismissViewUtils;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.phone.PipMotionHelper;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipDismissTargetHandler implements ViewTreeObserver.OnPreDrawListener, PipDisplayLayoutState.DisplayIdListener {
    public Context mContext;
    public int mDismissAreaHeight;
    public boolean mEnableDismissDragToEdge;
    public MagnetizedObject.MagneticTarget mMagneticTarget;
    public PipMotionHelper.AnonymousClass1 mMagnetizedPip;
    public ShellExecutor mMainExecutor;
    public PipMotionHelper mMotionHelper;
    public PipUiEventLogger mPipUiEventLogger;
    public int mTargetSize;
    public DismissCircleView mTargetView;
    public DismissView mTargetViewContainer;
    public SurfaceControl mTaskLeash;
    public WindowInsets mWindowInsets;
    public WindowManager mWindowManager;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PipDismissTargetHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements MagnetizedObject.MagnetListener {
        public /* synthetic */ PipDismissTargetHandler this$0;

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public final void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            PipDismissTargetHandler pipDismissTargetHandler = this.this$0;
            if (pipDismissTargetHandler.mEnableDismissDragToEdge) {
                ShellExecutor shellExecutor = pipDismissTargetHandler.mMainExecutor;
                PipDismissTargetHandler$1$$ExternalSyntheticLambda0 pipDismissTargetHandler$1$$ExternalSyntheticLambda0 = new PipDismissTargetHandler$1$$ExternalSyntheticLambda0();
                pipDismissTargetHandler$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).executeDelayed(pipDismissTargetHandler$1$$ExternalSyntheticLambda0, 0L);
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public final void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            PipDismissTargetHandler pipDismissTargetHandler = this.this$0;
            if (pipDismissTargetHandler.mEnableDismissDragToEdge) {
                pipDismissTargetHandler.showDismissTargetMaybe();
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public final void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject, float f, float f2, boolean z) {
            PipDismissTargetHandler pipDismissTargetHandler = this.this$0;
            if (!z) {
                pipDismissTargetHandler.mMotionHelper.mSpringingToTouch = true;
                return;
            }
            pipDismissTargetHandler.mMotionHelper.movetoTarget(f, f2, null, false);
            if (pipDismissTargetHandler.mEnableDismissDragToEdge) {
                pipDismissTargetHandler.mTargetViewContainer.hide();
            }
        }
    }

    public final void cleanUpDismissTarget() {
        if (this.mTargetViewContainer.getParent() != null) {
            this.mWindowManager.removeViewImmediate(this.mTargetViewContainer);
        }
    }

    public final void createOrUpdateDismissTarget() {
        if (this.mTargetViewContainer.getParent() != null) {
            this.mWindowManager.updateViewLayout(this.mTargetViewContainer, getDismissTargetLayoutParams());
            return;
        }
        this.mTargetViewContainer.animator.cancel();
        this.mTargetViewContainer.setVisibility(4);
        this.mTargetViewContainer.getViewTreeObserver().removeOnPreDrawListener(this);
        this.mWindowManager.addView(this.mTargetViewContainer, getDismissTargetLayoutParams());
    }

    public final WindowManager.LayoutParams getDismissTargetLayoutParams() {
        Point point = new Point();
        this.mWindowManager.getDefaultDisplay().getRealSize(point);
        int iMin = Math.min(point.y, this.mDismissAreaHeight);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, iMin, 0, point.y - iMin, 2024, 280, -3);
        layoutParams.setTitle("pip-dismiss-overlay");
        layoutParams.privateFlags |= 16;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        return layoutParams;
    }

    public final void init() {
        if (this.mTargetViewContainer != null) {
            cleanUpDismissTarget();
        }
        Resources resources = this.mContext.getResources();
        this.mEnableDismissDragToEdge = resources.getBoolean(R.bool.config_pipEnableDismissDragToEdge);
        this.mDismissAreaHeight = resources.getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height);
        DismissView dismissView = new DismissView(this.mContext);
        this.mTargetViewContainer = dismissView;
        dismissView.config = DismissViewUtils.defaultConfig;
        dismissView.setLayoutParams(new FrameLayout.LayoutParams(-1, dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height), 80));
        dismissView.updatePadding();
        int color = dismissView.getContext().getColor(android.R.color.system_neutral1_900);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb((int) 178.5f, Color.red(color), Color.green(color), Color.blue(color)), 0});
        gradientDrawable.setDither(true);
        gradientDrawable.setAlpha(0);
        dismissView.gradientDrawable = gradientDrawable;
        dismissView.setBackground(gradientDrawable);
        dismissView.circle.setId(R.id.dismiss_view);
        DismissCircleView dismissCircleView = dismissView.circle;
        dismissCircleView.mBackgroundResId = R.drawable.floating_dismiss_background;
        dismissCircleView.mIconSizeResId = R.dimen.floating_dismiss_icon_size;
        dismissCircleView.setBackground(dismissCircleView.getContext().getDrawable(R.drawable.floating_dismiss_background));
        dismissCircleView.mIconView.setImageDrawable(dismissCircleView.getContext().getDrawable(R.drawable.floating_dismiss_ic_close));
        int dimensionPixelSize = dismissCircleView.getResources().getDimensionPixelSize(dismissCircleView.mIconSizeResId);
        dismissCircleView.mIconView.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 17));
        int dimensionPixelSize2 = dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_background_size);
        dismissView.circle.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2, 81));
        dismissView.circle.setTranslationY(dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height));
        DismissView dismissView2 = this.mTargetViewContainer;
        this.mTargetView = dismissView2.circle;
        PipDismissTargetHandler$$ExternalSyntheticLambda0 pipDismissTargetHandler$$ExternalSyntheticLambda0 = new PipDismissTargetHandler$$ExternalSyntheticLambda0();
        pipDismissTargetHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dismissView2.setOnApplyWindowInsetsListener(pipDismissTargetHandler$$ExternalSyntheticLambda0);
        PipMotionHelper pipMotionHelper = this.mMotionHelper;
        if (pipMotionHelper.mMagnetizedPip == null) {
            PipMotionHelper.AnonymousClass1 anonymousClass1 = new PipMotionHelper.AnonymousClass1(pipMotionHelper.mContext, pipMotionHelper.mPipBoundsState.mMotionBoundsState.mBoundsInMotion, FloatProperties.RECT_X, FloatProperties.RECT_Y);
            pipMotionHelper.mMagnetizedPip = anonymousClass1;
            anonymousClass1.flingToTargetEnabled = false;
        }
        PipMotionHelper.AnonymousClass1 anonymousClass12 = pipMotionHelper.mMagnetizedPip;
        this.mMagnetizedPip = anonymousClass12;
        anonymousClass12.associatedTargets.clear();
        PipMotionHelper.AnonymousClass1 anonymousClass13 = this.mMagnetizedPip;
        DismissCircleView dismissCircleView2 = this.mTargetView;
        anonymousClass13.getClass();
        MagnetizedObject.MagneticTarget magneticTarget = new MagnetizedObject.MagneticTarget(dismissCircleView2, 0);
        anonymousClass13.associatedTargets.add(magneticTarget);
        magneticTarget.updateLocationOnScreen();
        this.mMagneticTarget = magneticTarget;
        updateMagneticTargetSize();
        PipMotionHelper.AnonymousClass1 anonymousClass14 = this.mMagnetizedPip;
        PipDismissTargetHandler$$ExternalSyntheticLambda1 pipDismissTargetHandler$$ExternalSyntheticLambda1 = new PipDismissTargetHandler$$ExternalSyntheticLambda1();
        pipDismissTargetHandler$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        anonymousClass14.animateStuckToTarget = pipDismissTargetHandler$$ExternalSyntheticLambda1;
        AnonymousClass1 anonymousClass15 = new AnonymousClass1();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        anonymousClass14.magnetListener = anonymousClass15;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        if (this.mTargetViewContainer != null) {
            cleanUpDismissTarget();
        }
        this.mContext = context;
        this.mWindowManager = (WindowManager) context.getSystemService(WindowManager.class);
        init();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.mTargetViewContainer.getViewTreeObserver().removeOnPreDrawListener(this);
        if (this.mTaskLeash != null) {
            SurfaceControl surfaceControl = this.mTargetViewContainer.getViewRootImpl().getSurfaceControl();
            if (surfaceControl.isValid()) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                transaction.setRelativeLayer(surfaceControl, this.mTaskLeash, -1);
                transaction.apply();
                return true;
            }
        }
        return true;
    }

    public final void showDismissTargetMaybe() {
        if (this.mEnableDismissDragToEdge) {
            this.mMagneticTarget.updateLocationOnScreen();
            createOrUpdateDismissTarget();
            if (this.mTargetViewContainer.getVisibility() != 0) {
                this.mTargetViewContainer.getViewTreeObserver().addOnPreDrawListener(this);
            }
            this.mTargetViewContainer.show();
        }
    }

    public final void updateMagneticTargetSize() {
        if (this.mTargetView == null) {
            return;
        }
        DismissView dismissView = this.mTargetViewContainer;
        if (dismissView != null) {
            dismissView.updateResources();
        }
        Resources resources = this.mContext.getResources();
        this.mTargetSize = resources.getDimensionPixelSize(R.dimen.dismiss_circle_size);
        this.mDismissAreaHeight = resources.getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height);
        this.mMagneticTarget.magneticFieldRadiusPx = (int) (1.0f * this.mTargetSize * 1.25f);
    }
}
