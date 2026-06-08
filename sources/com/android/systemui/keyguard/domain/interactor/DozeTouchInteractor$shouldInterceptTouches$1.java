package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.DozeStateModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DozeTouchInteractor$shouldInterceptTouches$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        DozeTouchInteractor$shouldInterceptTouches$1 dozeTouchInteractor$shouldInterceptTouches$1 = new DozeTouchInteractor$shouldInterceptTouches$1(4, (Continuation) obj4);
        dozeTouchInteractor$shouldInterceptTouches$1.Z$0 = zBooleanValue;
        dozeTouchInteractor$shouldInterceptTouches$1.L$0 = (DozeStateModel) obj2;
        dozeTouchInteractor$shouldInterceptTouches$1.Z$1 = zBooleanValue2;
        return dozeTouchInteractor$shouldInterceptTouches$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[FALL_THROUGH] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r4.Z$0
            java.lang.Object r1 = r4.L$0
            com.android.systemui.keyguard.shared.model.DozeStateModel r1 = (com.android.systemui.keyguard.shared.model.DozeStateModel) r1
            boolean r2 = r4.Z$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r4.label
            if (r4 != 0) goto L3a
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyguard.shared.model.DozeStateModel$Companion r4 = com.android.systemui.keyguard.shared.model.DozeStateModel.Companion
            r4.getClass()
            boolean r4 = com.android.systemui.keyguard.shared.model.DozeStateModel.Companion.isDozeOff(r1)
            if (r4 != 0) goto L34
            int r4 = r1.ordinal()
            switch(r4) {
                case 0: goto L29;
                case 1: goto L29;
                case 2: goto L29;
                case 3: goto L29;
                case 4: goto L29;
                case 5: goto L29;
                case 6: goto L34;
                case 7: goto L34;
                case 8: goto L34;
                case 9: goto L34;
                case 10: goto L29;
                case 11: goto L29;
                case 12: goto L29;
                case 13: goto L29;
                case 14: goto L29;
                case 15: goto L29;
                default: goto L23;
            }
        L23:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L29:
            com.android.systemui.keyguard.shared.model.DozeStateModel r4 = com.android.systemui.keyguard.shared.model.DozeStateModel.DOZE_AOD_DOCKED
            if (r1 != r4) goto L2e
            goto L34
        L2e:
            if (r0 == 0) goto L32
            if (r2 != 0) goto L34
        L32:
            r4 = 1
            goto L35
        L34:
            r4 = 0
        L35:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L3a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.DozeTouchInteractor$shouldInterceptTouches$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
