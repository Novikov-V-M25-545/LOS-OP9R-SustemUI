package com.android.wm.shell.windowdecor.viewholder.util;

import android.content.res.Resources;
import android.graphics.Rect;
import android.window.DesktopModeFlags;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.common.DrawableInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultAppHeaderDimensions implements AppHeaderDimensions {
    public final DrawableInsets appChipBackgroundInsets;
    public final int appNameMaxWidth;
    public final int buttonCornerRadius;
    public final DrawableInsets closeBackgroundInsets;
    public final int customizableRegionEmptyDragSpace;
    public final int customizableRegionMarginStart;
    public final int expandMenuErrorImageMargin;
    public final int expandMenuErrorImageWidth;
    public final DrawableInsets maximizeBackgroundInsets;
    public final DrawableInsets minimizeBackgroundInsets;
    public final int windowControlButtonHeight;
    public final int windowControlButtonMarginEnd;
    public final Rect windowControlButtonPadding;
    public final int windowControlButtonWidth;

    public DefaultAppHeaderDimensions(Resources resources) {
        this.buttonCornerRadius = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_buttons_ripple_radius);
        this.appNameMaxWidth = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_app_name_max_width);
        this.expandMenuErrorImageWidth = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_expand_menu_error_image_width);
        this.expandMenuErrorImageMargin = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_expand_menu_error_image_margin);
        this.appChipBackgroundInsets = new DrawableInsets(resources.getDimensionPixelSize(R.dimen.desktop_mode_header_app_chip_ripple_inset_vertical), 2, 0);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_minimize_ripple_inset_vertical);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_minimize_ripple_inset_horizontal);
        this.minimizeBackgroundInsets = new DrawableInsets(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_maximize_ripple_inset_vertical);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_maximize_ripple_inset_horizontal);
        this.maximizeBackgroundInsets = new DrawableInsets(dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3);
        int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_close_ripple_inset_vertical);
        int dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_close_ripple_inset_horizontal);
        this.closeBackgroundInsets = new DrawableInsets(dimensionPixelSize6, dimensionPixelSize5, dimensionPixelSize6, dimensionPixelSize5);
        this.windowControlButtonWidth = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_width);
        this.windowControlButtonHeight = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_height);
        this.windowControlButtonPadding = new Rect(resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_horizontal), resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_vertical), resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_horizontal), resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_vertical));
        this.windowControlButtonMarginEnd = resources.getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_end);
        this.customizableRegionMarginStart = resources.getDimensionPixelSize(R.dimen.desktop_mode_customizable_caption_margin_start);
        this.customizableRegionEmptyDragSpace = resources.getDimensionPixelSize(R.dimen.desktop_mode_customizable_caption_drag_only_width);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final DrawableInsets getAppChipBackgroundInsets() {
        return this.appChipBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getAppNameMaxWidth() {
        return this.appNameMaxWidth;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getButtonCornerRadius() {
        return this.buttonCornerRadius;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final DrawableInsets getCloseBackgroundInsets() {
        return this.closeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getCustomizableRegionMarginEnd() {
        return ((this.windowControlButtonWidth + this.windowControlButtonMarginEnd) * (DesktopModeFlags.ENABLE_MINIMIZE_BUTTON.isTrue() ? 3 : 2)) + this.customizableRegionEmptyDragSpace;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getCustomizableRegionMarginStart() {
        return this.customizableRegionMarginStart;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getExpandMenuErrorImageMargin() {
        return this.expandMenuErrorImageMargin;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getExpandMenuErrorImageWidth() {
        return this.expandMenuErrorImageWidth;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final DrawableInsets getMaximizeBackgroundInsets() {
        return this.maximizeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final DrawableInsets getMinimizeBackgroundInsets() {
        return this.minimizeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getWindowControlButtonHeight() {
        return this.windowControlButtonHeight;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final Rect getWindowControlButtonPadding() {
        return this.windowControlButtonPadding;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getWindowControlButtonWidth() {
        return this.windowControlButtonWidth;
    }
}
