package com.android.wm.shell.windowdecor.viewholder.util;

import android.graphics.Rect;
import com.android.wm.shell.windowdecor.common.DrawableInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LargeAppHeaderDimensions implements AppHeaderDimensions {
    public DrawableInsets appChipBackgroundInsets;
    public DrawableInsets closeBackgroundInsets;
    public DefaultAppHeaderDimensions defaultAppHeaderDimensions;
    public DrawableInsets maximizeBackgroundInsets;
    public DrawableInsets minimizeBackgroundInsets;
    public int windowControlButtonHeight;
    public Rect windowControlButtonPadding;
    public int windowControlButtonWidth;

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final DrawableInsets getAppChipBackgroundInsets() {
        return this.appChipBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getAppNameMaxWidth() {
        return this.defaultAppHeaderDimensions.appNameMaxWidth;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getButtonCornerRadius() {
        return this.defaultAppHeaderDimensions.buttonCornerRadius;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final DrawableInsets getCloseBackgroundInsets() {
        return this.closeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getCustomizableRegionMarginEnd() {
        return this.defaultAppHeaderDimensions.getCustomizableRegionMarginEnd();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getCustomizableRegionMarginStart() {
        return this.defaultAppHeaderDimensions.customizableRegionMarginStart;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getExpandMenuErrorImageMargin() {
        return this.defaultAppHeaderDimensions.expandMenuErrorImageMargin;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.AppHeaderDimensions
    public final int getExpandMenuErrorImageWidth() {
        return this.defaultAppHeaderDimensions.expandMenuErrorImageWidth;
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
