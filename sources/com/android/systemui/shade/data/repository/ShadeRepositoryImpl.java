package com.android.systemui.shade.data.repository;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeRepositoryImpl implements ShadeRepository {
    public final StateFlowImpl _legacyExpandImmediate;
    public final StateFlowImpl _legacyExpandedOrAwaitingInputTransfer;
    public final StateFlowImpl _legacyIsClosing;
    public final StateFlowImpl _legacyIsQsExpanded;
    public final StateFlowImpl _legacyQsFullscreen;
    public final StateFlowImpl _legacyQsTracking;
    public final StateFlowImpl _legacyShadeExpansion;
    public final StateFlowImpl _legacyShadeTracking;
    public final StateFlowImpl _lockscreenShadeExpansion;
    public final StateFlowImpl _qsExpansion;
    public final StateFlowImpl _udfpsTransitionToFullShadeProgress;
    public final CoroutineScope backgroundScope;
    public final SharedFlowImpl currentFling;
    public final ReadonlyStateFlow legacyExpandImmediate;
    public final ReadonlyStateFlow legacyExpandedOrAwaitingInputTransfer;
    public final ReadonlyStateFlow legacyIsClosing;
    public final ReadonlyStateFlow legacyIsQsExpanded;
    public final StateFlowImpl legacyLockscreenShadeTracking;
    public final ReadonlyStateFlow legacyQsFullscreen;
    public final ReadonlyStateFlow legacyQsTracking;
    public final ReadonlyStateFlow legacyShadeExpansion;
    public final ReadonlyStateFlow legacyShadeTracking;
    public final StateFlowImpl legacyUseSplitShade;
    public final ReadonlyStateFlow lockscreenShadeExpansion;
    public final ReadonlyStateFlow qsExpansion;
    public final CopyOnWriteArrayList shadeOverlayBoundsListeners;
    public final ReadonlyStateFlow udfpsTransitionToFullShadeProgress;

    /* JADX INFO: renamed from: com.android.systemui.shade.data.repository.ShadeRepositoryImpl$setCurrentFling$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FlingInfo $info;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlingInfo flingInfo, Continuation continuation) {
            super(2, continuation);
            this.$info = flingInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeRepositoryImpl.this.new AnonymousClass1(this.$info, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlowImpl sharedFlowImpl = ShadeRepositoryImpl.this.currentFling;
                FlingInfo flingInfo = this.$info;
                this.label = 1;
                if (sharedFlowImpl.emit(flingInfo, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public ShadeRepositoryImpl(CoroutineScope coroutineScope) {
        this.backgroundScope = coroutineScope;
        Float fValueOf = Float.valueOf(0.0f);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(fValueOf);
        this._qsExpansion = stateFlowImplMutableStateFlow;
        this.qsExpansion = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.shadeOverlayBoundsListeners = new CopyOnWriteArrayList();
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(fValueOf);
        this._lockscreenShadeExpansion = stateFlowImplMutableStateFlow2;
        this.lockscreenShadeExpansion = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(fValueOf);
        this._udfpsTransitionToFullShadeProgress = stateFlowImplMutableStateFlow3;
        this.udfpsTransitionToFullShadeProgress = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        this.currentFling = SharedFlowKt.MutableSharedFlow$default(2, 0, BufferOverflow.DROP_OLDEST, 2);
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(fValueOf);
        this._legacyShadeExpansion = stateFlowImplMutableStateFlow4;
        this.legacyShadeExpansion = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this._legacyShadeTracking = stateFlowImplMutableStateFlow5;
        this.legacyShadeTracking = new ReadonlyStateFlow(stateFlowImplMutableStateFlow5);
        this.legacyLockscreenShadeTracking = StateFlowKt.MutableStateFlow(bool);
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._legacyQsTracking = stateFlowImplMutableStateFlow6;
        this.legacyQsTracking = new ReadonlyStateFlow(stateFlowImplMutableStateFlow6);
        StateFlowImpl stateFlowImplMutableStateFlow7 = StateFlowKt.MutableStateFlow(bool);
        this._legacyExpandedOrAwaitingInputTransfer = stateFlowImplMutableStateFlow7;
        this.legacyExpandedOrAwaitingInputTransfer = new ReadonlyStateFlow(stateFlowImplMutableStateFlow7);
        StateFlowImpl stateFlowImplMutableStateFlow8 = StateFlowKt.MutableStateFlow(bool);
        this._legacyIsQsExpanded = stateFlowImplMutableStateFlow8;
        this.legacyIsQsExpanded = new ReadonlyStateFlow(stateFlowImplMutableStateFlow8);
        StateFlowImpl stateFlowImplMutableStateFlow9 = StateFlowKt.MutableStateFlow(bool);
        this._legacyExpandImmediate = stateFlowImplMutableStateFlow9;
        this.legacyExpandImmediate = new ReadonlyStateFlow(stateFlowImplMutableStateFlow9);
        this.legacyUseSplitShade = StateFlowKt.MutableStateFlow(bool);
        StateFlowImpl stateFlowImplMutableStateFlow10 = StateFlowKt.MutableStateFlow(bool);
        this._legacyQsFullscreen = stateFlowImplMutableStateFlow10;
        this.legacyQsFullscreen = new ReadonlyStateFlow(stateFlowImplMutableStateFlow10);
        StateFlowImpl stateFlowImplMutableStateFlow11 = StateFlowKt.MutableStateFlow(bool);
        this._legacyIsClosing = stateFlowImplMutableStateFlow11;
        this.legacyIsClosing = new ReadonlyStateFlow(stateFlowImplMutableStateFlow11);
    }

    public final void setCurrentFling(FlingInfo flingInfo) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(flingInfo, null), 3);
    }

    public final void setLegacyShadeTracking(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this._legacyShadeTracking, null);
    }
}
