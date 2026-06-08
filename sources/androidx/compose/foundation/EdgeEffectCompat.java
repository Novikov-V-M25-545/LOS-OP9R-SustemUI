package androidx.compose.foundation;

import android.widget.EdgeEffect;
import androidx.compose.ui.unit.Density;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class EdgeEffectCompat {
    public static float absorbToRelaxIfNeeded(EdgeEffect edgeEffect, float f, float f2, Density density) {
        float distance;
        float f3 = EdgeEffectCompat_androidKt.PlatformFlingScrollFriction;
        double density2 = density.getDensity() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f) * 0.35f;
        double d = ((double) EdgeEffectCompat_androidKt.PlatformFlingScrollFriction) * density2;
        float fExp = (float) (Math.exp((EdgeEffectCompat_androidKt.DecelerationRate / EdgeEffectCompat_androidKt.DecelMinusOne) * Math.log(dAbs / d)) * d);
        try {
            distance = edgeEffect.getDistance();
        } catch (Throwable unused) {
            distance = 0.0f;
        }
        if (fExp > distance * f2) {
            return 0.0f;
        }
        edgeEffect.onAbsorb(MathKt.roundToInt(f));
        return f;
    }
}
