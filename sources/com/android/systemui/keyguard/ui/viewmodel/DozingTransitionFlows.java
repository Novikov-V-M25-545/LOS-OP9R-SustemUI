package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozingTransitionFlows {
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 wasHiddenAuthUIShowingWhileDozing;

    public DozingTransitionFlows(KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        StateFlow stateFlow = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        DozingTransitionFlows$special$$inlined$map$2 dozingTransitionFlows$special$$inlined$map$2 = new DozingTransitionFlows$special$$inlined$map$2(1);
        dozingTransitionFlows$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(dozingTransitionFlows$special$$inlined$map$2, new DozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1(null, this));
        DozingTransitionFlows$special$$inlined$map$2 dozingTransitionFlows$special$$inlined$map$22 = new DozingTransitionFlows$special$$inlined$map$2(2);
        dozingTransitionFlows$special$$inlined$map$22.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        Flow flowNonAuthUIAlpha = nonAuthUIAlpha(null);
        DozingTransitionFlows$special$$inlined$map$2 dozingTransitionFlows$special$$inlined$map$23 = new DozingTransitionFlows$special$$inlined$map$2(0);
        dozingTransitionFlows$special$$inlined$map$23.$this_unsafeTransform$inlined = flowNonAuthUIAlpha;
        VarHandle.storeStoreFence();
        this.wasHiddenAuthUIShowingWhileDozing = FlowKt.onStart(FlowKt.flowCombine(dozingTransitionFlows$special$$inlined$map$22, dozingTransitionFlows$special$$inlined$map$23, new DozingTransitionFlows$wasHiddenAuthUIShowingWhileDozing$3(3, null)), new DozingTransitionFlows$wasHiddenAuthUIShowingWhileDozing$4(2, null));
    }

    public final Flow nonAuthUIAlpha(KeyguardState keyguardState) {
        StateFlow stateFlow = this.keyguardTransitionInteractor.startedKeyguardTransitionStep;
        DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 = new DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1(0);
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$this_unsafeTransform$inlined = stateFlow;
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$from$inlined = keyguardState;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.transformLatest(dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1, new DozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1(null, this)));
    }
}
