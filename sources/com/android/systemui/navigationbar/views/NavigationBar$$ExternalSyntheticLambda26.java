package com.android.systemui.navigationbar.views;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewTreeObserver;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda26 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ NavigationBar f$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        NavigationBar navigationBar = this.f$0;
        if (navigationBar.mStartingQuickSwitchRotation == -1) {
            return;
        }
        RectF rectFComputeHomeHandleBounds = navigationBar.mOrientationHandle.computeHomeHandleBounds();
        navigationBar.mOrientationHandle.mapRectFromViewToScreenCoords(rectFComputeHomeHandleBounds, true);
        Rect rect = new Rect();
        rectFComputeHomeHandleBounds.roundOut(rect);
        navigationBar.mOrientedHandleSamplingRegion = rect;
        RegionSamplingHelper regionSamplingHelper = navigationBar.mRegionSamplingHelper;
        Rect sampledRegion = regionSamplingHelper.mCallback.getSampledRegion();
        if (regionSamplingHelper.mSamplingRequestBounds.equals(sampledRegion)) {
            return;
        }
        regionSamplingHelper.mSamplingRequestBounds.set(sampledRegion);
        regionSamplingHelper.updateSamplingListener();
    }
}
