package com.android.systemui.statusbar.notification.promoted.ui.viewmodel;

import com.android.systemui.util.time.SystemClock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SystemClock $systemClock;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1(SystemClock systemClock, Continuation continuation) {
        super(3, continuation);
        this.$systemClock = systemClock;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1 aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1 = new AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1(this.$systemClock, (Continuation) obj3);
        aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.L$0 = (FlowCollector) obj;
        aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.L$1 = (Duration) obj2;
        return aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
    
        if (r0.emit(r15, r14) == r2) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r14.L$1
            kotlin.time.Duration r1 = (kotlin.time.Duration) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r14.label
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L31
            if (r3 == r6) goto L2b
            if (r3 == r5) goto L25
            if (r3 != r4) goto L1d
            kotlin.ResultKt.throwOnFailure(r15)
            goto L8e
        L1d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L25:
            long r5 = r14.J$0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L7c
        L2b:
            long r8 = r14.J$0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L62
        L31:
            kotlin.ResultKt.throwOnFailure(r15)
            int r15 = kotlin.time.Duration.$r8$clinit
            com.android.systemui.util.time.SystemClock r15 = r14.$systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r15 = (com.android.systemui.util.time.impl.SystemClockImpl) r15
            r15.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            kotlin.time.DurationUnit r15 = kotlin.time.DurationUnit.MILLISECONDS
            long r8 = kotlin.time.DurationKt.toDuration(r8, r15)
            if (r1 == 0) goto L7d
            long r10 = r1.rawValue
            int r15 = kotlin.time.Duration.m2657compareToLRDsOJo(r10, r8)
            if (r15 <= 0) goto L7d
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            r14.L$0 = r0
            r14.L$1 = r1
            r14.J$0 = r8
            r14.label = r6
            java.lang.Object r15 = r0.emit(r15, r14)
            if (r15 != r2) goto L62
            goto L8d
        L62:
            long r10 = r1.rawValue
            long r12 = kotlin.time.Duration.m2667unaryMinusUwyO8pc(r8)
            long r10 = kotlin.time.Duration.m2662plusLRDsOJo(r10, r12)
            r14.L$0 = r0
            r14.L$1 = r7
            r14.J$0 = r8
            r14.label = r5
            java.lang.Object r15 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r10, r14)
            if (r15 != r2) goto L7b
            goto L8d
        L7b:
            r5 = r8
        L7c:
            r8 = r5
        L7d:
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            r14.L$0 = r7
            r14.L$1 = r7
            r14.J$0 = r8
            r14.label = r4
            java.lang.Object r14 = r0.emit(r15, r14)
            if (r14 != r2) goto L8e
        L8d:
            return r2
        L8e:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.ui.viewmodel.AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
