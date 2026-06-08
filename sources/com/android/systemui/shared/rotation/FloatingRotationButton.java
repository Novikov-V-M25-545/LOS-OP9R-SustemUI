package com.android.systemui.shared.rotation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.shared.navigationbar.KeyButtonRipple;
import com.android.systemui.shared.rotation.FloatingRotationButtonPositionCalculator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FloatingRotationButton {
    public AnimatedVectorDrawable mAnimatedDrawable;
    public int mButtonDiameterResource;
    public int mContainerSize;
    public int mContentDescriptionResource;
    public Context mContext;
    public int mDisplayRotation;
    public int mFloatingRotationBtnPositionLeftResource;
    public boolean mIsShowing;
    public boolean mIsTaskbarStashed;
    public boolean mIsTaskbarVisible;
    public ViewGroup mKeyButtonContainer;
    public FloatingRotationButtonView mKeyButtonView;
    public int mMinMarginResource;
    public FloatingRotationButtonPositionCalculator.Position mPosition;
    public FloatingRotationButtonPositionCalculator mPositionCalculator;
    public RotationButtonController mRotationButtonController;
    public int mRoundedContentPaddingResource;
    public int mTaskbarBottomMarginResource;
    public int mTaskbarLeftMarginResource;
    public NavigationBarView.AnonymousClass2 mUpdatesCallback;
    public WindowManager mWindowManager;

    public final WindowManager.LayoutParams adjustViewPositionAndCreateLayoutParams() {
        int i = this.mContainerSize;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i, 0, 0, 2024, 8, -3);
        layoutParams.privateFlags |= 16;
        layoutParams.setTitle("FloatingRotationButton");
        layoutParams.setFitInsetsTypes(0);
        int rotation = this.mWindowManager.getDefaultDisplay().getRotation();
        this.mDisplayRotation = rotation;
        FloatingRotationButtonPositionCalculator.Position positionCalculatePosition = this.mPositionCalculator.calculatePosition(rotation, this.mIsTaskbarVisible, this.mIsTaskbarStashed);
        this.mPosition = positionCalculatePosition;
        layoutParams.gravity = positionCalculatePosition.gravity;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mKeyButtonView.getLayoutParams();
        FloatingRotationButtonPositionCalculator.Position position = this.mPosition;
        layoutParams2.gravity = position.gravity;
        updateTranslation(position, false);
        return layoutParams;
    }

    public final void hide() {
        if (this.mIsShowing) {
            this.mWindowManager.removeViewImmediate(this.mKeyButtonContainer);
            this.mIsShowing = false;
            NavigationBarView.AnonymousClass2 anonymousClass2 = this.mUpdatesCallback;
            if (anonymousClass2 != null) {
                anonymousClass2.this$0.notifyActiveTouchRegions();
            }
        }
    }

    public final void updateDimensionResources() {
        Resources resources = this.mContext.getResources();
        int iMax = Math.max(resources.getDimensionPixelSize(this.mMinMarginResource), resources.getDimensionPixelSize(this.mRoundedContentPaddingResource));
        int dimensionPixelSize = resources.getDimensionPixelSize(this.mTaskbarLeftMarginResource);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(this.mTaskbarBottomMarginResource);
        boolean z = resources.getBoolean(this.mFloatingRotationBtnPositionLeftResource);
        FloatingRotationButtonPositionCalculator floatingRotationButtonPositionCalculator = new FloatingRotationButtonPositionCalculator();
        floatingRotationButtonPositionCalculator.defaultMargin = iMax;
        floatingRotationButtonPositionCalculator.taskbarMarginLeft = dimensionPixelSize;
        floatingRotationButtonPositionCalculator.taskbarMarginBottom = dimensionPixelSize2;
        floatingRotationButtonPositionCalculator.floatingRotationButtonPositionLeft = z;
        VarHandle.storeStoreFence();
        this.mPositionCalculator = floatingRotationButtonPositionCalculator;
        int dimensionPixelSize3 = resources.getDimensionPixelSize(this.mButtonDiameterResource);
        this.mKeyButtonView.mDiameter = dimensionPixelSize3;
        this.mContainerSize = Math.max(iMax, Math.max(dimensionPixelSize, dimensionPixelSize2)) + dimensionPixelSize3;
    }

    public final void updateIcon(int i, int i2) {
        FloatingRotationButtonView floatingRotationButtonView = this.mKeyButtonView;
        if (this.mRotationButtonController != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) floatingRotationButtonView.getContext().getDrawable(this.mRotationButtonController.mIconResId);
            this.mAnimatedDrawable = animatedVectorDrawable;
            animatedVectorDrawable.setBounds(0, 0, floatingRotationButtonView.getWidth(), floatingRotationButtonView.getHeight());
        }
        floatingRotationButtonView.setImageDrawable(this.mAnimatedDrawable);
        floatingRotationButtonView.getDrawable().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        floatingRotationButtonView.mOvalBgPaint.setColor(Color.valueOf(Color.red(i2), Color.green(i2), Color.blue(i2), 0.92f).toArgb());
        floatingRotationButtonView.mRipple.mType = KeyButtonRipple.Type.OVAL;
    }

    public final void updateTranslation(FloatingRotationButtonPositionCalculator.Position position, boolean z) {
        FloatingRotationButtonView floatingRotationButtonView = this.mKeyButtonView;
        int i = position.translationX;
        int i2 = position.translationY;
        if (!z) {
            floatingRotationButtonView.setTranslationX(i);
            floatingRotationButtonView.setTranslationY(i2);
            return;
        }
        ViewPropertyAnimator interpolator = floatingRotationButtonView.animate().translationX(i).translationY(i2).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator());
        FloatingRotationButton$$ExternalSyntheticLambda0 floatingRotationButton$$ExternalSyntheticLambda0 = new FloatingRotationButton$$ExternalSyntheticLambda0(0);
        floatingRotationButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        interpolator.withEndAction(floatingRotationButton$$ExternalSyntheticLambda0).start();
    }
}
