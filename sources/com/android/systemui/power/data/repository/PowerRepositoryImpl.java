package com.android.systemui.power.data.repository;

import android.content.Context;
import android.os.PowerManager;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.keyguard.UserActivityNotifier;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.power.shared.model.DozeScreenStateModel;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PowerRepositoryImpl {
    public final MutableStateFlow _screenPowerState;
    public final MutableStateFlow _wakefulness;
    public final Context applicationContext;
    public final StateFlowImpl dozeScreenState = StateFlowKt.MutableStateFlow(DozeScreenStateModel.UNKNOWN);
    public final ReadonlyStateFlow isInteractive;
    public final PowerManager manager;
    public final ReadonlyStateFlow screenPowerState;
    public final SystemClock systemClock;
    public final UserActivityNotifier userActivityNotifier;
    public final ReadonlyStateFlow wakefulness;

    public PowerRepositoryImpl(PowerManager powerManager, Context context, CoroutineScope coroutineScope, SystemClock systemClock, BroadcastDispatcher broadcastDispatcher, UserActivityNotifier userActivityNotifier) {
        this.manager = powerManager;
        this.applicationContext = context;
        this.systemClock = systemClock;
        this.userActivityNotifier = userActivityNotifier;
        this.isInteractive = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new PowerRepositoryImpl$isInteractive$1(broadcastDispatcher, this, null)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
        WakefulnessState wakefulnessState = WakefulnessState.AWAKE;
        WakeSleepReason wakeSleepReason = WakeSleepReason.OTHER;
        MutableStateFlow mutableStateFlowTraceAs = FlowExtKt.traceAs((MutableStateFlow) StateFlowKt.MutableStateFlow(new WakefulnessModel(wakefulnessState, wakeSleepReason, wakeSleepReason, false)), "wakefulness");
        this._wakefulness = mutableStateFlowTraceAs;
        this.wakefulness = new ReadonlyStateFlow(mutableStateFlowTraceAs);
        MutableStateFlow mutableStateFlowTraceAs2 = FlowExtKt.traceAs((MutableStateFlow) StateFlowKt.MutableStateFlow(ScreenPowerState.SCREEN_OFF), "screenPowerState");
        this._screenPowerState = mutableStateFlowTraceAs2;
        this.screenPowerState = new ReadonlyStateFlow(mutableStateFlowTraceAs2);
    }

    public static void updateWakefulness$default(PowerRepositoryImpl powerRepositoryImpl, WakefulnessState wakefulnessState, WakeSleepReason wakeSleepReason, WakeSleepReason wakeSleepReason2, boolean z, int i) {
        if ((i & 1) != 0) {
            wakefulnessState = ((WakefulnessModel) powerRepositoryImpl.wakefulness.$$delegate_0.getValue()).internalWakefulnessState;
        }
        if ((i & 2) != 0) {
            wakeSleepReason = ((WakefulnessModel) powerRepositoryImpl.wakefulness.$$delegate_0.getValue()).lastWakeReason;
        }
        if ((i & 4) != 0) {
            wakeSleepReason2 = ((WakefulnessModel) powerRepositoryImpl.wakefulness.$$delegate_0.getValue()).lastSleepReason;
        }
        if ((i & 8) != 0) {
            z = ((WakefulnessModel) powerRepositoryImpl.wakefulness.$$delegate_0.getValue()).powerButtonLaunchGestureTriggered;
        }
        powerRepositoryImpl._wakefulness.setValue(new WakefulnessModel(wakefulnessState, wakeSleepReason, wakeSleepReason2, z));
    }

    public final void wakeUp(int i, String str) {
        PowerManager powerManager = this.manager;
        ((SystemClockImpl) this.systemClock).getClass();
        powerManager.wakeUp(android.os.SystemClock.uptimeMillis(), i, AbstractResolvableFuture$$ExternalSyntheticOutline0.m(this.applicationContext.getPackageName(), ":", str));
    }
}
