package com.android.app.displaylib;

import android.util.Log;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PerDisplayInstanceRepositoryImpl$start$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PerDisplayInstanceRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerDisplayInstanceRepositoryImpl$start$2(PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = perDisplayInstanceRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PerDisplayInstanceRepositoryImpl$start$2 perDisplayInstanceRepositoryImpl$start$2 = new PerDisplayInstanceRepositoryImpl$start$2(this.this$0, continuation);
        perDisplayInstanceRepositoryImpl$start$2.L$0 = obj;
        return perDisplayInstanceRepositoryImpl$start$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PerDisplayInstanceRepositoryImpl$start$2 perDisplayInstanceRepositoryImpl$start$2 = (PerDisplayInstanceRepositoryImpl$start$2) create((Set) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        perDisplayInstanceRepositoryImpl$start$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl = this.this$0;
        if (perDisplayInstanceRepositoryImpl.createInstanceEagerly) {
            Set<Integer> setMinus = SetsKt.minus(set, (Iterable) perDisplayInstanceRepositoryImpl.perDisplayInstances.keySet());
            PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl2 = this.this$0;
            for (Integer num : setMinus) {
                Log.d("PerDisplayInstanceRepo", "<" + perDisplayInstanceRepositoryImpl2.debugName + "> eagerly creating instance for displayId=" + num + ".");
                num.getClass();
                perDisplayInstanceRepositoryImpl2.get(num.intValue());
            }
        }
        Set<Integer> setMinus2 = SetsKt.minus(this.this$0.perDisplayInstances.keySet(), (Iterable) set);
        PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl3 = this.this$0;
        for (Integer num2 : setMinus2) {
            Log.d("PerDisplayInstanceRepo", "<" + perDisplayInstanceRepositoryImpl3.debugName + "> destroying instance for displayId=" + num2 + ".");
            Object objRemove = perDisplayInstanceRepositoryImpl3.perDisplayInstances.remove(num2);
            if (objRemove != null) {
                PerDisplayInstanceProvider perDisplayInstanceProvider = perDisplayInstanceRepositoryImpl3.instanceProvider;
                PerDisplayInstanceProviderWithTeardown perDisplayInstanceProviderWithTeardown = perDisplayInstanceProvider instanceof PerDisplayInstanceProviderWithTeardown ? (PerDisplayInstanceProviderWithTeardown) perDisplayInstanceProvider : null;
                if (perDisplayInstanceProviderWithTeardown != null) {
                    perDisplayInstanceProviderWithTeardown.destroyInstance(objRemove);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
