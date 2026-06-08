package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarOperatorNameViewModel {
    public final ChannelFlowTransformLatest operatorName;

    public StatusBarOperatorNameViewModel(MobileIconsInteractor mobileIconsInteractor) {
        this.operatorName = FlowKt.transformLatest(mobileIconsInteractor.getDefaultDataSubId$1(), new StatusBarOperatorNameViewModel$special$$inlined$flatMapLatest$1(null, mobileIconsInteractor));
    }
}
