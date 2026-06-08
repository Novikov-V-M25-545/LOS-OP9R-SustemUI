package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MobileConnectionRepository$Companion$createNumberOfLevelsFlow$2 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MobileConnectionRepository$Companion$createNumberOfLevelsFlow$2 mobileConnectionRepository$Companion$createNumberOfLevelsFlow$2 = new MobileConnectionRepository$Companion$createNumberOfLevelsFlow$2(3, (Continuation) obj3);
        mobileConnectionRepository$Companion$createNumberOfLevelsFlow$2.I$0 = iIntValue;
        mobileConnectionRepository$Companion$createNumberOfLevelsFlow$2.Z$0 = zBooleanValue;
        return mobileConnectionRepository$Companion$createNumberOfLevelsFlow$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            i++;
        }
        return new Integer(i);
    }
}
