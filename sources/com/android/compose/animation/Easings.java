package com.android.compose.animation;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.core.animation.Interpolator;
import com.android.app.animation.InterpolatorsAndroidX;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Easings {
    public static final AnonymousClass1 Emphasized;
    public static final AnonymousClass1 Legacy = null;
    public static final AnonymousClass1 LegacyDecelerate;
    public static final AnonymousClass1 Linear = null;
    public static final CubicBezierEasing PredictiveBack = null;
    public static final AnonymousClass1 Standard = null;
    public static final AnonymousClass1 StandardAccelerate = null;
    public static final AnonymousClass1 StandardDecelerate;

    /* JADX INFO: renamed from: com.android.compose.animation.Easings$fromInterpolator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Easing {
        public /* synthetic */ Interpolator $source;

        @Override // androidx.compose.animation.core.Easing
        public final float transform(float f) {
            return this.$source.getInterpolation(f);
        }
    }

    static {
        fromInterpolator(InterpolatorsAndroidX.STANDARD);
        fromInterpolator(InterpolatorsAndroidX.STANDARD_ACCELERATE);
        StandardDecelerate = fromInterpolator(InterpolatorsAndroidX.STANDARD_DECELERATE);
        Emphasized = fromInterpolator(InterpolatorsAndroidX.EMPHASIZED);
        fromInterpolator(InterpolatorsAndroidX.EMPHASIZED_ACCELERATE);
        fromInterpolator(InterpolatorsAndroidX.EMPHASIZED_DECELERATE);
        fromInterpolator(InterpolatorsAndroidX.LINEAR);
        new CubicBezierEasing(0.1f, 0.1f, 0.0f, 1.0f);
        fromInterpolator(InterpolatorsAndroidX.LEGACY);
        fromInterpolator(InterpolatorsAndroidX.LEGACY_ACCELERATE);
        LegacyDecelerate = fromInterpolator(InterpolatorsAndroidX.LEGACY_DECELERATE);
    }

    public static AnonymousClass1 fromInterpolator(Interpolator interpolator) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$source = interpolator;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
