package com.android.systemui.navigationbar.gestural.domain;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class GestureInteractor$topActivityBlocked$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        GestureInteractor$topActivityBlocked$1 gestureInteractor$topActivityBlocked$1 = new GestureInteractor$topActivityBlocked$1(4, (Continuation) obj4);
        gestureInteractor$topActivityBlocked$1.L$0 = (TaskInfo) obj;
        gestureInteractor$topActivityBlocked$1.L$1 = (Set) obj2;
        gestureInteractor$topActivityBlocked$1.L$2 = (Set) obj3;
        return gestureInteractor$topActivityBlocked$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.L$0
            com.android.systemui.navigationbar.gestural.domain.TaskInfo r0 = (com.android.systemui.navigationbar.gestural.domain.TaskInfo) r0
            java.lang.Object r1 = r4.L$1
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Object r2 = r4.L$2
            java.util.Set r2 = (java.util.Set) r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r4.label
            if (r4 != 0) goto L42
            kotlin.ResultKt.throwOnFailure(r5)
            if (r0 == 0) goto L3c
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r4 = kotlin.collections.SetsKt.plus(r1, r2)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L24
            goto L3c
        L24:
            java.util.Iterator r4 = r4.iterator()
        L28:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3c
            java.lang.Object r5 = r4.next()
            com.android.systemui.navigationbar.gestural.domain.TaskMatcher r5 = (com.android.systemui.navigationbar.gestural.domain.TaskMatcher) r5
            boolean r5 = r5.matches(r0)
            if (r5 == 0) goto L28
            r4 = 1
            goto L3d
        L3c:
            r4 = 0
        L3d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L42:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.domain.GestureInteractor$topActivityBlocked$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
