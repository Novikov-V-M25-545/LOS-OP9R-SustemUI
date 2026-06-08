package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import com.android.settingslib.Utils;
import com.android.settingslib.fuelgauge.Estimate;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.power.EnhancedEstimates;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BatteryControllerImpl extends BroadcastReceiver implements BatteryController, Dumpable {
    public boolean mAodPowerSave;
    public final Handler mBgHandler;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public boolean mCharged;
    public boolean mCharging;
    public final Context mContext;
    public final DemoModeController mDemoModeController;
    public final DumpManager mDumpManager;
    public Estimate mEstimate;
    public final EnhancedEstimates mEstimates;
    public int mLevel;
    public final BatteryControllerLogger mLogger;
    public final Handler mMainHandler;
    public int mPluggedChargingSource;
    public boolean mPluggedIn;
    public final PowerManager mPowerManager;
    public boolean mPowerSave;
    public boolean mWirelessCharging;
    public final ArrayList mChangeCallbacks = new ArrayList();
    public final ArrayList mFetchCallbacks = new ArrayList();
    public boolean mStateUnknown = false;
    public boolean mIsBatteryDefender = false;
    public boolean mIsIncompatibleCharging = false;
    public boolean mTestMode = false;
    boolean mHasReceivedBattery = false;
    public final Object mEstimateLock = new Object();
    public boolean mFetchingEstimate = false;
    public final AtomicReference mPowerSaverStartExpandable = new AtomicReference();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.BatteryControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public int mCurrentLevel;
        public int mIncrement;
        public int mSavedLevel;
        public boolean mSavedPluggedIn;
        public Intent mTestIntent;
        public /* synthetic */ BatteryControllerImpl this$0;
        public /* synthetic */ Context val$context;

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.mCurrentLevel;
            if (i < 0) {
                LogBuffer logBuffer = this.this$0.mLogger.logBuffer;
                logBuffer.commit(logBuffer.obtain("BatteryControllerLog", LogLevel.DEBUG, new BatteryControllerLogger$$ExternalSyntheticLambda1(8), null));
                this.this$0.mTestMode = false;
                this.mTestIntent.putExtra("level", this.mSavedLevel);
                this.mTestIntent.putExtra("plugged", this.mSavedPluggedIn);
                this.mTestIntent.putExtra("testmode", false);
            } else {
                this.mTestIntent.putExtra("level", i);
                this.mTestIntent.putExtra("plugged", this.mIncrement > 0 ? 1 : 0);
                this.mTestIntent.putExtra("testmode", true);
            }
            this.val$context.sendBroadcast(this.mTestIntent);
            BatteryControllerImpl batteryControllerImpl = this.this$0;
            if (batteryControllerImpl.mTestMode) {
                int i2 = this.mCurrentLevel;
                int i3 = this.mIncrement;
                int i4 = i2 + i3;
                this.mCurrentLevel = i4;
                if (i4 == 100) {
                    this.mIncrement = i3 * (-1);
                }
                batteryControllerImpl.mMainHandler.postDelayed(this, 200L);
            }
        }
    }

    public BatteryControllerImpl(Context context, EnhancedEstimates enhancedEstimates, PowerManager powerManager, BroadcastDispatcher broadcastDispatcher, DemoModeController demoModeController, DumpManager dumpManager, BatteryControllerLogger batteryControllerLogger, Handler handler, Handler handler2) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mBgHandler = handler2;
        this.mPowerManager = powerManager;
        this.mEstimates = enhancedEstimates;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mDemoModeController = demoModeController;
        this.mDumpManager = dumpManager;
        this.mLogger = batteryControllerLogger;
        LogBuffer logBuffer = batteryControllerLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BatteryControllerLog", LogLevel.DEBUG, new BatteryControllerLogger$$ExternalSyntheticLambda1(4), null);
        ((LogMessageImpl) logMessageObtain).int1 = System.identityHashCode(this);
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        BatteryController.BatteryStateChangeCallback batteryStateChangeCallback = (BatteryController.BatteryStateChangeCallback) obj;
        synchronized (this.mChangeCallbacks) {
            this.mChangeCallbacks.add(batteryStateChangeCallback);
        }
        if (this.mHasReceivedBattery) {
            batteryStateChangeCallback.onBatteryLevelChanged(this.mLevel, this.mPluggedIn, this.mCharging);
            batteryStateChangeCallback.onPowerSaveChanged(this.mPowerSave);
            batteryStateChangeCallback.onBatteryUnknownStateChanged(this.mStateUnknown);
            batteryStateChangeCallback.onWirelessChargingChanged(this.mWirelessCharging);
            batteryStateChangeCallback.onIsBatteryDefenderChanged(this.mIsBatteryDefender);
            batteryStateChangeCallback.onIsIncompatibleChargingChanged(this.mIsIncompatibleCharging);
        }
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("battery");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        if (this.mDemoModeController.isInDemoMode) {
            String string = bundle.getString("level");
            String string2 = bundle.getString("plugged");
            String string3 = bundle.getString("powersave");
            String string4 = bundle.getString("present");
            String string5 = bundle.getString("defender");
            String string6 = bundle.getString("incompatible");
            if (string != null) {
                this.mLevel = Math.min(Math.max(Integer.parseInt(string), 0), 100);
            }
            if (string2 != null) {
                this.mPluggedIn = Boolean.parseBoolean(string2);
            }
            if (string3 != null) {
                this.mPowerSave = string3.equals("true");
                firePowerSaveChanged();
            }
            if (string4 != null) {
                this.mStateUnknown = !string4.equals("true");
                fireBatteryUnknownStateChanged();
            }
            if (string5 != null) {
                this.mIsBatteryDefender = string5.equals("true");
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(5);
                batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
            }
            if (string6 != null) {
                this.mIsIncompatibleCharging = string6.equals("true");
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda12 = new BatteryControllerImpl$$ExternalSyntheticLambda1(3);
                batteryControllerImpl$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda12);
            }
            fireBatteryLevelChanged();
        }
    }

    public final void dispatchSafeChange(Consumer consumer) {
        ArrayList arrayList;
        synchronized (this.mChangeCallbacks) {
            arrayList = new ArrayList(this.mChangeCallbacks);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            consumer.accept((BatteryController.BatteryStateChangeCallback) arrayList.get(i));
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.println("BatteryController state:");
        printWriterAsIndenting.increaseIndent();
        printWriterAsIndenting.print("mHasReceivedBattery=");
        printWriterAsIndenting.println(this.mHasReceivedBattery);
        printWriterAsIndenting.print("mLevel=");
        printWriterAsIndenting.println(this.mLevel);
        printWriterAsIndenting.print("mPluggedIn=");
        printWriterAsIndenting.println(this.mPluggedIn);
        printWriterAsIndenting.print("mCharging=");
        printWriterAsIndenting.println(this.mCharging);
        printWriterAsIndenting.print("mCharged=");
        printWriterAsIndenting.println(this.mCharged);
        printWriterAsIndenting.print("mIsBatteryDefender=");
        printWriterAsIndenting.println(this.mIsBatteryDefender);
        printWriterAsIndenting.print("mIsIncompatibleCharging=");
        printWriterAsIndenting.println(this.mIsIncompatibleCharging);
        printWriterAsIndenting.print("mPowerSave=");
        printWriterAsIndenting.println(this.mPowerSave);
        printWriterAsIndenting.print("mStateUnknown=");
        printWriterAsIndenting.println(this.mStateUnknown);
        printWriterAsIndenting.println("Callbacks:------------------");
        printWriterAsIndenting.increaseIndent();
        synchronized (this.mChangeCallbacks) {
            try {
                int size = this.mChangeCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((BatteryController.BatteryStateChangeCallback) this.mChangeCallbacks.get(i)).dump(printWriterAsIndenting, strArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriterAsIndenting.decreaseIndent();
        printWriterAsIndenting.println("------------------");
    }

    public final void fireBatteryLevelChanged() {
        BatteryControllerLogger batteryControllerLogger = this.mLogger;
        int i = this.mLevel;
        boolean z = this.mPluggedIn;
        boolean z2 = this.mCharging;
        LogBuffer logBuffer = batteryControllerLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BatteryControllerLog", LogLevel.DEBUG, new BatteryControllerLogger$$ExternalSyntheticLambda1(6), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logBuffer.commit(logMessageObtain);
        BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(4);
        batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
    }

    public final void fireBatteryUnknownStateChanged() {
        BatteryControllerLogger batteryControllerLogger = this.mLogger;
        boolean z = this.mStateUnknown;
        LogBuffer logBuffer = batteryControllerLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BatteryControllerLog", LogLevel.DEBUG, new BatteryControllerLogger$$ExternalSyntheticLambda1(7), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(0);
        batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
    }

    public final void firePowerSaveChanged() {
        BatteryControllerLogger batteryControllerLogger = this.mLogger;
        boolean z = this.mPowerSave;
        LogBuffer logBuffer = batteryControllerLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BatteryControllerLog", LogLevel.DEBUG, new BatteryControllerLogger$$ExternalSyntheticLambda1(5), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(1);
        batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
    }

    public boolean isBatteryDefender() {
        return this.mIsBatteryDefender;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        registerReceiver$1();
        updatePowerSave();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.mBroadcastDispatcher.unregisterReceiver(this);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain = logBuffer.obtain("BatteryControllerLog", logLevel, new BatteryControllerLogger$$ExternalSyntheticLambda1(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = action;
        logBuffer.commit(logMessageObtain);
        if (!action.equals("android.intent.action.BATTERY_CHANGED")) {
            if (action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
                updatePowerSave();
                return;
            }
            if (action.equals("android.hardware.usb.action.USB_PORT_COMPLIANCE_CHANGED")) {
                boolean zContainsIncompatibleChargers = Utils.containsIncompatibleChargers(this.mContext, "BatteryController");
                if (zContainsIncompatibleChargers != this.mIsIncompatibleCharging) {
                    this.mIsIncompatibleCharging = zContainsIncompatibleChargers;
                    BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(3);
                    batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
                    return;
                }
                return;
            }
            if (action.equals("com.android.systemui.BATTERY_LEVEL_TEST")) {
                LogBuffer logBuffer2 = this.mLogger.logBuffer;
                logBuffer2.commit(logBuffer2.obtain("BatteryControllerLog", logLevel, new BatteryControllerLogger$$ExternalSyntheticLambda1(2), null));
                this.mTestMode = true;
                Handler handler = this.mMainHandler;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                anonymousClass1.val$context = context;
                anonymousClass1.mCurrentLevel = 0;
                anonymousClass1.mIncrement = 1;
                anonymousClass1.mSavedLevel = this.mLevel;
                anonymousClass1.mSavedPluggedIn = this.mPluggedIn;
                anonymousClass1.mTestIntent = new Intent("android.intent.action.BATTERY_CHANGED");
                VarHandle.storeStoreFence();
                handler.post(anonymousClass1);
                return;
            }
            return;
        }
        BatteryControllerLogger batteryControllerLogger = this.mLogger;
        LogBuffer logBuffer3 = batteryControllerLogger.logBuffer;
        BatteryControllerLogger$$ExternalSyntheticLambda0 batteryControllerLogger$$ExternalSyntheticLambda0 = new BatteryControllerLogger$$ExternalSyntheticLambda0();
        batteryControllerLogger$$ExternalSyntheticLambda0.f$0 = batteryControllerLogger;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain2 = logBuffer3.obtain("BatteryControllerLog", logLevel, batteryControllerLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
        logMessageImpl.int1 = intent.getIntExtra("level", -11);
        logMessageImpl.int2 = intent.getIntExtra("scale", -11);
        logBuffer3.commit(logMessageObtain2);
        if (this.mTestMode && !intent.getBooleanExtra("testmode", false)) {
            LogBuffer logBuffer4 = this.mLogger.logBuffer;
            logBuffer4.commit(logBuffer4.obtain("BatteryControllerLog", logLevel, new BatteryControllerLogger$$ExternalSyntheticLambda1(1), null));
            return;
        }
        this.mHasReceivedBattery = true;
        this.mLevel = (int) ((intent.getIntExtra("level", 0) * 100.0f) / intent.getIntExtra("scale", 100));
        int i = this.mPluggedChargingSource;
        int intExtra = intent.getIntExtra("plugged", 0);
        this.mPluggedChargingSource = intExtra;
        this.mPluggedIn = intExtra != 0;
        int intExtra2 = intent.getIntExtra("status", 1);
        boolean z = intExtra2 == 5;
        this.mCharged = z;
        boolean z2 = z || intExtra2 == 2;
        this.mCharging = z2;
        if (this.mWirelessCharging != (z2 && intent.getIntExtra("plugged", 0) == 4)) {
            this.mWirelessCharging = !this.mWirelessCharging;
            synchronized (this.mChangeCallbacks) {
                ArrayList arrayList = this.mChangeCallbacks;
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda12 = new BatteryControllerImpl$$ExternalSyntheticLambda1(2);
                batteryControllerImpl$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                arrayList.forEach(batteryControllerImpl$$ExternalSyntheticLambda12);
            }
        }
        boolean z3 = !intent.getBooleanExtra("present", true);
        if (z3 != this.mStateUnknown) {
            this.mStateUnknown = z3;
            fireBatteryUnknownStateChanged();
        }
        boolean z4 = intent.getIntExtra("android.os.extra.CHARGING_STATUS", 1) == 4;
        if (z4 != this.mIsBatteryDefender) {
            this.mIsBatteryDefender = z4;
            BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda13 = new BatteryControllerImpl$$ExternalSyntheticLambda1(5);
            batteryControllerImpl$$ExternalSyntheticLambda13.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda13);
        }
        if (this.mPluggedChargingSource != i) {
            updatePowerSave();
        }
        fireBatteryLevelChanged();
    }

    public final void registerReceiver$1() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        intentFilter.addAction("com.android.systemui.BATTERY_LEVEL_TEST");
        intentFilter.addAction("android.hardware.usb.action.USB_PORT_COMPLIANCE_CHANGED");
        this.mBroadcastDispatcher.registerReceiver(this, intentFilter);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        BatteryController.BatteryStateChangeCallback batteryStateChangeCallback = (BatteryController.BatteryStateChangeCallback) obj;
        synchronized (this.mChangeCallbacks) {
            this.mChangeCallbacks.remove(batteryStateChangeCallback);
        }
    }

    public final void updatePowerSave() {
        boolean zIsPowerSaveMode = this.mPowerManager.isPowerSaveMode();
        if (zIsPowerSaveMode == this.mPowerSave) {
            return;
        }
        this.mPowerSave = zIsPowerSaveMode;
        this.mAodPowerSave = this.mPowerManager.getPowerSaveState(14).batterySaverEnabled;
        firePowerSaveChanged();
    }
}
