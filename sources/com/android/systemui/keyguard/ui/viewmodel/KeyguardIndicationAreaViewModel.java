package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.domain.interactor.BurnInInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardIndicationAreaViewModel {
    public final Flow burnIn;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 configurationChange;
    public final Flow indicationAreaTranslationX;
    public final Flow isIndicationAreaPadded;
    public final CoroutineDispatcher mainDispatcher;
    public final Flow visible;

    public KeyguardIndicationAreaViewModel(KeyguardInteractor keyguardInteractor, BurnInInteractor burnInInteractor, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, ConfigurationInteractor configurationInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalSceneInteractor communalSceneInteractor, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        this.mainDispatcher = coroutineDispatcher2;
        this.configurationChange = ((ConfigurationInteractorImpl) configurationInteractor).onAnyConfigurationChange;
        ReadonlyStateFlow readonlyStateFlow = keyguardInteractor.statusBarState;
        KeyguardIndicationAreaViewModel$special$$inlined$map$2 keyguardIndicationAreaViewModel$special$$inlined$map$2 = new KeyguardIndicationAreaViewModel$special$$inlined$map$2(2);
        keyguardIndicationAreaViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.visible = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{keyguardIndicationAreaViewModel$special$$inlined$map$2, communalSceneInteractor.isCommunalVisible}));
        this.isIndicationAreaPadded = FlowKt.distinctUntilChanged(FlowKt.flowCombine(keyguardQuickAffordancesCombinedViewModel.startButton, keyguardQuickAffordancesCombinedViewModel.endButton, new KeyguardIndicationAreaViewModel$isIndicationAreaPadded$1(3, null)));
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.flowCombine(burnInInteractor.burnIn(R.dimen.default_burn_in_prevention_offset), keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.AOD), new KeyguardIndicationAreaViewModel$burnIn$1(3, null))), coroutineDispatcher);
        this.burnIn = flowFlowOn;
        KeyguardIndicationAreaViewModel$special$$inlined$map$2 keyguardIndicationAreaViewModel$special$$inlined$map$22 = new KeyguardIndicationAreaViewModel$special$$inlined$map$2(0);
        keyguardIndicationAreaViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        this.indicationAreaTranslationX = FlowKt.flowOn(keyguardIndicationAreaViewModel$special$$inlined$map$22, coroutineDispatcher2);
    }
}
