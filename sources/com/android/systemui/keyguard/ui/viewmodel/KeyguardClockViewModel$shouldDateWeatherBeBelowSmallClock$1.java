package com.android.systemui.keyguard.ui.viewmodel;

import android.content.res.Configuration;
import com.android.systemui.animation.AxisDefinition;
import com.android.systemui.animation.GSFAxes;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ KeyguardClockInteractor $keyguardClockInteractor;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ KeyguardClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1(KeyguardClockInteractor keyguardClockInteractor, KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
        super(5, continuation);
        this.$keyguardClockInteractor = keyguardClockInteractor;
        this.this$0 = keyguardClockViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1 keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1 = new KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1(this.$keyguardClockInteractor, this.this$0, (Continuation) obj5);
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.Z$0 = zBooleanValue;
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.Z$1 = zBooleanValue2;
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.L$0 = (Configuration) obj3;
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.L$1 = (ClockController) obj4;
        return keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Float f;
        ClockAxisStyle axes;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        Configuration configuration = (Configuration) this.L$0;
        ClockController clockController = (ClockController) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z3 = configuration.getLayoutDirection() == 1;
        if (z || z3) {
            return Boolean.TRUE;
        }
        ClockSettings clockSettings = this.$keyguardClockInteractor.keyguardClockRepository.clockRegistry.settings;
        if (clockSettings == null || (axes = clockSettings.getAxes()) == null) {
            f = null;
        } else {
            AxisDefinition axisDefinition = GSFAxes.WEIGHT;
            f = axes.get("wdth");
        }
        if (f != null) {
            KeyguardClockViewModel keyguardClockViewModel = this.this$0;
            if (f.floatValue() >= 110.0f) {
                LogBuffer logBuffer = keyguardClockViewModel.smallClockLogBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardClockViewModel", LogLevel.INFO, new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0(1), null);
                ((LogMessageImpl) logMessageObtain).int1 = 110;
                logBuffer.commit(logMessageObtain);
                return Boolean.TRUE;
            }
        }
        int i = configuration.screenWidthDp;
        float f2 = configuration.fontScale;
        boolean zAccess$isFontAndDisplaySizeBreaking = KeyguardClockViewModel.access$isFontAndDisplaySizeBreaking(this.this$0, clockController, i, f2, z2);
        LogBuffer logBuffer2 = this.this$0.smallClockLogBuffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardClockViewModel", LogLevel.INFO, new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0(2), null);
        ((LogMessageImpl) logMessageObtain2).int1 = i;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
        logMessageImpl.double1 = f2;
        logMessageImpl.bool1 = zAccess$isFontAndDisplaySizeBreaking;
        logMessageImpl.bool2 = !z2;
        logBuffer2.commit(logMessageObtain2);
        return Boolean.valueOf(zAccess$isFontAndDisplaySizeBreaking);
    }
}
