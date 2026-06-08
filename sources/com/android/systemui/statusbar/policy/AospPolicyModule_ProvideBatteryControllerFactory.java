package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.PowerManager;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.power.EnhancedEstimates;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AospPolicyModule_ProvideBatteryControllerFactory implements Provider {
    public static BatteryControllerImpl provideBatteryController(Context context, EnhancedEstimates enhancedEstimates, PowerManager powerManager, BroadcastDispatcher broadcastDispatcher, DemoModeController demoModeController, DumpManager dumpManager, BatteryControllerLogger batteryControllerLogger, Handler handler, Handler handler2) {
        Intent intentRegisterReceiver;
        BatteryControllerImpl batteryControllerImpl = new BatteryControllerImpl(context, enhancedEstimates, powerManager, broadcastDispatcher, demoModeController, dumpManager, batteryControllerLogger, handler, handler2);
        BatteryControllerLogger batteryControllerLogger2 = batteryControllerImpl.mLogger;
        boolean z = batteryControllerImpl.mHasReceivedBattery;
        LogBuffer logBuffer = batteryControllerLogger2.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BatteryControllerLog", LogLevel.DEBUG, new BatteryControllerLogger$$ExternalSyntheticLambda1(3), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = System.identityHashCode(batteryControllerImpl);
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        batteryControllerImpl.registerReceiver$1();
        if (!batteryControllerImpl.mHasReceivedBattery && (intentRegisterReceiver = batteryControllerImpl.mContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null && !batteryControllerImpl.mHasReceivedBattery) {
            batteryControllerImpl.onReceive(batteryControllerImpl.mContext, intentRegisterReceiver);
        }
        batteryControllerImpl.mDemoModeController.addCallback((DemoMode) batteryControllerImpl);
        batteryControllerImpl.mDumpManager.registerDumpable("BatteryController", batteryControllerImpl);
        batteryControllerImpl.updatePowerSave();
        if (batteryControllerImpl.mFetchingEstimate) {
            return batteryControllerImpl;
        }
        batteryControllerImpl.mFetchingEstimate = true;
        Handler handler3 = batteryControllerImpl.mBgHandler;
        BatteryControllerImpl$$ExternalSyntheticLambda0 batteryControllerImpl$$ExternalSyntheticLambda0 = new BatteryControllerImpl$$ExternalSyntheticLambda0(0);
        batteryControllerImpl$$ExternalSyntheticLambda0.f$0 = batteryControllerImpl;
        VarHandle.storeStoreFence();
        handler3.post(batteryControllerImpl$$ExternalSyntheticLambda0);
        return batteryControllerImpl;
    }
}
