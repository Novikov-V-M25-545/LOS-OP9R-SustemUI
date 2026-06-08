package com.android.systemui.classifier;

import com.android.systemui.classifier.FalsingClassifier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DiagonalClassifier extends FalsingClassifier {
    public float mHorizontalAngleRange;
    public float mVerticalAngleRange;

    public static boolean angleBetween(float f, float f2, float f3) {
        if (f2 < 0.0f) {
            f2 = (f2 % 6.2831855f) + 6.2831855f;
        } else if (f2 > 6.2831855f) {
            f2 %= 6.2831855f;
        }
        if (f3 < 0.0f) {
            f3 = (f3 % 6.2831855f) + 6.2831855f;
        } else if (f3 > 6.2831855f) {
            f3 %= 6.2831855f;
        }
        return f2 > f3 ? f >= f2 || f <= f3 : f >= f2 && f <= f3;
    }

    @Override // com.android.systemui.classifier.FalsingClassifier
    public final FalsingClassifier.Result calculateFalsingResult(int i) {
        FalsingDataProvider falsingDataProvider = this.mDataProvider;
        falsingDataProvider.recalculateData();
        float f = falsingDataProvider.mAngle;
        if (f == Float.MAX_VALUE) {
            return FalsingClassifier.Result.passed(0.0d);
        }
        if (i == 5 || i == 6) {
            return FalsingClassifier.Result.passed(0.0d);
        }
        float f2 = this.mHorizontalAngleRange;
        float f3 = 0.7853982f - f2;
        float f4 = f2 + 0.7853982f;
        if (!falsingDataProvider.isHorizontal()) {
            float f5 = this.mVerticalAngleRange;
            f3 = 0.7853982f - f5;
            f4 = f5 + 0.7853982f;
        }
        if (!angleBetween(f, f3, f4) && !angleBetween(f, f3 + 1.5707964f, f4 + 1.5707964f) && !angleBetween(f, f3 - 1.5707964f, f4 - 1.5707964f) && !angleBetween(f, f3 + 3.1415927f, f4 + 3.1415927f)) {
            return FalsingClassifier.Result.passed(0.5d);
        }
        falsingDataProvider.recalculateData();
        return falsed(0.5d, String.format(null, "{angle=%f, vertical=%s}", Float.valueOf(falsingDataProvider.mAngle), Boolean.valueOf(!falsingDataProvider.isHorizontal())));
    }
}
