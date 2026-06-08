package com.android.systemui.accessibility.floatingmenu;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.Prefs;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuView extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, ComponentCallbacks {
    public AccessibilityTargetAdapter mAdapter;
    public Rect mBoundsInParent;
    public MenuView$$ExternalSyntheticLambda1 mFadeEffectInfoObserver;
    public MenuViewLayer$$ExternalSyntheticLambda8 mFeaturesChangeListener;
    public MenuView$$ExternalSyntheticLambda1 mHearingDeviceStatusObserver;
    public MenuView$$ExternalSyntheticLambda1 mHearingDeviceTargetIndexObserver;
    public boolean mIsMoveToTucked;
    public MenuAnimationController mMenuAnimationController;
    public MenuViewAppearance mMenuViewAppearance;
    public MenuViewModel mMenuViewModel;
    public MenuViewLayer mMoveToTuckedListener;
    public MenuView$$ExternalSyntheticLambda1 mMoveToTuckedObserver;
    public MenuView$$ExternalSyntheticLambda1 mPercentagePositionObserver;
    public MenuView$$ExternalSyntheticLambda1 mSizeTypeObserver;
    public MenuView$$ExternalSyntheticLambda0 mSystemGestureExcludeUpdater;
    public List mTargetFeatures;
    public MenuView$$ExternalSyntheticLambda1 mTargetFeaturesObserver;
    public RecyclerView mTargetFeaturesView;

    /* JADX INFO: renamed from: $r8$lambda$GUI-j9OveGEj5Em-8JIyeQGgytE, reason: not valid java name */
    public static void m931$r8$lambda$GUIj9OveGEj5Em8JIyeQGgytE(MenuView menuView) {
        int iIntValue = ((Integer) menuView.mMenuViewModel.mHearingDeviceStatusData.getValue()).intValue();
        int iIntValue2 = ((Integer) menuView.mMenuViewModel.mHearingDeviceTargetIndex.getValue()).intValue();
        if (iIntValue2 >= 0) {
            Executor mainExecutor = ((FrameLayout) menuView).mContext.getMainExecutor();
            MenuView$$ExternalSyntheticLambda8 menuView$$ExternalSyntheticLambda8 = new MenuView$$ExternalSyntheticLambda8(0);
            menuView$$ExternalSyntheticLambda8.f$0 = menuView;
            menuView$$ExternalSyntheticLambda8.f$1 = iIntValue;
            menuView$$ExternalSyntheticLambda8.f$2 = iIntValue2;
            VarHandle.storeStoreFence();
            mainExecutor.execute(menuView$$ExternalSyntheticLambda8);
        }
    }

    public static void $r8$lambda$I0zxf9TDdcGmEJvEDSfzXX0AjDA(MenuView menuView) {
        int iIntValue = ((Integer) menuView.mMenuViewModel.mHearingDeviceStatusData.getValue()).intValue();
        int iIntValue2 = ((Integer) menuView.mMenuViewModel.mHearingDeviceTargetIndex.getValue()).intValue();
        if (iIntValue2 >= 0) {
            Executor mainExecutor = ((FrameLayout) menuView).mContext.getMainExecutor();
            MenuView$$ExternalSyntheticLambda8 menuView$$ExternalSyntheticLambda8 = new MenuView$$ExternalSyntheticLambda8(1);
            menuView$$ExternalSyntheticLambda8.f$0 = menuView;
            menuView$$ExternalSyntheticLambda8.f$1 = iIntValue;
            menuView$$ExternalSyntheticLambda8.f$2 = iIntValue2;
            VarHandle.storeStoreFence();
            mainExecutor.execute(menuView$$ExternalSyntheticLambda8);
        }
    }

    public final Rect getMenuDraggableBounds() {
        return this.mMenuViewAppearance.getMenuDraggableBoundsWith(true);
    }

    public final void loadLayoutResources() {
        this.mMenuViewAppearance.update();
        this.mTargetFeaturesView.setContentDescription(this.mMenuViewAppearance.mContentDescription);
        setBackground(this.mMenuViewAppearance.mBackgroundDrawable);
        setElevation(this.mMenuViewAppearance.mElevation);
        AccessibilityTargetAdapter accessibilityTargetAdapter = this.mAdapter;
        MenuViewAppearance menuViewAppearance = this.mMenuViewAppearance;
        int i = menuViewAppearance.mSizeType;
        accessibilityTargetAdapter.mItemPadding = i == 0 ? menuViewAppearance.mSmallPadding : menuViewAppearance.mLargePadding;
        accessibilityTargetAdapter.mIconWidthHeight = i == 0 ? menuViewAppearance.mSmallIconSize : menuViewAppearance.mLargeIconSize;
        accessibilityTargetAdapter.mBadgeWidthHeight = i == 0 ? menuViewAppearance.mSmallBadgeSize : menuViewAppearance.mLargeBadgeSize;
        accessibilityTargetAdapter.notifyDataSetChanged();
        onSizeChanged();
        onEdgeChanged();
        onPositionChanged(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getContext().registerComponentCallbacks(this);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        if (getVisibility() == 0) {
            internalInsetsInfo.touchableRegion.union(this.mBoundsInParent);
        }
    }

    @Override // android.view.View, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        loadLayoutResources();
        RecyclerView recyclerView = this.mTargetFeaturesView;
        MenuViewAppearance menuViewAppearance = this.mMenuViewAppearance;
        recyclerView.setOverScrollMode(menuViewAppearance.calculateActualMenuHeight() > menuViewAppearance.getWindowAvailableBounds().height() ? 0 : 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getContext().unregisterComponentCallbacks(this);
    }

    public final void onEdgeChanged() {
        MenuViewAppearance menuViewAppearance = this.mMenuViewAppearance;
        int[] iArr = {menuViewAppearance.isMenuOnLeftSide() ? menuViewAppearance.mInset : 0, 0, menuViewAppearance.isMenuOnLeftSide() ? 0 : menuViewAppearance.mInset, 0};
        ((InstantInsetLayerDrawable) getBackground()).setLayerInset(0, iArr[0], iArr[1], iArr[2], iArr[3]);
        GradientDrawable gradientDrawable = (GradientDrawable) ((InstantInsetLayerDrawable) getBackground()).getDrawable(0);
        MenuViewAppearance menuViewAppearance2 = this.mMenuViewAppearance;
        gradientDrawable.setStroke(menuViewAppearance2.mStrokeWidth, menuViewAppearance2.mStrokeColor);
        this.mMenuAnimationController.startRadiiAnimation(this.mMenuViewAppearance.mRadii);
    }

    public final void onEdgeChangedIfNeeded() {
        Rect menuDraggableBoundsWith = this.mMenuViewAppearance.getMenuDraggableBoundsWith(true);
        if (getTranslationX() == menuDraggableBoundsWith.left || getTranslationX() == menuDraggableBoundsWith.right) {
            onEdgeChanged();
        }
    }

    public final void onPositionChanged(boolean z) {
        PointF tuckedMenuPosition = this.mIsMoveToTucked ? this.mMenuAnimationController.getTuckedMenuPosition() : this.mMenuViewAppearance.getMenuPosition();
        if (z && getVisibility() == 0) {
            MenuAnimationController menuAnimationController = this.mMenuAnimationController;
            MenuView menuView = menuAnimationController.mMenuView;
            float f = tuckedMenuPosition.x;
            menuAnimationController.springMenuWith(DynamicAnimation.TRANSLATION_X, MenuAnimationController.createSpringForce(), 0.0f, f, false);
            menuAnimationController.mAnimationEndPosition.x = f;
            float f2 = tuckedMenuPosition.y;
            menuAnimationController.springMenuWith(DynamicAnimation.TRANSLATION_Y, MenuAnimationController.createSpringForce(), 0.0f, f2, false);
            menuAnimationController.mAnimationEndPosition.y = f2;
            return;
        }
        MenuAnimationController menuAnimationController2 = this.mMenuAnimationController;
        MenuView menuView2 = menuAnimationController2.mMenuView;
        float f3 = tuckedMenuPosition.x;
        menuView2.setTranslationX(f3);
        menuAnimationController2.mAnimationEndPosition.x = f3;
        float f4 = tuckedMenuPosition.y;
        menuView2.setTranslationY(f4);
        menuAnimationController2.mAnimationEndPosition.y = f4;
        menuAnimationController2.mAnimationEndPosition = tuckedMenuPosition;
        PointF menuPosition = this.mMenuViewAppearance.getMenuPosition();
        this.mBoundsInParent.offsetTo((int) menuPosition.x, (int) menuPosition.y);
        if (this.mIsMoveToTucked) {
            this.mMenuAnimationController.moveToEdgeAndHide();
        }
    }

    public final void onSizeChanged() {
        Rect rect = this.mBoundsInParent;
        int i = rect.left;
        int i2 = rect.top;
        MenuViewAppearance menuViewAppearance = this.mMenuViewAppearance;
        int i3 = menuViewAppearance.mSizeType;
        rect.set(i, i2, (i3 == 0 ? menuViewAppearance.mSmallIconSize : menuViewAppearance.mLargeIconSize) + ((i3 == 0 ? menuViewAppearance.mSmallPadding : menuViewAppearance.mLargePadding) * 2) + i, menuViewAppearance.getMenuHeight() + i2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.height = this.mMenuViewAppearance.getMenuHeight();
        setLayoutParams(layoutParams);
    }

    public final void updateMenuMoveToTucked(boolean z) {
        this.mIsMoveToTucked = z;
        Prefs.putBoolean(this.mMenuViewModel.mInfoRepository.mCurrentUserContext, "HasAccessibilityFloatingMenuTucked", z);
        MenuViewLayer menuViewLayer = this.mMoveToTuckedListener;
        if (menuViewLayer == null || !z) {
            return;
        }
        Rect windowAvailableBounds = menuViewLayer.mMenuViewAppearance.getWindowAvailableBounds();
        int[] locationOnScreen = menuViewLayer.getLocationOnScreen();
        windowAvailableBounds.offset(locationOnScreen[0], locationOnScreen[1]);
        menuViewLayer.setClipBounds(windowAvailableBounds);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
