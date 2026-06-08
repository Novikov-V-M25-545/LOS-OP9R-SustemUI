package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerInteractor {
    public final ReadonlyStateFlow alternateBouncerSupported;
    public final KeyguardBouncerRepositoryImpl bouncerRepository;
    public final ReadonlyStateFlow canShowAlternateBouncer;
    public final ChannelFlowTransformLatest currentDisplayModeSupported;
    public final Lazy deviceEntryBiometricsAllowedInteractor;
    public final Flow isDozingOrAod;
    public final ReadonlyStateFlow isVisible;
    public final Lazy keyguardInteractor;

    public AlternateBouncerInteractor(KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl, FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, CoroutineScope coroutineScope) {
        this.bouncerRepository = keyguardBouncerRepositoryImpl;
        this.deviceEntryBiometricsAllowedInteractor = lazy;
        this.keyguardInteractor = lazy2;
        this.isVisible = keyguardBouncerRepositoryImpl.alternateBouncerVisible;
        ReadonlyStateFlow readonlyStateFlow = fingerprintPropertyRepositoryImpl.sensorType;
        int i = 0;
        AlternateBouncerInteractor$special$$inlined$map$1 alternateBouncerInteractor$special$$inlined$map$1 = new AlternateBouncerInteractor$special$$inlined$map$1(i);
        alternateBouncerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(alternateBouncerInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.Eagerly, bool);
        this.alternateBouncerSupported = readonlyStateFlowStateIn;
        MutableSharedFlow transitionValueFlow = ((KeyguardTransitionInteractor) lazy3.get()).getTransitionValueFlow(KeyguardState.DOZING);
        AlternateBouncerInteractor$special$$inlined$map$2 alternateBouncerInteractor$special$$inlined$map$2 = new AlternateBouncerInteractor$special$$inlined$map$2(i);
        alternateBouncerInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        MutableSharedFlow transitionValueFlow2 = ((KeyguardTransitionInteractor) lazy3.get()).getTransitionValueFlow(KeyguardState.AOD);
        AlternateBouncerInteractor$special$$inlined$map$2 alternateBouncerInteractor$special$$inlined$map$22 = new AlternateBouncerInteractor$special$$inlined$map$2(1);
        alternateBouncerInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = transitionValueFlow2;
        VarHandle.storeStoreFence();
        this.isDozingOrAod = FlowKt.distinctUntilChanged(BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{alternateBouncerInteractor$special$$inlined$map$2, alternateBouncerInteractor$special$$inlined$map$22})));
        this.currentDisplayModeSupported = FlowKt.transformLatest(fingerprintPropertyRepositoryImpl.sensorType, new AlternateBouncerInteractor$special$$inlined$flatMapLatest$1(null, lazy4));
        this.canShowAlternateBouncer = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(readonlyStateFlowStateIn, new AlternateBouncerInteractor$special$$inlined$flatMapLatest$2(null, lazy3, lazy5, lazy6, this))), new AlternateBouncerInteractor$canShowAlternateBouncer$2(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
    }

    public final boolean hide() {
        boolean zIsVisibleState = isVisibleState();
        this.bouncerRepository.setAlternateVisible(false);
        return zIsVisibleState && !isVisibleState();
    }

    public final boolean isVisibleState() {
        return ((Boolean) this.bouncerRepository.alternateBouncerVisible.$$delegate_0.getValue()).booleanValue();
    }
}
