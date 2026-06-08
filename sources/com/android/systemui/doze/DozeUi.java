package com.android.systemui.doze;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.wakelock.WakeLock;
import java.util.Calendar;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeUi implements DozeMachine.Part {
    public DelayableExecutor mBgExecutor;
    public boolean mCanAnimateTransition;
    public AnonymousClass1 mCancelTimeTickerRunnable;
    public Context mContext;
    public DozeLog mDozeLog;
    public DozeParameters mDozeParameters;
    public Handler mHandler;
    public DozeServiceHost mHost;
    public volatile long mLastTimeTickElapsed;
    public DozeMachine mMachine;
    public volatile boolean mTimeTickScheduled;
    public AlarmTimeout mTimeTicker;
    public WakeLock mWakeLock;

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeUi$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DozeUi this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DozeUi dozeUi = this.this$0;
            DozeLog dozeLog = dozeUi.mDozeLog;
            boolean z = dozeUi.mTimeTickScheduled;
            LogBuffer logBuffer = dozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(18), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = false;
            logMessageImpl.bool2 = z;
            logBuffer.commit(logMessageObtain);
            if (this.this$0.mTimeTickScheduled) {
                return;
            }
            this.this$0.mTimeTicker.cancel();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeUi$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 {
        public /* synthetic */ DozeUi this$0;
        public /* synthetic */ int val$reason;
    }

    public final void scheduleTimeTick() {
        if (this.mTimeTickScheduled) {
            return;
        }
        this.mTimeTickScheduled = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.add(12, 1);
        long timeInMillis = calendar.getTimeInMillis() - jCurrentTimeMillis;
        if (this.mTimeTicker.schedule(2, timeInMillis)) {
            LogBuffer logBuffer = this.mDozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda0(17), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.long1 = jCurrentTimeMillis;
            logMessageImpl.long2 = timeInMillis + jCurrentTimeMillis;
            logBuffer.commit(logMessageObtain);
        }
        this.mLastTimeTickElapsed = SystemClock.elapsedRealtime();
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    @Override // com.android.systemui.doze.DozeMachine.Part
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r13, com.android.systemui.doze.DozeMachine.State r14) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeUi.transitionTo(com.android.systemui.doze.DozeMachine$State, com.android.systemui.doze.DozeMachine$State):void");
    }
}
