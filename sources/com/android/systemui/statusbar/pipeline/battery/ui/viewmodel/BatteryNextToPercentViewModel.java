package com.android.systemui.statusbar.pipeline.battery.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryNextToPercentViewModel extends BatteryViewModel {
    public BatteryNextToPercentViewModel$special$$inlined$map$1 _attributionAsList;
    public ParcelableSnapshotMutableState glyphList$delegate;

    @Override // com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel
    public final List getGlyphList() {
        return (List) this.glyphList$delegate.getValue();
    }
}
