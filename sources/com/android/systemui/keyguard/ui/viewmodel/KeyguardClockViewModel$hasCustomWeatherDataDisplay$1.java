package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardClockViewModel$hasCustomWeatherDataDisplay$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        KeyguardClockViewModel$hasCustomWeatherDataDisplay$1 keyguardClockViewModel$hasCustomWeatherDataDisplay$1 = new KeyguardClockViewModel$hasCustomWeatherDataDisplay$1(3, (Continuation) obj3);
        keyguardClockViewModel$hasCustomWeatherDataDisplay$1.Z$0 = zBooleanValue;
        keyguardClockViewModel$hasCustomWeatherDataDisplay$1.L$0 = (ClockController) obj2;
        return keyguardClockViewModel$hasCustomWeatherDataDisplay$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean hasCustomWeatherDataDisplay;
        boolean z = this.Z$0;
        ClockController clockController = (ClockController) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (clockController != null) {
            hasCustomWeatherDataDisplay = (z ? clockController.getLargeClock() : clockController.getSmallClock()).getConfig().getHasCustomWeatherDataDisplay();
        } else {
            hasCustomWeatherDataDisplay = false;
        }
        return Boolean.valueOf(hasCustomWeatherDataDisplay);
    }
}
