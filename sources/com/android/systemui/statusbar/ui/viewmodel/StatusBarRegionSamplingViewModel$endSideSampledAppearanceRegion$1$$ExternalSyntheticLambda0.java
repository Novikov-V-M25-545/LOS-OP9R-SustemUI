package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarRegionSamplingViewModel f$0;

    public /* synthetic */ StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.f$0;
        switch (i) {
            case 0:
                return (Rect) statusBarRegionSamplingViewModel.endSideSamplingBounds$delegate.getValue();
            case 1:
                return (Rect) statusBarRegionSamplingViewModel.endSideAppearanceRegionBounds$delegate.getValue();
            case 2:
                return (Rect) statusBarRegionSamplingViewModel.startSideSamplingBounds$delegate.getValue();
            default:
                return (Rect) statusBarRegionSamplingViewModel.startSideAppearanceRegionBounds$delegate.getValue();
        }
    }
}
