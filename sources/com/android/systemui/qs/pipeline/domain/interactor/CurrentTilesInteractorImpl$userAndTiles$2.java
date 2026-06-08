package com.android.systemui.qs.pipeline.domain.interactor;

import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class CurrentTilesInteractorImpl$userAndTiles$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CurrentTilesInteractorImpl$userAndTiles$2 currentTilesInteractorImpl$userAndTiles$2 = new CurrentTilesInteractorImpl$userAndTiles$2(3, (Continuation) obj3);
        currentTilesInteractorImpl$userAndTiles$2.L$0 = (UserTilesAndComponents) obj;
        currentTilesInteractorImpl$userAndTiles$2.L$1 = (UserTilesAndComponents) obj2;
        return currentTilesInteractorImpl$userAndTiles$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserTilesAndComponents userTilesAndComponents = (UserTilesAndComponents) this.L$0;
        UserTilesAndComponents userTilesAndComponents2 = (UserTilesAndComponents) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = userTilesAndComponents.userId;
        int i2 = userTilesAndComponents2.userId;
        boolean z = i != i2;
        List list = userTilesAndComponents2.tiles;
        Set set = userTilesAndComponents2.installedComponents;
        DataWithUserChange dataWithUserChange = new DataWithUserChange();
        dataWithUserChange.userId = i2;
        dataWithUserChange.tiles = list;
        dataWithUserChange.installedComponents = set;
        dataWithUserChange.userChange = z;
        VarHandle.storeStoreFence();
        return dataWithUserChange;
    }
}
