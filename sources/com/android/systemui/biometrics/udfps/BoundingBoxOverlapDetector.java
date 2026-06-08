package com.android.systemui.biometrics.udfps;

import android.graphics.Rect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BoundingBoxOverlapDetector implements OverlapDetector {
    public float targetSize;

    @Override // com.android.systemui.biometrics.udfps.OverlapDetector
    public final boolean isGoodOverlap(NormalizedTouchData normalizedTouchData, Rect rect, Rect rect2) {
        float fWidth = (rect.width() / 2) * this.targetSize;
        return normalizedTouchData.isWithinBounds(new Rect((int) (rect.centerX() - fWidth), (int) (rect.centerY() - fWidth), (int) (rect.centerX() + fWidth), (int) (rect.centerY() + fWidth)));
    }
}
