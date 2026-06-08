package com.android.systemui;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class RegionInterceptingFrameLayout extends FrameLayout {
    public final ViewTreeObserver.OnComputeInternalInsetsListener mInsetsListener;

    /* JADX INFO: renamed from: $r8$lambda$poBU2FDiEZ-WE5dImWPjK06PXco, reason: not valid java name */
    public static void m927$r8$lambda$poBU2FDiEZWE5dImWPjK06PXco(RegionInterceptingFrameLayout regionInterceptingFrameLayout, ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        Region region;
        internalInsetsInfo.setTouchableInsets(3);
        internalInsetsInfo.touchableRegion.setEmpty();
        for (int i = 0; i < regionInterceptingFrameLayout.getChildCount(); i++) {
            View childAt = regionInterceptingFrameLayout.getChildAt(i);
            if (childAt instanceof DisplayCutoutBaseView) {
                DisplayCutoutBaseView displayCutoutBaseView = (DisplayCutoutBaseView) childAt;
                if (displayCutoutBaseView.displayInfo.displayCutout != null && displayCutoutBaseView.getVisibility() == 0 && displayCutoutBaseView.shouldDrawCutout) {
                    DisplayCutout displayCutout = displayCutoutBaseView.displayInfo.displayCutout;
                    if (displayCutout == null) {
                        region = null;
                    } else {
                        List<Rect> boundingRects = displayCutout.getBoundingRects();
                        Region regionObtain = Region.obtain();
                        if (boundingRects != null) {
                            for (Rect rect : boundingRects) {
                                if (rect != null && !rect.isEmpty()) {
                                    regionObtain.op(rect, Region.Op.UNION);
                                }
                            }
                        }
                        displayCutoutBaseView.getRootView().getLocationOnScreen(displayCutoutBaseView.location);
                        int[] iArr = displayCutoutBaseView.location;
                        regionObtain.translate(-iArr[0], -iArr[1]);
                        regionObtain.op(displayCutoutBaseView.getRootView().getLeft(), displayCutoutBaseView.getRootView().getTop(), displayCutoutBaseView.getRootView().getRight(), displayCutoutBaseView.getRootView().getBottom(), Region.Op.INTERSECT);
                        region = regionObtain;
                    }
                    if (region != null) {
                        internalInsetsInfo.touchableRegion.op(region, Region.Op.UNION);
                    }
                }
            }
        }
    }

    public RegionInterceptingFrameLayout(Context context) {
        super(context);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this.mInsetsListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mInsetsListener);
    }

    public RegionInterceptingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }

    public RegionInterceptingFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }

    public RegionInterceptingFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }
}
