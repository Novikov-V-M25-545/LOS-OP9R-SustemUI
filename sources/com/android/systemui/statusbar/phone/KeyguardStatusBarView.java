package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.battery.BatteryMeterView;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.phone.userswitcher.StatusBarUserSwitcherContainer;
import com.android.systemui.util.Utils;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.Objects;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class KeyguardStatusBarView extends RelativeLayout {
    public boolean mBatteryCharging;
    public BatteryMeterView mBatteryView;
    public TextView mCarrierLabel;
    public final Rect mClipRect;
    public int mCutoutSideNudge;
    public View mCutoutSpace;
    public final StateFlowImpl mDarkChange;
    public DisplayCutout mDisplayCutout;
    public final ArrayList mEmptyTintRect;
    public boolean mIsPrivacyDotEnabled;
    public boolean mIsUserSwitcherEnabled;
    public boolean mKeyguardUserAvatarEnabled;
    public int mLayoutState;
    public int mMinDotWidth;
    public ImageView mMultiUserAvatar;
    public Insets mPadding;
    public WindowInsets mPreviousInsets;
    public boolean mShowPercentAvailable;
    public int mStatusBarPaddingEnd;
    public ViewGroup mStatusIconArea;
    public StatusIconContainer mStatusIconContainer;
    public View mSystemIcons;
    public View mSystemIconsContainer;
    public int mSystemIconsSwitcherHiddenExpandedMargin;
    public int mTopClipping;
    public StatusBarUserSwitcherContainer mUserSwitcherContainer;

    public KeyguardStatusBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEmptyTintRect = new ArrayList();
        this.mDarkChange = StateFlowKt.MutableStateFlow(SysuiDarkIconDispatcher.DarkChange.EMPTY);
        this.mLayoutState = 0;
        this.mCutoutSideNudge = 0;
        this.mPreviousInsets = null;
        this.mPadding = Insets.of(0, 0, 0, 0);
        this.mClipRect = new Rect(0, 0, 0, 0);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public boolean isKeyguardUserAvatarEnabled() {
        return this.mKeyguardUserAvatarEnabled;
    }

    public final void loadDimens() {
        Resources resources = getResources();
        this.mSystemIconsSwitcherHiddenExpandedMargin = resources.getDimensionPixelSize(R.dimen.system_icons_switcher_hidden_expanded_margin);
        this.mStatusBarPaddingEnd = resources.getDimensionPixelSize(R.dimen.status_bar_padding_end);
        this.mMinDotWidth = resources.getDimensionPixelSize(R.dimen.ongoing_appops_dot_min_padding);
        this.mCutoutSideNudge = getResources().getDimensionPixelSize(R.dimen.display_cutout_margin_consumption);
        this.mShowPercentAvailable = getContext().getResources().getBoolean(android.R.bool.config_batterySdCardAccessibility);
        resources.getDimensionPixelSize(R.dimen.rounded_corner_content_padding);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        loadDimens();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mMultiUserAvatar.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.multi_user_avatar_keyguard_size);
        marginLayoutParams.height = dimensionPixelSize;
        marginLayoutParams.width = dimensionPixelSize;
        this.mMultiUserAvatar.setLayoutParams(marginLayoutParams);
        updateSystemIconsLayoutParams();
        ViewGroup viewGroup = this.mStatusIconArea;
        viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.status_bar_padding_top), this.mStatusIconArea.getPaddingEnd(), this.mStatusIconArea.getPaddingBottom());
        StatusIconContainer statusIconContainer = this.mStatusIconContainer;
        statusIconContainer.setPaddingRelative(statusIconContainer.getPaddingStart(), this.mStatusIconContainer.getPaddingTop(), getResources().getDimensionPixelSize(R.dimen.signal_cluster_battery_padding), this.mStatusIconContainer.getPaddingBottom());
        this.mSystemIcons.setPaddingRelative(getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_start), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_top), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_end), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_bottom));
        this.mCarrierLabel.setTextSize(0, getResources().getDimensionPixelSize(android.R.dimen.toast_text_size));
        updateCarrierLabelMargin();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = Utils.getStatusBarHeaderHeightKeyguard(((RelativeLayout) this).mContext);
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mSystemIconsContainer = findViewById(R.id.system_icons_container);
        this.mSystemIcons = findViewById(R.id.system_icons);
        this.mMultiUserAvatar = (ImageView) findViewById(R.id.multi_user_avatar);
        this.mCarrierLabel = (TextView) findViewById(R.id.keyguard_carrier_text);
        BatteryMeterView batteryMeterView = (BatteryMeterView) this.mSystemIconsContainer.findViewById(R.id.battery);
        this.mBatteryView = batteryMeterView;
        batteryMeterView.setVisibility(8);
        this.mBatteryView = null;
        this.mCutoutSpace = findViewById(R.id.cutout_space_view);
        this.mStatusIconArea = (ViewGroup) findViewById(R.id.status_icon_area);
        this.mStatusIconContainer = (StatusIconContainer) findViewById(R.id.statusIcons);
        this.mUserSwitcherContainer = (StatusBarUserSwitcherContainer) findViewById(R.id.user_switcher_container);
        this.mIsPrivacyDotEnabled = ((RelativeLayout) this).mContext.getResources().getBoolean(R.bool.config_enablePrivacyDot);
        loadDimens();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mClipRect.set(0, this.mTopClipping, getWidth(), getHeight());
        setClipBounds(this.mClipRect);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection("KeyguardStatusBarView#onMeasure");
        super.onMeasure(i, i2);
        Trace.endSection();
    }

    public final void onThemeChanged(TintedIconManager tintedIconManager) {
        Context context;
        BatteryMeterView batteryMeterView = this.mBatteryView;
        if (batteryMeterView != null && (context = ((RelativeLayout) this).mContext) != null) {
            batteryMeterView.mDualToneHandler.setColorsFromContext(context);
        }
        int colorAttrDefaultColor = com.android.settingslib.Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, ((RelativeLayout) this).mContext);
        double dLuminance = Color.luminance(colorAttrDefaultColor);
        int colorStateListDefaultColor = com.android.settingslib.Utils.getColorStateListDefaultColor(dLuminance < 0.5d ? R.color.dark_mode_icon_color_single_tone : R.color.light_mode_icon_color_single_tone, ((RelativeLayout) this).mContext);
        int i = dLuminance < 0.5d ? -1 : DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        float f = colorAttrDefaultColor == -1 ? 0.0f : 1.0f;
        this.mCarrierLabel.setTextColor(colorStateListDefaultColor);
        TextView textView = (TextView) this.mUserSwitcherContainer.findViewById(R.id.current_user_name);
        if (textView != null) {
            textView.setTextColor(com.android.settingslib.Utils.getColorStateListDefaultColor(R.color.light_mode_icon_color_single_tone, ((RelativeLayout) this).mContext));
        }
        if (tintedIconManager != null) {
            tintedIconManager.setTint(colorStateListDefaultColor, i);
        }
        StateFlowImpl stateFlowImpl = this.mDarkChange;
        SysuiDarkIconDispatcher.DarkChange darkChange = new SysuiDarkIconDispatcher.DarkChange(this.mEmptyTintRect, f, colorStateListDefaultColor);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, darkChange);
        ArrayList arrayList = this.mEmptyTintRect;
        KeyEvent.Callback callbackFindViewById = findViewById(R.id.battery);
        if (callbackFindViewById instanceof DarkIconDispatcher.DarkReceiver) {
            ((DarkIconDispatcher.DarkReceiver) callbackFindViewById).onDarkChanged(arrayList, f, colorStateListDefaultColor);
        }
        ArrayList arrayList2 = this.mEmptyTintRect;
        KeyEvent.Callback callbackFindViewById2 = findViewById(R.id.clock);
        if (callbackFindViewById2 instanceof DarkIconDispatcher.DarkReceiver) {
            ((DarkIconDispatcher.DarkReceiver) callbackFindViewById2).onDarkChanged(arrayList2, f, colorStateListDefaultColor);
        }
    }

    public final boolean setDisplayCutout(DisplayCutout displayCutout, StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
        this.mDisplayCutout = displayCutout;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = Utils.getStatusBarHeaderHeightKeyguard(((RelativeLayout) this).mContext);
        setLayoutParams(layoutParams);
        DisplayCutout displayCutout2 = this.mDisplayCutout;
        int i = displayCutout2 == null ? 0 : displayCutout2.getWaterfallInsets().top;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider;
        this.mPadding = statusBarContentInsetsProviderImpl.getStatusBarContentInsetsForCurrentRotation();
        setPadding((isLayoutRtl() && this.mIsPrivacyDotEnabled) ? Math.max(this.mMinDotWidth, this.mPadding.left) : this.mPadding.left, i + this.mPadding.top, (isLayoutRtl() || !this.mIsPrivacyDotEnabled) ? this.mPadding.right : Math.max(this.mMinDotWidth, this.mPadding.right), 0);
        if (this.mDisplayCutout == null || statusBarContentInsetsProviderImpl.currentRotationHasCornerCutout()) {
            return updateLayoutParamsNoCutout();
        }
        if (this.mLayoutState == 1) {
            return false;
        }
        this.mLayoutState = 1;
        if (this.mCutoutSpace == null) {
            updateLayoutParamsNoCutout();
        }
        Rect rect = new Rect();
        ScreenDecorations.DisplayCutoutView.boundsFromDirection(this.mDisplayCutout, 48, rect);
        this.mCutoutSpace.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mCutoutSpace.getLayoutParams();
        int i2 = rect.left;
        int i3 = this.mCutoutSideNudge;
        rect.left = i2 + i3;
        rect.right -= i3;
        layoutParams2.width = rect.width();
        layoutParams2.height = rect.height();
        layoutParams2.addRule(13);
        ((RelativeLayout.LayoutParams) this.mCarrierLabel.getLayoutParams()).addRule(16, R.id.cutout_space_view);
        updateCarrierLabelMargin();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.mStatusIconArea.getLayoutParams();
        layoutParams3.addRule(1, R.id.cutout_space_view);
        layoutParams3.width = -1;
        layoutParams3.setMarginStart(0);
        return true;
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            updateVisibilities();
            updateSystemIconsLayoutParams();
        } else {
            this.mSystemIconsContainer.animate().cancel();
            this.mSystemIconsContainer.setTranslationX(0.0f);
            this.mMultiUserAvatar.animate().cancel();
            this.mMultiUserAvatar.setAlpha(1.0f);
        }
    }

    public final void updateCarrierLabelMargin() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mCarrierLabel.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.keyguard_carrier_text_margin);
        int i = this.mPadding.left;
        marginLayoutParams.setMarginStart(i >= dimensionPixelSize ? 0 : dimensionPixelSize - i);
        this.mCarrierLabel.setLayoutParams(marginLayoutParams);
    }

    public final boolean updateLayoutParamsNoCutout() {
        if (this.mLayoutState == 2) {
            return false;
        }
        this.mLayoutState = 2;
        View view = this.mCutoutSpace;
        if (view != null) {
            view.setVisibility(8);
        }
        ((RelativeLayout.LayoutParams) this.mCarrierLabel.getLayoutParams()).addRule(16, R.id.status_icon_area);
        updateCarrierLabelMargin();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mStatusIconArea.getLayoutParams();
        layoutParams.removeRule(1);
        layoutParams.width = -2;
        layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.system_icons_super_container_margin_start));
        return true;
    }

    public final void updateSystemIconsLayoutParams() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mSystemIconsContainer.getLayoutParams();
        int i = this.mStatusBarPaddingEnd;
        if (i != layoutParams.getMarginEnd()) {
            layoutParams.setMarginEnd(i);
            this.mSystemIconsContainer.setLayoutParams(layoutParams);
        }
    }

    public final void updateVisibilities() {
        if (!this.mKeyguardUserAvatarEnabled) {
            ViewParent parent = this.mMultiUserAvatar.getParent();
            ViewGroup viewGroup = this.mStatusIconArea;
            if (parent == viewGroup) {
                viewGroup.removeView(this.mMultiUserAvatar);
                return;
            } else {
                if (this.mMultiUserAvatar.getParent() != null) {
                    getOverlay().remove(this.mMultiUserAvatar);
                    return;
                }
                return;
            }
        }
        int i = 0;
        if (this.mMultiUserAvatar.getParent() != this.mStatusIconArea) {
            if (this.mMultiUserAvatar.getParent() != null) {
                getOverlay().remove(this.mMultiUserAvatar);
            }
            this.mStatusIconArea.addView(this.mMultiUserAvatar, 0);
        } else {
            this.mMultiUserAvatar.getParent();
        }
        if (this.mIsUserSwitcherEnabled) {
            this.mMultiUserAvatar.setVisibility(0);
        } else {
            this.mMultiUserAvatar.setVisibility(8);
        }
        BatteryMeterView batteryMeterView = this.mBatteryView;
        if (batteryMeterView != null) {
            if (this.mBatteryCharging && this.mShowPercentAvailable) {
                i = 1;
            }
            if (i == batteryMeterView.mShowPercentMode) {
                return;
            }
            batteryMeterView.mShowPercentMode = i;
            batteryMeterView.updateShowPercent();
            batteryMeterView.updatePercentText();
        }
    }

    public final WindowInsets updateWindowInsets(WindowInsets windowInsets, StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
        if (!Objects.equals(this.mPreviousInsets, windowInsets)) {
            this.mLayoutState = 0;
            if (setDisplayCutout(getRootWindowInsets().getDisplayCutout(), statusBarContentInsetsProvider)) {
                requestLayout();
            }
            this.mPreviousInsets = new WindowInsets(windowInsets);
        }
        return super.onApplyWindowInsets(windowInsets);
    }
}
