package com.android.systemui.decor;

import android.content.Context;
import android.view.View;
import com.android.systemui.RegionInterceptingFrameLayout;
import com.android.systemui.ScreenDecorations;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CutoutDecorProviderImpl extends BoundDecorProvider {
    public int alignedBound;
    public int viewId;

    @Override // com.android.systemui.decor.BoundDecorProvider
    public final int getAlignedBound() {
        return this.alignedBound;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public final int getViewId() {
        return this.viewId;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public final View inflateView(Context context, RegionInterceptingFrameLayout regionInterceptingFrameLayout, int i, int i2) {
        ScreenDecorations.DisplayCutoutView displayCutoutView = new ScreenDecorations.DisplayCutoutView(this.alignedBound, context);
        displayCutoutView.setId(this.viewId);
        displayCutoutView.setColor$1(i2);
        regionInterceptingFrameLayout.addView(displayCutoutView);
        if (i == displayCutoutView.mRotation) {
            return displayCutoutView;
        }
        displayCutoutView.mRotation = i;
        displayCutoutView.displayRotation = i;
        displayCutoutView.updateCutout();
        displayCutoutView.updateProtectionBoundingPath();
        return displayCutoutView;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public final void onReloadResAndMeasure(View view, int i, int i2, int i3, String str) {
        ScreenDecorations.DisplayCutoutView displayCutoutView = view instanceof ScreenDecorations.DisplayCutoutView ? (ScreenDecorations.DisplayCutoutView) view : null;
        if (displayCutoutView != null) {
            displayCutoutView.setColor$1(i3);
            if (i2 != displayCutoutView.mRotation) {
                displayCutoutView.mRotation = i2;
                displayCutoutView.displayRotation = i2;
                displayCutoutView.updateCutout();
                displayCutoutView.updateProtectionBoundingPath();
            }
            displayCutoutView.updateConfiguration(str);
        }
    }
}
