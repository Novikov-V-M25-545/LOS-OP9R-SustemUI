package com.android.systemui.display.domain.interactor;

import com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class RearDisplayStateInteractorImpl$state$1 extends SuspendLambda implements Function4 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    Object L$3;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        RearDisplayStateInteractorImpl$state$1 rearDisplayStateInteractorImpl$state$1 = new RearDisplayStateInteractorImpl$state$1(4, (Continuation) obj4);
        rearDisplayStateInteractorImpl$state$1.L$0 = (FlowCollector) obj;
        rearDisplayStateInteractorImpl$state$1.L$1 = (DeviceStateRepository$DeviceState) obj2;
        rearDisplayStateInteractorImpl$state$1.L$2 = (Set) obj3;
        return rearDisplayStateInteractorImpl$state$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r0.emit(com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State.Disabled.INSTANCE, r8) == r3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        if (r0.emit(r9, r8) == r3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        return r3;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r8.L$1
            com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r1 = (com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState) r1
            java.lang.Object r2 = r8.L$2
            java.util.Set r2 = (java.util.Set) r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r8.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L29
            if (r4 == r6) goto L21
            if (r4 != r5) goto L19
            goto L21
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L21:
            java.lang.Object r8 = r8.L$3
            android.view.Display r8 = (android.view.Display) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L80
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r9 = r2.iterator()
        L32:
            boolean r2 = r9.hasNext()
            r4 = 0
            if (r2 == 0) goto L49
            java.lang.Object r2 = r9.next()
            r7 = r2
            android.view.Display r7 = (android.view.Display) r7
            int r7 = r7.getFlags()
            r7 = r7 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L32
            goto L4a
        L49:
            r2 = r4
        L4a:
            android.view.Display r2 = (android.view.Display) r2
            com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r9 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.REAR_DISPLAY_OUTER_DEFAULT
            if (r1 == r9) goto L63
            r8.L$0 = r4
            r8.L$1 = r4
            r8.L$2 = r4
            r8.L$3 = r4
            r8.label = r6
            com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State$Disabled r9 = com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State.Disabled.INSTANCE
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r3) goto L80
            goto L7f
        L63:
            if (r2 == 0) goto L80
            com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State$Enabled r9 = new com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State$Enabled
            r9.<init>()
            r9.innerDisplay = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.L$0 = r4
            r8.L$1 = r4
            r8.L$2 = r4
            r8.L$3 = r4
            r8.label = r5
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r3) goto L80
        L7f:
            return r3
        L80:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.domain.interactor.RearDisplayStateInteractorImpl$state$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
