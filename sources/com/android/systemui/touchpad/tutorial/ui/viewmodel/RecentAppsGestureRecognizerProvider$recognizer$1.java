package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class RecentAppsGestureRecognizerProvider$recognizer$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        RecentAppsGestureRecognizerProvider$recognizer$1 recentAppsGestureRecognizerProvider$recognizer$1 = new RecentAppsGestureRecognizerProvider$recognizer$1(3, (Continuation) obj3);
        recentAppsGestureRecognizerProvider$recognizer$1.I$0 = iIntValue;
        recentAppsGestureRecognizerProvider$recognizer$1.F$0 = fFloatValue;
        return recentAppsGestureRecognizerProvider$recognizer$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        float f = this.F$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new Pair(new Integer(i), new Float(f));
    }
}
