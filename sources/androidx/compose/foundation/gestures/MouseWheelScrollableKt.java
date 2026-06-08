package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MouseWheelScrollableKt {
    public static final float AnimationThreshold = Dp.m739constructorimpl(6);
    public static final float AnimationSpeed = Dp.m739constructorimpl(1);

    public static final boolean access$isLowScrollingDelta(float f) {
        return Float.isNaN(f) || Math.abs(f) < 0.5f;
    }
}
