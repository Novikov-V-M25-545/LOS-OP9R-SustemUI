package com.android.systemui.flashlight.ui.composable;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BeamShape implements Shape {
    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final Outline mo45createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        AndroidPath androidPathPath = AndroidPath_androidKt.Path();
        int i = (int) (j >> 32);
        float f = 2;
        float fIntBitsToFloat = Float.intBitsToFloat(i) / f;
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) / f;
        long jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat2);
        float fMo58toPx0680j_4 = density.mo58toPx0680j_4(Specs.MIN_TRACK_HEIGHT);
        int i3 = (int) (((jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L)) & 4294967295L);
        float f2 = fMo58toPx0680j_4 / f;
        float fIntBitsToFloat3 = Float.intBitsToFloat(i3) - f2;
        float fIntBitsToFloat4 = Float.intBitsToFloat(i3) + f2;
        androidPathPath.moveTo(f2, fIntBitsToFloat3);
        androidPathPath.lineTo(Float.intBitsToFloat(i), 0.0f);
        androidPathPath.lineTo(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        androidPathPath.lineTo(f2, fIntBitsToFloat4);
        if (androidPathPath.rectF == null) {
            androidPathPath.rectF = new RectF();
        }
        RectF rectF = androidPathPath.rectF;
        rectF.getClass();
        rectF.set(0.0f, fIntBitsToFloat3, fMo58toPx0680j_4, fIntBitsToFloat4);
        Path path = androidPathPath.internalPath;
        RectF rectF2 = androidPathPath.rectF;
        rectF2.getClass();
        path.arcTo(rectF2, 90.0f, 180.0f, true);
        return new Outline.Generic(androidPathPath);
    }
}
