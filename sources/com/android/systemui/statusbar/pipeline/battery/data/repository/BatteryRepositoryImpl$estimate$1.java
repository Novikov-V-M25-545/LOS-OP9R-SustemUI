package com.android.systemui.statusbar.pipeline.battery.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BatteryRepositoryImpl$estimate$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BatteryRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryRepositoryImpl$estimate$1(BatteryRepositoryImpl batteryRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = batteryRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BatteryRepositoryImpl$estimate$1 batteryRepositoryImpl$estimate$1 = new BatteryRepositoryImpl$estimate$1(this.this$0, continuation);
        batteryRepositoryImpl$estimate$1.L$0 = obj;
        return batteryRepositoryImpl$estimate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((BatteryRepositoryImpl$estimate$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009f -> B:13:0x0030). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r10.label
            r3 = 3
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L2d
            if (r2 == r6) goto L29
            if (r2 == r5) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r2 = r10.L$1
            java.lang.String r2 = (java.lang.String) r2
            goto L2d
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L21:
            java.lang.Object r2 = r10.L$1
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8d
        L29:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7e
        L2d:
            kotlin.ResultKt.throwOnFailure(r11)
        L30:
            com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl r11 = r10.this$0
            r10.L$0 = r0
            r10.L$1 = r4
            r10.label = r6
            r11.getClass()
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r10)
            r2.<init>(r6, r7)
            r2.initCancellability()
            com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl$fetchEstimate$2$callback$1 r7 = new com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl$fetchEstimate$2$callback$1
            r7.<init>()
            r7.$continuation = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.statusbar.policy.BatteryController r11 = r11.controller
            com.android.systemui.statusbar.policy.BatteryControllerImpl r11 = (com.android.systemui.statusbar.policy.BatteryControllerImpl) r11
            java.util.ArrayList r8 = r11.mFetchCallbacks
            monitor-enter(r8)
            java.util.ArrayList r9 = r11.mFetchCallbacks     // Catch: java.lang.Throwable -> La2
            r9.add(r7)     // Catch: java.lang.Throwable -> La2
            monitor-exit(r8)     // Catch: java.lang.Throwable -> La2
            boolean r7 = r11.mFetchingEstimate
            if (r7 == 0) goto L63
            goto L75
        L63:
            r11.mFetchingEstimate = r6
            android.os.Handler r7 = r11.mBgHandler
            com.android.systemui.statusbar.policy.BatteryControllerImpl$$ExternalSyntheticLambda0 r8 = new com.android.systemui.statusbar.policy.BatteryControllerImpl$$ExternalSyntheticLambda0
            r9 = 0
            r8.<init>(r9)
            r8.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.post(r8)
        L75:
            java.lang.Object r11 = r2.getResult()
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r11 != r1) goto L7e
            goto La1
        L7e:
            java.lang.String r11 = (java.lang.String) r11
            r10.L$0 = r0
            r10.L$1 = r4
            r10.label = r5
            java.lang.Object r11 = r0.emit(r11, r10)
            if (r11 != r1) goto L8d
            goto La1
        L8d:
            int r11 = kotlin.time.Duration.$r8$clinit
            kotlin.time.DurationUnit r11 = kotlin.time.DurationUnit.MINUTES
            long r7 = kotlin.time.DurationKt.toDuration(r5, r11)
            r10.L$0 = r0
            r10.L$1 = r4
            r10.label = r3
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r7, r10)
            if (r11 != r1) goto L30
        La1:
            return r1
        La2:
            r10 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> La2
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl$estimate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
