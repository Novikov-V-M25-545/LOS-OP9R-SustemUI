package com.android.wm.shell.windowdecor.viewholder.util;

import android.graphics.Rect;
import com.android.wm.shell.windowdecor.common.DrawableInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface AppHeaderDimensions {
    DrawableInsets getAppChipBackgroundInsets();

    int getAppNameMaxWidth();

    int getButtonCornerRadius();

    DrawableInsets getCloseBackgroundInsets();

    int getCustomizableRegionMarginEnd();

    int getCustomizableRegionMarginStart();

    int getExpandMenuErrorImageMargin();

    int getExpandMenuErrorImageWidth();

    DrawableInsets getMaximizeBackgroundInsets();

    DrawableInsets getMinimizeBackgroundInsets();

    int getWindowControlButtonHeight();

    Rect getWindowControlButtonPadding();

    int getWindowControlButtonWidth();
}
