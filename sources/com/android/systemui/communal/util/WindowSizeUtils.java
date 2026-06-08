package com.android.systemui.communal.util;

import android.content.Context;
import androidx.compose.ui.unit.Dp;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculator;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WindowSizeUtils {
    public static final float COMPACT_WIDTH = Dp.m739constructorimpl(600);
    public static final float MEDIUM_WIDTH = Dp.m739constructorimpl(840);
    public static final float COMPACT_HEIGHT = Dp.m739constructorimpl(480);
    public static final float EXPANDED_HEIGHT = Dp.m739constructorimpl(900);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WindowSizeCategory {
        public static final /* synthetic */ WindowSizeCategory[] $VALUES;
        public static final WindowSizeCategory MOBILE_LANDSCAPE;
        public static final WindowSizeCategory MOBILE_PORTRAIT;
        public static final WindowSizeCategory TABLET;
        public static final WindowSizeCategory UNFOLDED;

        static {
            WindowSizeCategory windowSizeCategory = new WindowSizeCategory("MOBILE_PORTRAIT", 0);
            MOBILE_PORTRAIT = windowSizeCategory;
            WindowSizeCategory windowSizeCategory2 = new WindowSizeCategory("MOBILE_LANDSCAPE", 1);
            MOBILE_LANDSCAPE = windowSizeCategory2;
            WindowSizeCategory windowSizeCategory3 = new WindowSizeCategory("UNFOLDED", 2);
            UNFOLDED = windowSizeCategory3;
            WindowSizeCategory windowSizeCategory4 = new WindowSizeCategory("TABLET", 3);
            TABLET = windowSizeCategory4;
            WindowSizeCategory[] windowSizeCategoryArr = {windowSizeCategory, windowSizeCategory2, windowSizeCategory3, windowSizeCategory4};
            $VALUES = windowSizeCategoryArr;
            EnumEntriesKt.enumEntries(windowSizeCategoryArr);
        }

        public static WindowSizeCategory valueOf(String str) {
            return (WindowSizeCategory) Enum.valueOf(WindowSizeCategory.class, str);
        }

        public static WindowSizeCategory[] values() {
            return (WindowSizeCategory[]) $VALUES.clone();
        }
    }

    public static final WindowSizeCategory getWindowSizeCategory(Context context) {
        WindowMetricsCalculator.Companion.getClass();
        WindowMetrics windowMetricsComputeCurrentWindowMetrics = WindowMetricsCalculator.Companion.windowMetricsCalculatorCompat.computeCurrentWindowMetrics(context);
        float fWidth = windowMetricsComputeCurrentWindowMetrics._bounds.toRect().width();
        float f = windowMetricsComputeCurrentWindowMetrics.density;
        float f2 = fWidth / f;
        float fHeight = r0.toRect().height() / f;
        if (f2 < COMPACT_WIDTH) {
            return WindowSizeCategory.MOBILE_PORTRAIT;
        }
        float f3 = COMPACT_HEIGHT;
        if (fHeight < f3) {
            return WindowSizeCategory.MOBILE_LANDSCAPE;
        }
        float f4 = EXPANDED_HEIGHT;
        return (fHeight >= f4 || (f2 >= MEDIUM_WIDTH && fHeight <= f4 && f3 <= fHeight && f2 / fHeight >= 1.5f)) ? WindowSizeCategory.TABLET : WindowSizeCategory.UNFOLDED;
    }
}
