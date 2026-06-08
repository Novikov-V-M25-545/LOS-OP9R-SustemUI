package com.android.systemui.clock.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ClockInteractor$currentTime$1$ticker$1 extends SuspendLambda implements Function2 {
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ClockInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockInteractor$currentTime$1$ticker$1(ClockInteractor clockInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = clockInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ClockInteractor$currentTime$1$ticker$1 clockInteractor$currentTime$1$ticker$1 = new ClockInteractor$currentTime$1$ticker$1(this.this$0, continuation);
        clockInteractor$currentTime$1$ticker$1.L$0 = obj;
        return clockInteractor$currentTime$1$ticker$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((ClockInteractor$currentTime$1$ticker$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043 A[PHI: r5
  0x0043: PHI (r5v1 long) = (r5v2 long), (r5v3 long) binds: [B:12:0x0040, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0061 -> B:11:0x0034). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r11.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L24
            if (r2 == r4) goto L1e
            if (r2 != r3) goto L16
            long r5 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L34
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1e:
            long r5 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L43
        L24:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.clock.domain.interactor.ClockInteractor r12 = r11.this$0
            com.android.systemui.util.time.SystemClock r12 = r12.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r12 = (com.android.systemui.util.time.impl.SystemClockImpl) r12
            r12.getClass()
            long r5 = java.lang.System.currentTimeMillis()
        L34:
            r11.L$0 = r0
            r11.J$0 = r5
            r11.label = r4
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            java.lang.Object r12 = r0.emit(r12, r11)
            if (r12 != r1) goto L43
            goto L63
        L43:
            com.android.systemui.clock.domain.interactor.ClockInteractor r12 = r11.this$0
            com.android.systemui.util.time.SystemClock r12 = r12.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r12 = (com.android.systemui.util.time.impl.SystemClockImpl) r12
            r12.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r5
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 % r9
            long r9 = r9 - r7
            r11.L$0 = r0
            r11.J$0 = r5
            r11.J$1 = r7
            r11.label = r3
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r9, r11)
            if (r12 != r1) goto L34
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clock.domain.interactor.ClockInteractor$currentTime$1$ticker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
