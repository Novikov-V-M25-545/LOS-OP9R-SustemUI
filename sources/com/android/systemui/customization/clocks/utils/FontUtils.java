package com.android.systemui.customization.clocks.utils;

import com.android.systemui.animation.AxisDefinition;
import com.android.systemui.plugins.keyguard.ui.clocks.AxisType;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFontAxis;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FontUtils {
    public static ClockFontAxis toClockAxis(AxisDefinition axisDefinition, AxisType axisType, Float f, String str, String str2) {
        return new ClockFontAxis(axisDefinition.tag, axisType, axisDefinition.maxValue, axisDefinition.minValue, f.floatValue(), str, str2);
    }
}
