package com.android.systemui.shade.domain.interactor;

import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.FlowTracing$traceAsCounter$2;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeInteractorLegacyImpl implements BaseShadeInteractor {
    public final ReadonlyStateFlow anyExpansion;
    public final ReadonlyStateFlow isAnyExpanded;
    public final StateFlowImpl isNotificationsExpanded;
    public final ReadonlyStateFlow isQsBypassingShade;
    public final ReadonlyStateFlow isQsExpanded;
    public final ReadonlyStateFlow isQsFullscreen;
    public final SafeFlow isUserInteractingWithQs;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isUserInteractingWithShade;
    public final ReadonlyStateFlow qsExpansion;
    public final ReadonlyStateFlow shadeExpansion;

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeInteractorLegacyImpl$isUserInteractingWithShade$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(z || z2);
        }
    }

    public ShadeInteractorLegacyImpl(CoroutineScope coroutineScope, KeyguardRepositoryImpl keyguardRepositoryImpl, ShadeRepository shadeRepository) {
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        ShadeRepositoryImpl shadeRepositoryImpl = (ShadeRepositoryImpl) shadeRepository;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(shadeRepositoryImpl.lockscreenShadeExpansion, keyguardRepositoryImpl.statusBarState, shadeRepositoryImpl.legacyShadeExpansion, shadeRepositoryImpl.qsExpansion, shadeRepositoryImpl.legacyUseSplitShade, new ShadeInteractorLegacyImpl$shadeExpansion$1(null))), new FlowTracing$traceAsCounter$2("panel_expansion", new ShadeInteractorLegacyImpl$$ExternalSyntheticLambda0(), null));
        Float fValueOf = Float.valueOf(0.0f);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineScope, startedEagerly, fValueOf);
        this.shadeExpansion = readonlyStateFlowStateIn;
        Boolean bool = Boolean.FALSE;
        this.isNotificationsExpanded = StateFlowKt.MutableStateFlow(bool);
        ReadonlyStateFlow readonlyStateFlow = shadeRepositoryImpl.qsExpansion;
        this.qsExpansion = readonlyStateFlow;
        this.isQsExpanded = shadeRepositoryImpl.legacyIsQsExpanded;
        this.isQsBypassingShade = shadeRepositoryImpl.legacyExpandImmediate;
        this.isQsFullscreen = shadeRepositoryImpl.legacyQsFullscreen;
        this.anyExpansion = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlowStateIn, readonlyStateFlow, new ShadeInteractorKt$createAnyExpansionFlow$1(3, null)), coroutineScope, startedEagerly, fValueOf);
        this.isAnyExpanded = FlowKt.stateIn(shadeRepositoryImpl.legacyExpandedOrAwaitingInputTransfer, coroutineScope, startedEagerly, bool);
        this.isUserInteractingWithShade = FlowKt.flowCombine(FlowKt.flow(new ShadeInteractorLegacyImpl$userInteractingFlow$1(shadeRepositoryImpl.legacyShadeTracking, shadeRepositoryImpl.legacyShadeExpansion, null)), shadeRepositoryImpl.legacyLockscreenShadeTracking, new AnonymousClass1(3, null));
        this.isUserInteractingWithQs = FlowKt.flow(new ShadeInteractorLegacyImpl$userInteractingFlow$1(shadeRepositoryImpl.legacyQsTracking, shadeRepositoryImpl.qsExpansion, null));
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void collapseEitherShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("collapseEitherShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void collapseNotificationsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("collapseNotificationShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z) {
        throw new UnsupportedOperationException("collapseQuickSettingsShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void expandNotificationsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("expandNotificationShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void expandQuickSettingsShade(String str, TransitionKey transitionKey) {
        throw new UnsupportedOperationException("expandQuickSettingsShade() is not supported in legacy shade");
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow getAnyExpansion() {
        return this.anyExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow getQsExpansion() {
        return this.qsExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow getShadeExpansion() {
        return this.shadeExpansion;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow isAnyExpanded() {
        return this.isAnyExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow isNotificationsExpanded() {
        return this.isNotificationsExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isQsBypassingShade() {
        return this.isQsBypassingShade;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow isQsExpanded() {
        return this.isQsExpanded;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isQsFullscreen() {
        return this.isQsFullscreen;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isUserInteractingWithQs() {
        return this.isUserInteractingWithQs;
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isUserInteractingWithShade() {
        return this.isUserInteractingWithShade;
    }
}
