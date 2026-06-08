package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.GridLayoutTypeRepository;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GridLayoutTypeInteractor {
    public final ChannelFlowTransformLatest layout;
    public final GridLayoutTypeRepository repo;

    public GridLayoutTypeInteractor(GridLayoutTypeRepository gridLayoutTypeRepository, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        this.repo = gridLayoutTypeRepository;
        this.layout = FlowKt.transformLatest(shadeModeInteractorImpl.shadeMode, new GridLayoutTypeInteractor$special$$inlined$flatMapLatest$1(null, this));
    }
}
