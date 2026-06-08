package com.android.systemui.statusbar.featurepods.av.domain.interactor;

import com.android.systemui.statusbar.featurepods.av.shared.model.AvControlsChipModel;
import com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpAvControlsChipInteractor implements AvControlsChipInteractor {
    public final StateFlowImpl isEnabled;
    public final StateFlowImpl isShowingAvChip;
    public final StateFlowImpl model;

    public NoOpAvControlsChipInteractor() {
        Boolean bool = Boolean.FALSE;
        this.isEnabled = StateFlowKt.MutableStateFlow(bool);
        this.model = StateFlowKt.MutableStateFlow(new AvControlsChipModel(SensorActivityModel.Inactive.INSTANCE));
        this.isShowingAvChip = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor
    public final StateFlow getModel() {
        return this.model;
    }

    @Override // com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor
    public final StateFlow isEnabled() {
        return this.isEnabled;
    }

    @Override // com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor
    public final StateFlow isShowingAvChip() {
        return this.isShowingAvChip;
    }
}
