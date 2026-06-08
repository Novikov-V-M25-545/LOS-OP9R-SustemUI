package com.google.android.material.button;

import com.google.android.material.shape.MaterialShapeDrawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaterialButton$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ MaterialButton f$0;

    @Override // java.lang.Runnable
    public final void run() {
        MaterialShapeDrawable materialShapeDrawable;
        MaterialButton materialButton = this.f$0;
        int cornerSizeDiffX = 0;
        if (materialButton.opticalCenterEnabled && materialButton.isInHorizontalButtonGroup && (materialShapeDrawable = materialButton.materialButtonHelper.getMaterialShapeDrawable(false)) != null) {
            cornerSizeDiffX = (int) (materialShapeDrawable.getCornerSizeDiffX() * 0.11f);
        }
        materialButton.opticalCenterShift = cornerSizeDiffX;
        materialButton.updatePaddingsAndSizeForWidthAnimation();
        materialButton.invalidate();
    }
}
