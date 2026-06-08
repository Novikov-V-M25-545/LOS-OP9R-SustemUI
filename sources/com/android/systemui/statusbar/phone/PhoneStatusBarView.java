package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.window.DesktopExperienceFlags;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.shade.StatusBarLongPressGestureDetector;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.leak.RotationUtils;
import com.android.wm.shell.R;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class PhoneStatusBarView extends FrameLayout {
    public int mCutoutSideNudge;
    public View mCutoutSpace;
    public int mDensity;
    public DisplayCutout mDisplayCutout;
    public Rect mDisplaySize;
    public float mFontScale;
    public PhoneStatusBarViewController$1$1 mHasCornerCutoutFetcher;
    public PhoneStatusBarViewController$1$1 mInsetsFetcher;
    public PhoneStatusBarViewController.C07941 mIsStatusBarInteractiveSupplier;
    public int mRotationOrientation;
    public boolean mShouldUpdateStatusBarHeightWhenControllerSet;
    public StatusBarLongPressGestureDetector mStatusBarLongPressGestureDetector;
    public StatusBarWindowControllerStore mStatusBarWindowControllerStore;
    public PhoneStatusBarViewController.PhoneStatusBarViewTouchHandler mTouchEventHandler;
    public final Region mTouchableRegion;

    public PhoneStatusBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mShouldUpdateStatusBarHeightWhenControllerSet = false;
        this.mRotationOrientation = -1;
        this.mTouchableRegion = Region.obtain();
        this.mCutoutSideNudge = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        PhoneStatusBarViewController.C07941 c07941 = this.mIsStatusBarInteractiveSupplier;
        if (c07941 == null || c07941.getAsBoolean()) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhoneStatusBarViewController.C07941 c07941 = this.mIsStatusBarInteractiveSupplier;
        if (c07941 == null || c07941.getAsBoolean()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (updateDisplayParameters()) {
            updateStatusBarHeight();
            updateCutoutLocation();
            updateSafeInsets();
            requestLayout();
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (updateDisplayParameters()) {
            updateStatusBarHeight();
            updateCutoutLocation();
            updateSafeInsets();
            updateWindowHeight();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mCutoutSideNudge = getResources().getDimensionPixelSize(R.dimen.display_cutout_margin_consumption);
        updateStatusBarHeight();
        if (updateDisplayParameters()) {
            updateStatusBarHeight();
            updateCutoutLocation();
            updateSafeInsets();
            requestLayout();
        }
        updateWindowHeight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mDisplayCutout = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mCutoutSpace = findViewById(R.id.cutout_space_view);
        this.mCutoutSideNudge = getResources().getDimensionPixelSize(R.dimen.display_cutout_margin_consumption);
        updateStatusBarHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mTouchEventHandler.onInterceptTouchEvent(motionEvent);
    }

    public final boolean onRequestSendAccessibilityEventInternal(View view, AccessibilityEvent accessibilityEvent) {
        if (!super.onRequestSendAccessibilityEventInternal(view, accessibilityEvent)) {
            return false;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        onInitializeAccessibilityEvent(accessibilityEventObtain);
        dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
        accessibilityEvent.appendRecord(accessibilityEventObtain);
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (DesktopExperienceFlags.ENABLE_REMOVE_STATUS_BAR_INPUT_LAYER.isTrue() && motionEvent.getAction() == 0 && !this.mTouchableRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return false;
        }
        StatusBarLongPressGestureDetector statusBarLongPressGestureDetector = this.mStatusBarLongPressGestureDetector;
        if (statusBarLongPressGestureDetector != null) {
            statusBarLongPressGestureDetector.gestureDetector.onTouchEvent(motionEvent);
        }
        PhoneStatusBarViewController.PhoneStatusBarViewTouchHandler phoneStatusBarViewTouchHandler = this.mTouchEventHandler;
        if (phoneStatusBarViewTouchHandler != null) {
            return phoneStatusBarViewTouchHandler.onTouchEvent(motionEvent);
        }
        Log.w("PhoneStatusBarView", String.format("onTouch: No touch handler provided; eating gesture at (%d,%d)", Integer.valueOf((int) motionEvent.getX()), Integer.valueOf((int) motionEvent.getY())));
        return true;
    }

    public final void updateCutoutLocation() {
        boolean zCurrentRotationHasCornerCutout;
        if (this.mCutoutSpace == null) {
            return;
        }
        PhoneStatusBarViewController$1$1 phoneStatusBarViewController$1$1 = this.mHasCornerCutoutFetcher;
        if (phoneStatusBarViewController$1$1 != null) {
            zCurrentRotationHasCornerCutout = ((StatusBarContentInsetsProviderImpl) phoneStatusBarViewController$1$1.$it).currentRotationHasCornerCutout();
        } else {
            Log.e("PhoneStatusBarView", "mHasCornerCutoutFetcher unexpectedly null");
            zCurrentRotationHasCornerCutout = true;
        }
        DisplayCutout displayCutout = this.mDisplayCutout;
        if (displayCutout == null || displayCutout.isEmpty() || zCurrentRotationHasCornerCutout) {
            this.mCutoutSpace.setVisibility(8);
            return;
        }
        this.mCutoutSpace.setVisibility(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mCutoutSpace.getLayoutParams();
        Rect boundingRectTop = this.mDisplayCutout.getBoundingRectTop();
        int i = boundingRectTop.left;
        int i2 = this.mCutoutSideNudge;
        boundingRectTop.left = i + i2;
        boundingRectTop.right -= i2;
        layoutParams.width = boundingRectTop.width();
        layoutParams.height = boundingRectTop.height();
    }

    public final boolean updateDisplayParameters() {
        boolean z;
        int exactRotation = RotationUtils.getExactRotation(((FrameLayout) this).mContext);
        if (exactRotation != this.mRotationOrientation) {
            this.mRotationOrientation = exactRotation;
            z = true;
        } else {
            z = false;
        }
        if (!Objects.equals(getRootWindowInsets().getDisplayCutout(), this.mDisplayCutout)) {
            this.mDisplayCutout = getRootWindowInsets().getDisplayCutout();
            z = true;
        }
        Configuration configuration = ((FrameLayout) this).mContext.getResources().getConfiguration();
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        if (!Objects.equals(maxBounds, this.mDisplaySize)) {
            this.mDisplaySize = maxBounds;
            z = true;
        }
        int i = configuration.densityDpi;
        if (i != this.mDensity) {
            this.mDensity = i;
            z = true;
        }
        float f = configuration.fontScale;
        if (f == this.mFontScale) {
            return z;
        }
        this.mFontScale = f;
        return true;
    }

    public final void updateSafeInsets() {
        PhoneStatusBarViewController$1$1 phoneStatusBarViewController$1$1 = this.mInsetsFetcher;
        if (phoneStatusBarViewController$1$1 == null) {
            Log.e("PhoneStatusBarView", "mInsetsFetcher unexpectedly null");
            return;
        }
        Insets statusBarContentInsetsForCurrentRotation = ((StatusBarContentInsetsProviderImpl) phoneStatusBarViewController$1$1.$it).getStatusBarContentInsetsForCurrentRotation();
        setPadding(statusBarContentInsetsForCurrentRotation.left, statusBarContentInsetsForCurrentRotation.top, statusBarContentInsetsForCurrentRotation.right, getPaddingBottom());
        Display display = getDisplay();
        int rotation = display != null ? display.getRotation() : 0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById(R.id.centered_area).getLayoutParams();
        layoutParams.leftMargin = rotation == 0 ? -statusBarContentInsetsForCurrentRotation.left : 0;
        layoutParams.rightMargin = rotation == 0 ? -statusBarContentInsetsForCurrentRotation.right : 0;
    }

    public final void updateStatusBarHeight() {
        DisplayCutout displayCutout = this.mDisplayCutout;
        int i = displayCutout == null ? 0 : displayCutout.getWaterfallInsets().top;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = SystemBarUtils.getStatusBarHeight(((FrameLayout) this).mContext) - i;
        View viewFindViewById = findViewById(R.id.system_icons);
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.status_bar_system_icons_height);
        if (layoutParams2.height != dimensionPixelSize) {
            layoutParams2.height = dimensionPixelSize;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.status_bar_padding_start);
        findViewById(R.id.status_bar_contents).setPaddingRelative(dimensionPixelSize2, getResources().getDimensionPixelSize(R.dimen.status_bar_padding_top), getResources().getDimensionPixelSize(R.dimen.status_bar_padding_end), 0);
        findViewById(R.id.notification_lights_out).setPaddingRelative(0, dimensionPixelSize2, 0, 0);
        findViewById(R.id.system_icons).setPaddingRelative(getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_start), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_top), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_end), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_bottom));
        setLayoutParams(layoutParams);
    }

    public final void updateWindowHeight() {
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            return;
        }
        StatusBarWindowControllerStore statusBarWindowControllerStore = this.mStatusBarWindowControllerStore;
        if (statusBarWindowControllerStore != null) {
            ((StatusBarWindowControllerImpl) ((StatusBarWindowController) statusBarWindowControllerStore.getDefaultDisplay())).refreshStatusBarHeight();
        } else {
            Log.e("PhoneStatusBarView", "mStatusBarWindowControllerStore unexpectedly null");
            this.mShouldUpdateStatusBarHeightWhenControllerSet = true;
        }
    }
}
