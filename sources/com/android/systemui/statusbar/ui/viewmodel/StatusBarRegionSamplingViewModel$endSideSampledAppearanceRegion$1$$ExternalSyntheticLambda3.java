package com.android.systemui.statusbar.ui.viewmodel;

import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarRegionSamplingViewModel.SamplingRegion f$0;

    public /* synthetic */ StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StatusBarRegionSamplingViewModel.SamplingRegion samplingRegion = this.f$0;
        switch (i) {
            case 0:
                RegionSamplingHelper regionSamplingHelper = samplingRegion.regionSamplingHelper;
                if (regionSamplingHelper != null) {
                    regionSamplingHelper.stop();
                }
                samplingRegion.regionSamplingHelper = null;
                samplingRegion.regionIsDark = null;
                break;
            default:
                RegionSamplingHelper regionSamplingHelper2 = samplingRegion.regionSamplingHelper;
                if (regionSamplingHelper2 != null) {
                    regionSamplingHelper2.stop();
                }
                samplingRegion.regionSamplingHelper = null;
                samplingRegion.regionIsDark = null;
                break;
        }
        return Unit.INSTANCE;
    }
}
