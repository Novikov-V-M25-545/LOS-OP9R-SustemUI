package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerWindowViewModel {
    public final ChannelFlowTransformLatest alternateBouncerWindowRequired;
    public final ReadonlyStateFlow deviceSupportsAlternateBouncer;
    public final Flow isTransitioningToOrFromOrShowingAlternateBouncer;

    public AlternateBouncerWindowViewModel(AlternateBouncerInteractor alternateBouncerInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        ReadonlyStateFlow readonlyStateFlow = alternateBouncerInteractor.alternateBouncerSupported;
        this.deviceSupportsAlternateBouncer = readonlyStateFlow;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.ALTERNATE_BOUNCER);
        AlternateBouncerWindowViewModel$special$$inlined$map$1 alternateBouncerWindowViewModel$special$$inlined$map$1 = new AlternateBouncerWindowViewModel$special$$inlined$map$1();
        alternateBouncerWindowViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        this.isTransitioningToOrFromOrShowingAlternateBouncer = FlowKt.distinctUntilChanged(alternateBouncerWindowViewModel$special$$inlined$map$1);
        this.alternateBouncerWindowRequired = FlowKt.transformLatest(readonlyStateFlow, new AlternateBouncerWindowViewModel$special$$inlined$flatMapLatest$1(null, this));
    }
}
