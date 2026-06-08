package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.satellite.NtnSignalStrength;
import com.android.systemui.kairos.internal.BuildScopeImpl$coalescingEvents$1$1;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import java.lang.invoke.VarHandle;
import java.time.Duration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 extends TelephonyCallback implements TelephonyCallback.CarrierNetworkListener, TelephonyCallback.CarrierRoamingNtnListener, TelephonyCallback.DataActivityListener, TelephonyCallback.DataConnectionStateListener, TelephonyCallback.DataEnabledListener, TelephonyCallback.DisplayInfoListener, TelephonyCallback.ServiceStateListener, TelephonyCallback.SignalStrengthsListener, TelephonyCallback.EmergencyCallbackModeListener {
    public final /* synthetic */ BuildScopeImpl$coalescingEvents$1$1 $$this$coalescingEvents;
    public final /* synthetic */ MobileInputLogger $logger;
    public final /* synthetic */ MobileConnectionRepositoryKairosImpl this$0;

    public MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1(MobileInputLogger mobileInputLogger, MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1) {
        this.$logger = mobileInputLogger;
        this.this$0 = mobileConnectionRepositoryKairosImpl;
        this.$$this$coalescingEvents = buildScopeImpl$coalescingEvents$1$1;
    }

    public final void onCallbackModeStarted(int i, Duration duration, int i2) {
        BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1 = this.$$this$coalescingEvents;
        CallbackEvent.OnCallBackModeStarted onCallBackModeStarted = new CallbackEvent.OnCallBackModeStarted();
        onCallBackModeStarted.type = i;
        VarHandle.storeStoreFence();
        buildScopeImpl$coalescingEvents$1$1.emit(onCallBackModeStarted);
    }

    public final void onCallbackModeStopped(int i, int i2, int i3) {
        BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1 = this.$$this$coalescingEvents;
        CallbackEvent.OnCallBackModeStopped onCallBackModeStopped = new CallbackEvent.OnCallBackModeStopped();
        onCallBackModeStopped.type = i;
        VarHandle.storeStoreFence();
        buildScopeImpl$coalescingEvents$1$1.emit(onCallBackModeStopped);
    }

    @Override // android.telephony.TelephonyCallback.CarrierNetworkListener
    public final void onCarrierNetworkChange(boolean z) {
        MobileInputLogger mobileInputLogger = this.$logger;
        int i = this.this$0.subId;
        LogBuffer logBuffer = mobileInputLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(17), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCarrierNetworkChange(z));
    }

    public final void onCarrierRoamingNtnModeChanged(boolean z) {
        MobileInputLogger mobileInputLogger = this.$logger;
        int i = this.this$0.subId;
        LogBuffer logBuffer = mobileInputLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCarrierRoamingNtnModeChanged(z));
    }

    public final void onCarrierRoamingNtnSignalStrengthChanged(NtnSignalStrength ntnSignalStrength) {
        this.$logger.logNtnSignalStrengthChanged(ntnSignalStrength, this.this$0.subId);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged(ntnSignalStrength));
    }

    @Override // android.telephony.TelephonyCallback.DataActivityListener
    public final void onDataActivity(int i) {
        MobileInputLogger mobileInputLogger = this.$logger;
        int i2 = this.this$0.subId;
        LogBuffer logBuffer = mobileInputLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i2;
        logMessageImpl.int2 = i;
        logBuffer.commit(logMessageObtain);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDataActivity(i));
    }

    @Override // android.telephony.TelephonyCallback.DataConnectionStateListener
    public final void onDataConnectionStateChanged(int i, int i2) {
        this.$logger.logOnDataConnectionStateChanged(i, i2, this.this$0.subId);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDataConnectionStateChanged(i));
    }

    public final void onDataEnabledChanged(boolean z, int i) {
        MobileInputLogger mobileInputLogger = this.$logger;
        int i2 = this.this$0.subId;
        LogBuffer logBuffer = mobileInputLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i2;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDataEnabledChanged(z));
    }

    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        this.$logger.logOnDisplayInfoChanged(telephonyDisplayInfo, this.this$0.subId);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDisplayInfoChanged(telephonyDisplayInfo));
    }

    @Override // android.telephony.TelephonyCallback.ServiceStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        this.$logger.logOnServiceStateChanged(this.this$0.subId, serviceState);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnServiceStateChanged(serviceState));
    }

    @Override // android.telephony.TelephonyCallback.SignalStrengthsListener
    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
        this.$logger.logOnSignalStrengthsChanged(signalStrength, this.this$0.subId);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnSignalStrengthChanged(signalStrength));
    }

    public final void onCallbackModeRestarted(int i, Duration duration, int i2) {
    }
}
