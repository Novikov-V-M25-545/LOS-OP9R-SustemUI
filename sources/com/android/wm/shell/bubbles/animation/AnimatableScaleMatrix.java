package com.android.wm.shell.bubbles.animation;

import android.graphics.Matrix;
import androidx.dynamicanimation.animation.FloatPropertyCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatableScaleMatrix extends Matrix {
    public static final AnonymousClass1 SCALE_X;
    public static final AnonymousClass1 SCALE_Y;
    public float mPivotX;
    public float mPivotY;
    public float mScaleX;
    public float mScaleY;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix$1] */
    static {
        final int i = 0;
        SCALE_X = new FloatPropertyCompat() { // from class: com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                float f;
                switch (i) {
                    case 0:
                        f = ((AnimatableScaleMatrix) obj).mScaleX;
                        break;
                    default:
                        f = ((AnimatableScaleMatrix) obj).mScaleY;
                        break;
                }
                return f * 499.99997f;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        ((AnimatableScaleMatrix) obj).setScaleX(f * 0.002f);
                        break;
                    default:
                        ((AnimatableScaleMatrix) obj).setScaleY(f * 0.002f);
                        break;
                }
            }
        };
        final int i2 = 1;
        SCALE_Y = new FloatPropertyCompat() { // from class: com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                float f;
                switch (i2) {
                    case 0:
                        f = ((AnimatableScaleMatrix) obj).mScaleX;
                        break;
                    default:
                        f = ((AnimatableScaleMatrix) obj).mScaleY;
                        break;
                }
                return f * 499.99997f;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        ((AnimatableScaleMatrix) obj).setScaleX(f * 0.002f);
                        break;
                    default:
                        ((AnimatableScaleMatrix) obj).setScaleY(f * 0.002f);
                        break;
                }
            }
        };
    }

    @Override // android.graphics.Matrix
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // android.graphics.Matrix
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // android.graphics.Matrix
    public final void setScale(float f, float f2, float f3, float f4) {
        this.mScaleX = f;
        this.mScaleY = f2;
        this.mPivotX = f3;
        this.mPivotY = f4;
        super.setScale(f, f2, f3, f4);
    }

    public final void setScaleX(float f) {
        this.mScaleX = f;
        super.setScale(f, this.mScaleY, this.mPivotX, this.mPivotY);
    }

    public final void setScaleY(float f) {
        this.mScaleY = f;
        super.setScale(this.mScaleX, f, this.mPivotX, this.mPivotY);
    }
}
