package com.android.systemui.plugins.keyguard.ui.clocks;

import android.graphics.Rect;
import kotlin.Deprecated;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ClockFaceEvents {
    void onFontSettingChanged(float f);

    void onSecondaryDisplayChanged(boolean z);

    @Deprecated
    void onTargetRegionChanged(Rect rect);

    void onThemeChanged(ThemeConfig themeConfig);

    void onTimeTick();
}
