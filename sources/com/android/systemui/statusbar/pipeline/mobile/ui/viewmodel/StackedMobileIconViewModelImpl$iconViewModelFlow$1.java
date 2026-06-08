package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StackedMobileIconViewModelImpl$iconViewModelFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$iconViewModelFlow$1 stackedMobileIconViewModelImpl$iconViewModelFlow$1 = new StackedMobileIconViewModelImpl$iconViewModelFlow$1(3, (Continuation) obj3);
        stackedMobileIconViewModelImpl$iconViewModelFlow$1.L$0 = (List) obj;
        stackedMobileIconViewModelImpl$iconViewModelFlow$1.L$1 = (Integer) obj2;
        return stackedMobileIconViewModelImpl$iconViewModelFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        Integer num = (Integer) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        StackedMobileIconViewModelImpl$iconViewModelFlow$1$invokeSuspend$$inlined$sortedByDescending$1 stackedMobileIconViewModelImpl$iconViewModelFlow$1$invokeSuspend$$inlined$sortedByDescending$1 = new StackedMobileIconViewModelImpl$iconViewModelFlow$1$invokeSuspend$$inlined$sortedByDescending$1();
        stackedMobileIconViewModelImpl$iconViewModelFlow$1$invokeSuspend$$inlined$sortedByDescending$1.$activeSubId$inlined = num;
        VarHandle.storeStoreFence();
        return CollectionsKt.sortedWith(list, stackedMobileIconViewModelImpl$iconViewModelFlow$1$invokeSuspend$$inlined$sortedByDescending$1);
    }
}
