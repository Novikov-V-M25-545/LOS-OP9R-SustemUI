package com.android.systemui.statusbar.phone;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeTouchableRegionManager$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeTouchableRegionManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ShadeTouchableRegionManager shadeTouchableRegionManager = this.f$0;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                shadeTouchableRegionManager.getClass();
                if (bool.booleanValue() != shadeTouchableRegionManager.mIsAnyShadeExpanded) {
                    shadeTouchableRegionManager.mIsAnyShadeExpanded = bool.booleanValue();
                    if (bool.booleanValue()) {
                        shadeTouchableRegionManager.mForceCollapsedUntilLayout = false;
                    }
                    shadeTouchableRegionManager.updateTouchableRegion();
                }
                break;
            default:
                shadeTouchableRegionManager.mCommunalVisible = bool;
                break;
        }
    }
}
