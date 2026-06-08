package com.android.systemui.accessibility.floatingmenu;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.view.DisplayCutout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.Prefs;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuAnimationController {
    public PointF mAnimationEndPosition;
    public ValueAnimator mFadeOutAnimator;
    public Handler mHandler;
    public boolean mIsFadeEffectEnabled;
    public MenuView mMenuView;
    public MenuViewAppearance mMenuViewAppearance;
    HashMap mPositionAnimations;
    RadiiAnimator mRadiiAnimator;
    public MenuViewLayer$$ExternalSyntheticLambda0 mSpringAnimationsEndAction;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.floatingmenu.MenuAnimationController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ MenuAnimationController this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MenuPositionProperty extends FloatPropertyCompat {
        public DynamicAnimation.ViewProperty mProperty;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return this.mProperty.getValue((MenuView) obj);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            this.mProperty.setValue((MenuView) obj, f);
        }
    }

    public static SpringForce createSpringForce() {
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(700.0f);
        springForce.setDampingRatio(0.85f);
        return springForce;
    }

    public final void cancelAnimation(DynamicAnimation.ViewProperty viewProperty) {
        if (this.mPositionAnimations.containsKey(viewProperty)) {
            ((DynamicAnimation) this.mPositionAnimations.get(viewProperty)).cancel();
        }
    }

    public final void constrainPositionAndUpdate(PointF pointF, boolean z) {
        MenuView menuView = this.mMenuView;
        Rect menuDraggableBoundsWith = menuView.mMenuViewAppearance.getMenuDraggableBoundsWith(false);
        pointF.offset(-menuDraggableBoundsWith.left, -menuDraggableBoundsWith.top);
        float fMin = 0.0f;
        float f = pointF.x < ((float) menuDraggableBoundsWith.centerX()) ? 0.0f : 1.0f;
        if (pointF.y >= 0.0f && menuDraggableBoundsWith.height() != 0) {
            fMin = Math.min(1.0f, pointF.y / menuDraggableBoundsWith.height());
        }
        if (!z) {
            menuView.onEdgeChangedIfNeeded();
            return;
        }
        Position position = new Position(f, fMin);
        MenuInfoRepository menuInfoRepository = menuView.mMenuViewModel.mInfoRepository;
        menuInfoRepository.mPercentagePosition = position;
        Prefs.get(menuInfoRepository.mCurrentUserContext).edit().putString("AccessibilityFloatingMenuPosition", position.toString()).apply();
        MenuViewAppearance menuViewAppearance = menuView.mMenuViewAppearance;
        Position position2 = menuViewAppearance.mPercentagePosition;
        position2.getClass();
        float f2 = position.mPercentageX;
        float f3 = position.mPercentageY;
        position2.mPercentageX = f2;
        position2.mPercentageY = f3;
        menuViewAppearance.mRadii = MenuViewAppearance.createRadii(menuViewAppearance.getMenuRadius(menuViewAppearance.mTargetFeaturesSize), menuViewAppearance.isMenuOnLeftSide());
        menuView.onEdgeChangedIfNeeded();
        menuView.mAdapter.mBadgeOnLeftSide = !menuView.mMenuViewAppearance.isMenuOnLeftSide();
        menuView.mAdapter.notifyDataSetChanged();
    }

    public FlingAnimation createFlingAnimation(MenuView menuView, MenuPositionProperty menuPositionProperty) {
        return new FlingAnimation(menuView, menuPositionProperty);
    }

    public final void fadeInNowIfEnabled() {
        if (this.mIsFadeEffectEnabled) {
            this.mFadeOutAnimator.cancel();
            this.mHandler.removeCallbacksAndMessages(null);
            this.mMenuView.setAlpha(1.0f);
        }
    }

    public final void fadeOutIfEnabled() {
        Handler handler = this.mHandler;
        if (this.mIsFadeEffectEnabled) {
            this.mFadeOutAnimator.cancel();
            handler.removeCallbacksAndMessages(null);
            ValueAnimator valueAnimator = this.mFadeOutAnimator;
            Objects.requireNonNull(valueAnimator);
            MenuAnimationController$$ExternalSyntheticLambda2 menuAnimationController$$ExternalSyntheticLambda2 = new MenuAnimationController$$ExternalSyntheticLambda2();
            menuAnimationController$$ExternalSyntheticLambda2.f$0 = valueAnimator;
            VarHandle.storeStoreFence();
            handler.postDelayed(menuAnimationController$$ExternalSyntheticLambda2, 3000L);
        }
    }

    public final void flingMenuThenSpringToEdge(float f, float f2, PointF pointF) {
        float fAvoidVerticalDisplayCutout;
        MenuViewAppearance menuViewAppearance = this.mMenuViewAppearance;
        boolean z = false;
        if (!isOnLeftSide() ? f < -750.0f : f < 750.0f) {
            z = true;
        }
        Rect menuDraggableBounds = this.mMenuView.getMenuDraggableBounds();
        float f3 = z ? menuDraggableBounds.left : menuDraggableBounds.right;
        DisplayCutout displayCutout = menuViewAppearance.mWindowManager.getCurrentWindowMetrics().getWindowInsets().getDisplayCutout();
        if (displayCutout == null) {
            fAvoidVerticalDisplayCutout = pointF.y;
        } else {
            fAvoidVerticalDisplayCutout = MenuViewAppearance.avoidVerticalDisplayCutout(pointF.y, menuViewAppearance.calculateActualMenuHeight(), menuDraggableBounds, z ? displayCutout.getBoundingRectLeft() : displayCutout.getBoundingRectRight());
        }
        float f4 = (f3 - pointF.x) * 7.9799995f;
        flingThenSpringMenuWith(DynamicAnimation.TRANSLATION_X, z ? Math.min(f4, f) : Math.max(f4, f), createSpringForce(), Float.valueOf(f3));
        flingThenSpringMenuWith(DynamicAnimation.TRANSLATION_Y, f2, createSpringForce(), fAvoidVerticalDisplayCutout != pointF.y ? Float.valueOf(fAvoidVerticalDisplayCutout) : null);
    }

    public final void flingThenSpringMenuWith(DynamicAnimation.ViewProperty viewProperty, float f, SpringForce springForce, Float f2) {
        viewProperty.toString();
        MenuPositionProperty menuPositionProperty = new MenuPositionProperty();
        menuPositionProperty.mProperty = viewProperty;
        MenuView menuView = this.mMenuView;
        float value = viewProperty.getValue(menuView);
        Rect menuDraggableBounds = menuView.getMenuDraggableBounds();
        DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
        float f3 = viewProperty.equals(anonymousClass1) ? menuDraggableBounds.left : menuDraggableBounds.top;
        float f4 = viewProperty.equals(anonymousClass1) ? menuDraggableBounds.right : menuDraggableBounds.bottom;
        FlingAnimation flingAnimationCreateFlingAnimation = createFlingAnimation(menuView, menuPositionProperty);
        flingAnimationCreateFlingAnimation.setFriction(1.9f);
        flingAnimationCreateFlingAnimation.mVelocity = f;
        flingAnimationCreateFlingAnimation.mMinValue = Math.min(value, f3);
        flingAnimationCreateFlingAnimation.mMaxValue = Math.max(value, f4);
        MenuAnimationController$$ExternalSyntheticLambda4 menuAnimationController$$ExternalSyntheticLambda4 = new MenuAnimationController$$ExternalSyntheticLambda4();
        menuAnimationController$$ExternalSyntheticLambda4.f$0 = this;
        menuAnimationController$$ExternalSyntheticLambda4.f$1 = f2;
        menuAnimationController$$ExternalSyntheticLambda4.f$2 = f3;
        menuAnimationController$$ExternalSyntheticLambda4.f$3 = f4;
        menuAnimationController$$ExternalSyntheticLambda4.f$4 = viewProperty;
        menuAnimationController$$ExternalSyntheticLambda4.f$5 = springForce;
        VarHandle.storeStoreFence();
        flingAnimationCreateFlingAnimation.addEndListener(menuAnimationController$$ExternalSyntheticLambda4);
        cancelAnimation(viewProperty);
        this.mPositionAnimations.put(viewProperty, flingAnimationCreateFlingAnimation);
        if (f2 != null) {
            setAnimationEndPosition(viewProperty, f2);
        }
        flingAnimationCreateFlingAnimation.start();
    }

    public DynamicAnimation getAnimation(DynamicAnimation.ViewProperty viewProperty) {
        return (DynamicAnimation) this.mPositionAnimations.getOrDefault(viewProperty, null);
    }

    public final PointF getTuckedMenuPosition() {
        MenuView menuView = this.mMenuView;
        PointF menuPosition = menuView.mMenuViewAppearance.getMenuPosition();
        int i = menuView.mMenuViewAppearance.mSizeType;
        float f = ((i == 0 ? r0.mSmallIconSize : r0.mLargeIconSize) + ((i == 0 ? r0.mSmallPadding : r0.mLargePadding) * 2)) / 2.0f;
        return new PointF(isOnLeftSide() ? menuPosition.x - f : menuPosition.x + f, menuPosition.y);
    }

    public final boolean isOnLeftSide() {
        MenuView menuView = this.mMenuView;
        return menuView.getTranslationX() < ((float) menuView.getMenuDraggableBounds().centerX());
    }

    public final void moveAndPersistPosition(PointF pointF) {
        MenuView menuView = this.mMenuView;
        float f = pointF.x;
        menuView.setTranslationX(f);
        this.mAnimationEndPosition.x = f;
        float f2 = pointF.y;
        menuView.setTranslationY(f2);
        this.mAnimationEndPosition.y = f2;
        this.mAnimationEndPosition = pointF;
        menuView.mBoundsInParent.offsetTo((int) pointF.x, (int) pointF.y);
        constrainPositionAndUpdate(pointF, true);
    }

    public final void moveOutEdgeAndShow() {
        MenuView menuView = this.mMenuView;
        menuView.updateMenuMoveToTucked(false);
        PointF menuPosition = menuView.mMenuViewAppearance.getMenuPosition();
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(700.0f);
        springForce.setDampingRatio(0.85f);
        springMenuWith(DynamicAnimation.TRANSLATION_X, springForce, 0.0f, menuPosition.x, true);
        SpringForce springForce2 = new SpringForce();
        springForce2.setStiffness(700.0f);
        springForce2.setDampingRatio(0.85f);
        springMenuWith(DynamicAnimation.TRANSLATION_Y, springForce2, 0.0f, menuPosition.y, true);
        menuView.onEdgeChangedIfNeeded();
    }

    public final void moveToEdgeAndHide() {
        MenuView menuView = this.mMenuView;
        menuView.updateMenuMoveToTucked(true);
        PointF menuPosition = menuView.mMenuViewAppearance.getMenuPosition();
        PointF tuckedMenuPosition = getTuckedMenuPosition();
        float fSignum = Math.signum(tuckedMenuPosition.x - menuPosition.x) * 750.0f;
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(700.0f);
        springForce.setDampingRatio(0.85f);
        flingThenSpringMenuWith(DynamicAnimation.TRANSLATION_X, fSignum, springForce, Float.valueOf(tuckedMenuPosition.x));
        menuView.mBoundsInParent.offsetTo((int) menuPosition.x, (int) menuPosition.y);
        fadeOutIfEnabled();
    }

    public final void setAnimationEndPosition(DynamicAnimation.ViewProperty viewProperty, Float f) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X)) {
            this.mAnimationEndPosition.x = f.floatValue();
        }
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            this.mAnimationEndPosition.y = f.floatValue();
        }
    }

    public void springMenuWith(DynamicAnimation.ViewProperty viewProperty, SpringForce springForce, float f, float f2, boolean z) {
        viewProperty.toString();
        MenuPositionProperty menuPositionProperty = new MenuPositionProperty();
        menuPositionProperty.mProperty = viewProperty;
        SpringAnimation springAnimation = new SpringAnimation(this.mMenuView, menuPositionProperty);
        springAnimation.mSpring = springForce;
        MenuAnimationController$$ExternalSyntheticLambda1 menuAnimationController$$ExternalSyntheticLambda1 = new MenuAnimationController$$ExternalSyntheticLambda1();
        menuAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        menuAnimationController$$ExternalSyntheticLambda1.f$1 = f2;
        menuAnimationController$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(menuAnimationController$$ExternalSyntheticLambda1);
        springAnimation.mVelocity = f;
        cancelAnimation(viewProperty);
        this.mPositionAnimations.put(viewProperty, springAnimation);
        setAnimationEndPosition(viewProperty, Float.valueOf(f2));
        springAnimation.animateToFinalPosition(f2);
    }

    public final void startRadiiAnimation(float[] fArr) {
        RadiiAnimator radiiAnimator = this.mRadiiAnimator;
        if (radiiAnimator.mAnimationDriver.isStarted()) {
            radiiAnimator.mAnimationDriver.cancel();
            radiiAnimator.mStartValues = radiiAnimator.evaluate(radiiAnimator.mAnimationDriver.getAnimatedFraction());
        } else {
            radiiAnimator.mStartValues = radiiAnimator.mEndValues;
        }
        radiiAnimator.mEndValues = fArr;
        radiiAnimator.mAnimationDriver.start();
    }

    public final void startShrinkAnimation(Runnable runnable) {
        MenuView menuView = this.mMenuView;
        menuView.animate().cancel();
        menuView.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).translationY(menuView.getTranslationY()).withEndAction(runnable).start();
    }
}
