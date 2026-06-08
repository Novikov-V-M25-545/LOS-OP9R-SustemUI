package com.google.android.material.loadingindicator;

import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.core.math.MathUtils;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.loadingindicator.LoadingIndicatorDrawingDelegate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingIndicatorAnimatorDelegate {
    public static final AnonymousClass2 ANIMATION_FRACTION = new AnonymousClass2(Float.class, "animationFraction");
    public static final AnonymousClass3 MORPH_FACTOR = new AnonymousClass3();
    public float animationFraction;
    public ObjectAnimator animator;
    public LoadingIndicatorDrawable drawable;
    public LoadingIndicatorDrawingDelegate.IndicatorState indicatorState;
    public float morphFactor;
    public int morphFactorTarget;
    public LoadingIndicatorSpec specs;
    public SpringAnimation springAnimation;

    /* JADX INFO: renamed from: com.google.android.material.loadingindicator.LoadingIndicatorAnimatorDelegate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends Property {
        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((LoadingIndicatorAnimatorDelegate) obj).animationFraction);
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            ((LoadingIndicatorAnimatorDelegate) obj).setAnimationFraction(((Float) obj2).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.loadingindicator.LoadingIndicatorAnimatorDelegate$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((LoadingIndicatorAnimatorDelegate) obj).morphFactor;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            ((LoadingIndicatorAnimatorDelegate) obj).setMorphFactor(f);
        }
    }

    public void setAnimationFraction(float f) {
        this.animationFraction = f;
        this.indicatorState.rotationDegree = (this.morphFactor * 140.0f) % 360.0f;
        LoadingIndicatorDrawable loadingIndicatorDrawable = this.drawable;
        if (loadingIndicatorDrawable != null) {
            loadingIndicatorDrawable.invalidateSelf();
        }
    }

    public void setMorphFactor(float f) {
        this.morphFactor = f;
        LoadingIndicatorDrawingDelegate.IndicatorState indicatorState = this.indicatorState;
        indicatorState.morphFraction = f;
        int i = this.morphFactorTarget - 1;
        int[] iArr = this.specs.indicatorColors;
        int length = i % iArr.length;
        int length2 = (length + 1) % iArr.length;
        int i2 = iArr[length];
        int i3 = iArr[length2];
        int i4 = ArgbEvaluatorCompat.$r8$clinit;
        indicatorState.color = ArgbEvaluatorCompat.evaluate(MathUtils.clamp(f - i, 0.0f, 1.0f), Integer.valueOf(i2), Integer.valueOf(i3)).intValue();
        LoadingIndicatorDrawable loadingIndicatorDrawable = this.drawable;
        if (loadingIndicatorDrawable != null) {
            loadingIndicatorDrawable.invalidateSelf();
        }
    }

    public void setMorphFactorTarget(int i) {
        this.morphFactorTarget = i;
    }
}
