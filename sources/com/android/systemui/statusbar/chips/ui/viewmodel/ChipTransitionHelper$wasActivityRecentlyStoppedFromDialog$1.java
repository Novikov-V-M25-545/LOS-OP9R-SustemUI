package com.android.systemui.statusbar.chips.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ChipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ChipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1 chipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1 = new ChipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1(3, (Continuation) obj3);
        chipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1.L$0 = (FlowCollector) obj;
        return chipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r0.emit(r7, r6) != r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L27
            if (r2 == r5) goto L23
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L44
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L37
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r6.L$0 = r0
            r6.label = r5
            java.lang.Object r7 = r0.emit(r7, r6)
            if (r7 != r1) goto L37
            goto L51
        L37:
            r6.L$0 = r0
            r6.label = r4
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
            if (r7 != r1) goto L44
            goto L51
        L44:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r2 = 0
            r6.L$0 = r2
            r6.label = r3
            java.lang.Object r6 = r0.emit(r7, r6)
            if (r6 != r1) goto L52
        L51:
            return r1
        L52:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
