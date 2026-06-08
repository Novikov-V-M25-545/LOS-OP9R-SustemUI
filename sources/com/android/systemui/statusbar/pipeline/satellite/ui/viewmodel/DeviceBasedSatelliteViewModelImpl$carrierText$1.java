package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import android.content.Context;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DeviceBasedSatelliteViewModelImpl$carrierText$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Context $context;
    final /* synthetic */ LogBuffer $logBuffer;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteViewModelImpl$carrierText$1(LogBuffer logBuffer, Context context, Continuation continuation) {
        super(3, continuation);
        this.$logBuffer = logBuffer;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DeviceBasedSatelliteViewModelImpl$carrierText$1 deviceBasedSatelliteViewModelImpl$carrierText$1 = new DeviceBasedSatelliteViewModelImpl$carrierText$1(this.$logBuffer, this.$context, (Continuation) obj3);
        deviceBasedSatelliteViewModelImpl$carrierText$1.Z$0 = zBooleanValue;
        deviceBasedSatelliteViewModelImpl$carrierText$1.L$0 = (SatelliteConnectionState) obj2;
        return deviceBasedSatelliteViewModelImpl$carrierText$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        SatelliteConnectionState satelliteConnectionState = (SatelliteConnectionState) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.$logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("DeviceBasedSatelliteViewModel", LogLevel.INFO, new DeviceBasedSatelliteViewModelImpl$carrierText$1$$ExternalSyntheticLambda0(), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        ((LogMessageImpl) logMessageObtain).str1 = satelliteConnectionState.name();
        logBuffer.commit(logMessageObtain);
        if (!z) {
            return null;
        }
        int iOrdinal = satelliteConnectionState.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return this.$context.getString(R.string.satellite_emergency_only_carrier_text);
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return this.$context.getString(R.string.satellite_connected_carrier_text);
        }
        throw new NoWhenBranchMatchedException();
    }
}
