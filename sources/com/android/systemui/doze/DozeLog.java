package com.android.systemui.doze;

import android.util.TimeUtils;
import android.view.Display;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dumpable;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeLog implements Dumpable {
    public final SummaryStats mEmergencyCallStats;
    public final KeyguardUpdateMonitorCallback mKeyguardCallback;
    public final DozeLogger mLogger;
    public final SummaryStats mNotificationPulseStats;
    public final SummaryStats mPickupPulseNearVibrationStats;
    public final SummaryStats mPickupPulseNotNearVibrationStats;
    public final SummaryStats[][] mProxStats;
    public boolean mPulsing;
    public final SummaryStats mScreenOnNotPulsingStats;
    public final SummaryStats mScreenOnPulsingStats;
    public final long mSince;

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeLog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ DozeLog this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onEmergencyCallAction() {
            DozeLog dozeLog = this.this$0;
            LogBuffer logBuffer = dozeLog.mLogger.buffer;
            logBuffer.commit(logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(16), null));
            dozeLog.mEmergencyCallStats.mCount++;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFinishedGoingToSleep(int i) {
            LogBuffer logBuffer = this.this$0.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(12), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardBouncerFullyShowingChanged(boolean z) {
            LogBuffer logBuffer = this.this$0.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(14), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            DozeLog dozeLog = this.this$0;
            LogBuffer logBuffer = dozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(8), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            if (z) {
                return;
            }
            dozeLog.mPulsing = false;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedWakingUp() {
            DozeLog dozeLog = this.this$0;
            DozeLogger dozeLogger = dozeLog.mLogger;
            boolean z = dozeLog.mPulsing;
            LogBuffer logBuffer = dozeLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(6), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            (dozeLog.mPulsing ? dozeLog.mScreenOnPulsingStats : dozeLog.mScreenOnNotPulsingStats).mCount++;
            dozeLog.mPulsing = false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SummaryStats {
        public int mCount;

        public SummaryStats() {
        }

        public final void dump(String str, PrintWriter printWriter) {
            if (this.mCount == 0) {
                return;
            }
            printWriter.print("    ");
            printWriter.print(str);
            printWriter.print(": n=");
            printWriter.print(this.mCount);
            printWriter.print(" (");
            printWriter.print((((double) this.mCount) / (System.currentTimeMillis() - DozeLog.this.mSince)) * 1000.0d * 60.0d * 60.0d);
            printWriter.print("/hr)");
            printWriter.println();
        }
    }

    public DozeLog(KeyguardUpdateMonitor keyguardUpdateMonitor, DumpManager dumpManager, DozeLogger dozeLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardCallback = anonymousClass1;
        this.mLogger = dozeLogger;
        this.mSince = System.currentTimeMillis();
        this.mPickupPulseNearVibrationStats = new SummaryStats();
        this.mPickupPulseNotNearVibrationStats = new SummaryStats();
        this.mNotificationPulseStats = new SummaryStats();
        this.mScreenOnPulsingStats = new SummaryStats();
        this.mScreenOnNotPulsingStats = new SummaryStats();
        this.mEmergencyCallStats = new SummaryStats();
        this.mProxStats = (SummaryStats[][]) Array.newInstance((Class<?>) SummaryStats.class, 16, 2);
        for (int i = 0; i < 16; i++) {
            SummaryStats[][] summaryStatsArr = this.mProxStats;
            summaryStatsArr[i][0] = new SummaryStats();
            summaryStatsArr[i][1] = new SummaryStats();
        }
        if (keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.registerCallback(this.mKeyguardCallback);
        }
        dumpManager.registerDumpable("DumpStats", this);
    }

    public static String reasonToString(int i) {
        switch (i) {
            case 0:
                return "intent";
            case 1:
                return "notification";
            case 2:
                return "sigmotion";
            case 3:
                return "pickup";
            case 4:
                return "doubletap";
            case 5:
                return "longpress";
            case 6:
                return "docking";
            case 7:
                return "presence-wakeup";
            case 8:
                return "reach-wakelockscreen";
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return "tap";
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "udfps";
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "quickPickup";
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "fingerprint-triggered";
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return "fingerprint-pulse-auth-ui";
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "fingerprint-pulse-full-ui";
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return "minmode";
            default:
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "invalid reason: "));
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        synchronized (DozeLog.class) {
            try {
                printWriter.print("  Doze summary stats (for ");
                TimeUtils.formatDuration(System.currentTimeMillis() - this.mSince, printWriter);
                printWriter.println("):");
                this.mPickupPulseNearVibrationStats.dump("Pickup pulse (near vibration)", printWriter);
                this.mPickupPulseNotNearVibrationStats.dump("Pickup pulse (not near vibration)", printWriter);
                this.mNotificationPulseStats.dump("Notification pulse", printWriter);
                this.mScreenOnPulsingStats.dump("Screen on (pulsing)", printWriter);
                this.mScreenOnNotPulsingStats.dump("Screen on (not pulsing)", printWriter);
                this.mEmergencyCallStats.dump("Emergency call", printWriter);
                for (int i = 0; i < 16; i++) {
                    String strReasonToString = reasonToString(i);
                    this.mProxStats[i][0].dump("Proximity near (" + strReasonToString + ")", printWriter);
                    this.mProxStats[i][1].dump("Proximity far (" + strReasonToString + ")", printWriter);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void traceAlwaysOnSuppressed(DozeMachine.State state, String str) {
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda3(6), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = state.name();
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void traceDisplayState(int i, boolean z) {
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = Display.stateToString(i);
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }

    public final void tracePulseDropped(DozeMachine.State state, String str) {
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(24), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = state != null ? state.name() : null;
        logBuffer.commit(logMessageObtain);
    }

    public final void tracePulseEvent(int i, String str, boolean z) {
        String strReasonToString = reasonToString(i);
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda3(3), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logMessageImpl.str2 = strReasonToString;
        logBuffer.commit(logMessageObtain);
    }

    public final void traceSensorEventDropped(int i, String str) {
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(15), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void tracePulseDropped(String str) {
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(7), null);
        ((LogMessageImpl) logMessageObtain).str1 = str;
        logBuffer.commit(logMessageObtain);
    }
}
