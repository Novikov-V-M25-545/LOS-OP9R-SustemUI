package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1 implements RegionSamplingHelper.SamplingCallback {
    public /* synthetic */ StatusBarRegionSamplingViewModel.SamplingRegion this$0;

    @Override // com.android.wm.shell.shared.handles.RegionSamplingHelper.SamplingCallback
    public final Rect getSampledRegion() {
        return (Rect) this.this$0.samplingBounds.invoke();
    }

    @Override // com.android.wm.shell.shared.handles.RegionSamplingHelper.SamplingCallback
    public final void onRegionDarknessChanged(boolean z) {
        StatusBarRegionSamplingViewModel.SamplingRegion samplingRegion = this.this$0;
        if (Intrinsics.areEqual(samplingRegion.regionIsDark, Boolean.valueOf(z))) {
            return;
        }
        samplingRegion.regionIsDark = Boolean.valueOf(z);
        samplingRegion.onAppearanceRegionChanged.invoke(new AppearanceRegion(z ? 0 : 8, (Rect) samplingRegion.appearanceRegionBounds.invoke()));
    }
}
