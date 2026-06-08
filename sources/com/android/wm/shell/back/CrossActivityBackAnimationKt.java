package com.android.wm.shell.back;

import android.graphics.RectF;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CrossActivityBackAnimationKt {
    public static void scaleCentered$default(RectF rectF, float f) {
        float fWidth = (rectF.width() / 2) + rectF.left;
        float fHeight = (rectF.height() / 2) + rectF.top;
        rectF.offset(-fWidth, -fHeight);
        rectF.scale(f);
        rectF.offset(fWidth, fHeight);
    }

    public static final void setInterpolatedRectF(RectF rectF, RectF rectF2, RectF rectF3, float f) {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Progress value must be between 0 and 1");
        }
        float f2 = rectF2.left;
        rectF.left = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rectF3.left, f2, f, f2);
        float f3 = rectF2.top;
        rectF.top = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rectF3.top, f3, f, f3);
        float f4 = rectF2.right;
        rectF.right = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rectF3.right, f4, f, f4);
        float f5 = rectF2.bottom;
        rectF.bottom = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rectF3.bottom, f5, f, f5);
    }
}
