package com.android.systemui.communal.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CommunalViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CommunalViewModel communalViewModel = this.f$0;
        CommunalSettingsInteractor communalSettingsInteractor = communalViewModel.communalSettingsInteractor;
        Flow flowMutableStateFlow = communalSettingsInteractor.repository.getV2FlagEnabled() ? communalSettingsInteractor.manualOpenEnabled : StateFlowKt.MutableStateFlow(Boolean.valueOf(communalViewModel.swipeToHub));
        if (!communalSettingsInteractor.repository.getV2FlagEnabled()) {
            return flowMutableStateFlow;
        }
        StateFlow stateFlow = communalViewModel.keyguardTransitionInteractor.startedKeyguardTransitionStep;
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$1 = new CommunalViewModel$special$$inlined$map$1(3);
        communalViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        return BooleanFlowOperators.allOf(flowMutableStateFlow, communalViewModel$special$$inlined$map$1, BooleanFlowOperators.not(((ShadeInteractorImpl) communalViewModel.shadeInteractor).isAnyFullyExpanded));
    }
}
