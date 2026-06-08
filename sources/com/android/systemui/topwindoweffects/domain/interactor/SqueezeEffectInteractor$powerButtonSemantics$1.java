package com.android.systemui.topwindoweffects.domain.interactor;

import android.os.SystemProperties;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SqueezeEffectInteractor$powerButtonSemantics$1 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ SqueezeEffectInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SqueezeEffectInteractor$powerButtonSemantics$1(SqueezeEffectInteractor squeezeEffectInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = squeezeEffectInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        SqueezeEffectInteractor$powerButtonSemantics$1 squeezeEffectInteractor$powerButtonSemantics$1 = new SqueezeEffectInteractor$powerButtonSemantics$1(this.this$0, (Continuation) obj4);
        squeezeEffectInteractor$powerButtonSemantics$1.Z$0 = zBooleanValue;
        squeezeEffectInteractor$powerButtonSemantics$1.Z$1 = zBooleanValue2;
        squeezeEffectInteractor$powerButtonSemantics$1.Z$2 = zBooleanValue3;
        return squeezeEffectInteractor$powerButtonSemantics$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.squeezeEffectRepository.getClass();
        boolean zAreEqual = Intrinsics.areEqual(SystemProperties.get("persist.lpp_invocation.haptics", "no_rumble"), "with_rumble");
        if (!z2) {
            return PowerButtonSemantics.CANCEL_SQUEEZE;
        }
        if (z && z2 && zAreEqual) {
            return PowerButtonSemantics.START_SQUEEZE_WITH_RUMBLE;
        }
        if (z && z2 && !zAreEqual) {
            return PowerButtonSemantics.START_SQUEEZE_WITHOUT_RUMBLE;
        }
        if (!z && z2 && z3) {
            return PowerButtonSemantics.PLAY_DEFAULT_ASSISTANT_HAPTICS;
        }
        return null;
    }
}
