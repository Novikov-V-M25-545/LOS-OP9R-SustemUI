package com.android.systemui.shade.data.repository;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2 shadeDisplaysRepositoryImpl$displayIdFromPolicy$2 = new ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2(4, (Continuation) obj4);
        shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.I$0 = iIntValue;
        shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.L$0 = (Set) obj2;
        shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.Z$0 = zBooleanValue;
        return shadeDisplaysRepositoryImpl$displayIdFromPolicy$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        Set set = (Set) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z || !set.contains(new Integer(i))) {
            i = 0;
        }
        return new Integer(i);
    }
}
