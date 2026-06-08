package com.android.systemui.actioncorner.data.repository;

import com.android.systemui.actioncorner.data.model.ActionType;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ActionCornerSettingRepository$isAnyActionConfigured$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ActionCornerSettingRepository$isAnyActionConfigured$1 actionCornerSettingRepository$isAnyActionConfigured$1 = new ActionCornerSettingRepository$isAnyActionConfigured$1(5, (Continuation) obj5);
        actionCornerSettingRepository$isAnyActionConfigured$1.L$0 = (ActionType) obj;
        actionCornerSettingRepository$isAnyActionConfigured$1.L$1 = (ActionType) obj2;
        actionCornerSettingRepository$isAnyActionConfigured$1.L$2 = (ActionType) obj3;
        actionCornerSettingRepository$isAnyActionConfigured$1.L$3 = (ActionType) obj4;
        return actionCornerSettingRepository$isAnyActionConfigured$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActionType actionType = (ActionType) this.L$0;
        ActionType actionType2 = (ActionType) this.L$1;
        ActionType actionType3 = (ActionType) this.L$2;
        ActionType actionType4 = (ActionType) this.L$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List listAsList = Arrays.asList(actionType, actionType2, actionType3, actionType4);
        boolean z = false;
        if (listAsList == null || !listAsList.isEmpty()) {
            Iterator it = listAsList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ActionType) it.next()) != ActionType.NONE) {
                    z = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
