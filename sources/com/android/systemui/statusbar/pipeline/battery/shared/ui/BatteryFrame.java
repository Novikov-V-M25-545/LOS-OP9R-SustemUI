package com.android.systemui.statusbar.pipeline.battery.shared.ui;

import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.PathSvgKt;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BatteryFrame {
    public static final PathSpec bodyPathSpec;
    public static final PathSpec capPathSpec;
    public static final PathSpec pathSpec;

    static {
        AndroidPath androidPathPath = AndroidPath_androidKt.Path();
        PathSvgKt.addSvg(androidPathPath, "M17.5 0H2C0.895431 0 0 0.895431 0 2V10C0 11.1046 0.89543 12 2 12H17.5C18.6046 12 19.5 11.1046 19.5 10V8H19.9231C20.5178 8 21 7.51785 21 6.92308V5.07692C21 4.48215 20.5178 4 19.9231 4H19.5V2C19.5 0.895431 18.6046 0 17.5 0Z");
        pathSpec = new PathSpec(Dp.m739constructorimpl(21), Dp.m739constructorimpl(12), androidPathPath);
        AndroidPath androidPathPath2 = AndroidPath_androidKt.Path();
        AndroidPath.addRoundRect$default(androidPathPath2, new RoundRect(0.0f, 0.0f, 24.0f, 13.0f, (((long) Float.floatToRawIntBits(4.0f)) << 32) | (((long) Float.floatToRawIntBits(4.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(4.0f)) << 32) | (((long) Float.floatToRawIntBits(4.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(4.0f)) << 32) | (((long) Float.floatToRawIntBits(4.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(4.0f)) << 32) | (((long) Float.floatToRawIntBits(4.0f)) & 4294967295L)));
        bodyPathSpec = new PathSpec(Dp.m739constructorimpl(24), Dp.m739constructorimpl(13), androidPathPath2);
        AndroidPath androidPathPath3 = AndroidPath_androidKt.Path();
        PathSvgKt.addSvg(androidPathPath3, "M0.3333,-0.0037L0,-0.0037L0,6.0234L0.3333,6.0234C0.9777,6.0234 1.5,5.5011 1.5,4.8567L1.5,1.163C1.5,0.5187 0.9777,-0.0037 0.3333,-0.0037Z");
        capPathSpec = new PathSpec(Dp.m739constructorimpl((float) 1.5d), Dp.m739constructorimpl((float) 6.03d), androidPathPath3);
    }
}
