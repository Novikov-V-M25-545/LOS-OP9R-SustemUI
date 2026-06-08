package com.android.systemui.statusbar.phone;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeTouchableRegionManager$$ExternalSyntheticLambda4 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ ShadeTouchableRegionManager f$0;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        ShadeTouchableRegionManager shadeTouchableRegionManager = this.f$0;
        if (shadeTouchableRegionManager.shouldMakeEntireScreenTouchable()) {
            internalInsetsInfo.setTouchableInsets(0);
        } else {
            internalInsetsInfo.setTouchableInsets(3);
            internalInsetsInfo.touchableRegion.set(shadeTouchableRegionManager.calculateTouchableRegion());
        }
    }
}
