package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryForegroundViewModel$isShowingAodOrDozing$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        DeviceEntryForegroundViewModel$isShowingAodOrDozing$1 deviceEntryForegroundViewModel$isShowingAodOrDozing$1 = new DeviceEntryForegroundViewModel$isShowingAodOrDozing$1(3, (Continuation) obj3);
        deviceEntryForegroundViewModel$isShowingAodOrDozing$1.L$0 = (TransitionStep) obj;
        deviceEntryForegroundViewModel$isShowingAodOrDozing$1.F$0 = fFloatValue;
        return deviceEntryForegroundViewModel$isShowingAodOrDozing$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransitionStep transitionStep = (TransitionStep) this.L$0;
        float f = this.F$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(transitionStep.to == KeyguardState.AOD || f == 1.0f);
    }
}
