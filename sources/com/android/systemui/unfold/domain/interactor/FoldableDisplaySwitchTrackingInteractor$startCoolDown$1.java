package com.android.systemui.unfold.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FoldableDisplaySwitchTrackingInteractor$startCoolDown$1 extends SuspendLambda implements Function2 {
    long J$0;
    int label;
    final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableDisplaySwitchTrackingInteractor$startCoolDown$1(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = foldableDisplaySwitchTrackingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FoldableDisplaySwitchTrackingInteractor$startCoolDown$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoldableDisplaySwitchTrackingInteractor$startCoolDown$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            long r0 = r7.J$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3f
            goto L83
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0
            com.android.systemui.util.time.SystemClock r8 = r8.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r8 = (com.android.systemui.util.time.impl.SystemClockImpl) r8
            r8.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge r8 = r8.startOrEndEvent     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            long r5 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.COOL_DOWN_DURATION     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 r8 = kotlinx.coroutines.flow.FlowKt.m2682timeoutHG0u8IE(r8, r5)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1$1 r1 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1.AnonymousClass1.INSTANCE     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            r7.J$0 = r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            r7.label = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            java.lang.Object r7 = r8.collect(r1, r7)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L3e
            if (r7 != r0) goto L83
            return r0
        L3e:
            r0 = r3
        L3f:
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0
            com.android.systemui.util.time.SystemClock r8 = r8.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r8 = (com.android.systemui.util.time.impl.SystemClockImpl) r8
            r8.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r0
            boolean r8 = android.os.Trace.isEnabled()
            if (r8 == 0) goto L62
            java.lang.String r8 = "cool down finished, lasted "
            java.lang.String r0 = " ms"
            java.lang.String r8 = androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(r8, r0, r2)
            r0 = 4096(0x1000, double:2.0237E-320)
            java.lang.String r2 = "FoldableDisplaySwitch"
            android.os.Trace.instantForTrack(r0, r2, r8)
        L62:
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r8 = r7.this$0
            kotlinx.coroutines.flow.StateFlowImpl r0 = r8._displaySwitchState
            com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle r1 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle
            com.android.systemui.display.data.repository.DeviceStateRepositoryImpl r8 = r8.deviceStateRepository
            kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r8.state
            kotlinx.coroutines.flow.StateFlow r8 = r8.$$delegate_0
            java.lang.Object r8 = r8.getValue()
            com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r8 = (com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState) r8
            r2 = 0
            r1.<init>(r8, r2)
            r0.getClass()
            r8 = 0
            r0.updateState(r8, r1)
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r7 = r7.this$0
            r7.isCoolingDown = r2
        L83:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$startCoolDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
