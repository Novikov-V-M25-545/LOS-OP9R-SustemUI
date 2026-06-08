package com.android.systemui.statusbar.featurepods.sharescreen.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShareScreenPrivacyIndicatorInteractor {
    public final ReadonlyStateFlow isChipVisible;
    public final StateFlowImpl isSharingActive;
    public final Resources resources;

    public ShareScreenPrivacyIndicatorInteractor(Resources resources, ConfigurationRepository configurationRepository, CoroutineScope coroutineScope) {
        this.resources = resources;
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.isSharingActive = stateFlowImplMutableStateFlow;
        this.isChipVisible = FlowKt.stateIn(FlowKt.flowCombine(FlowKt.onStart(((ConfigurationRepositoryImpl) configurationRepository).onAnyConfigurationChange, new ShareScreenPrivacyIndicatorInteractor$isChipVisible$1(2, null)), stateFlowImplMutableStateFlow, new ShareScreenPrivacyIndicatorInteractor$isChipVisible$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
    }
}
