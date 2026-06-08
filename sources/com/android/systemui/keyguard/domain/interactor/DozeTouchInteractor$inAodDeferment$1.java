package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.DozeStateModel;
import com.android.systemui.power.shared.model.DozeScreenStateModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DozeTouchInteractor$inAodDeferment$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DozeTouchInteractor$inAodDeferment$1 dozeTouchInteractor$inAodDeferment$1 = new DozeTouchInteractor$inAodDeferment$1(3, (Continuation) obj3);
        dozeTouchInteractor$inAodDeferment$1.L$0 = (DozeStateModel) obj;
        dozeTouchInteractor$inAodDeferment$1.L$1 = (DozeScreenStateModel) obj2;
        return dozeTouchInteractor$inAodDeferment$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DozeStateModel dozeStateModel = (DozeStateModel) this.L$0;
        DozeScreenStateModel dozeScreenStateModel = (DozeScreenStateModel) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(dozeStateModel == DozeStateModel.DOZE_AOD && dozeScreenStateModel == DozeScreenStateModel.ON);
    }
}
