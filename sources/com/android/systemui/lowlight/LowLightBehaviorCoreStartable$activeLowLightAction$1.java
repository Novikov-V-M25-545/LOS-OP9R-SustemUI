package com.android.systemui.lowlight;

import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LowLightBehaviorCoreStartable$activeLowLightAction$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LowLightBehaviorCoreStartable$activeLowLightAction$1 lowLightBehaviorCoreStartable$activeLowLightAction$1 = new LowLightBehaviorCoreStartable$activeLowLightAction$1(3, (Continuation) obj3);
        lowLightBehaviorCoreStartable$activeLowLightAction$1.L$0 = (LowLightActionEntry) obj;
        lowLightBehaviorCoreStartable$activeLowLightAction$1.L$1 = (LowLightActionEntry) obj2;
        return lowLightBehaviorCoreStartable$activeLowLightAction$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LowLightActionEntry lowLightActionEntry = (LowLightActionEntry) this.L$0;
        LowLightActionEntry lowLightActionEntry2 = (LowLightActionEntry) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return lowLightActionEntry == null ? lowLightActionEntry2 : lowLightActionEntry;
    }
}
