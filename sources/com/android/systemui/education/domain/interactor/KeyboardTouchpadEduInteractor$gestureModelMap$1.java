package com.android.systemui.education.domain.interactor;

import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.data.model.GestureEduModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyboardTouchpadEduInteractor$gestureModelMap$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        KeyboardTouchpadEduInteractor$gestureModelMap$1 keyboardTouchpadEduInteractor$gestureModelMap$1 = new KeyboardTouchpadEduInteractor$gestureModelMap$1(5, (Continuation) obj5);
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$0 = (GestureEduModel) obj;
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$1 = (GestureEduModel) obj2;
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$2 = (GestureEduModel) obj3;
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$3 = (GestureEduModel) obj4;
        return keyboardTouchpadEduInteractor$gestureModelMap$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GestureEduModel gestureEduModel = (GestureEduModel) this.L$0;
        GestureEduModel gestureEduModel2 = (GestureEduModel) this.L$1;
        GestureEduModel gestureEduModel3 = (GestureEduModel) this.L$2;
        GestureEduModel gestureEduModel4 = (GestureEduModel) this.L$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return MapsKt.mapOf(new Pair(GestureType.BACK, gestureEduModel), new Pair(GestureType.HOME, gestureEduModel2), new Pair(GestureType.OVERVIEW, gestureEduModel3), new Pair(GestureType.ALL_APPS, gestureEduModel4));
    }
}
