package com.android.systemui.doze;

import android.app.AlarmManager;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.Formatter;
import android.util.Log;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeUi$$ExternalSyntheticLambda1 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ DozeUi f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        DozeUi dozeUi = this.f$0;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - dozeUi.mLastTimeTickElapsed;
        if (jElapsedRealtime > 90000) {
            String shortElapsedTime = Formatter.formatShortElapsedTime(dozeUi.mContext, jElapsedRealtime);
            LogBuffer logBuffer = dozeUi.mDozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.ERROR, new DozeLogger$$ExternalSyntheticLambda0(20), null);
            ((LogMessageImpl) logMessageObtain).str1 = shortElapsedTime;
            logBuffer.commit(logMessageObtain);
            Log.e("DozeMachine", "Missed AOD time tick by " + shortElapsedTime);
        }
        Handler handler = dozeUi.mHandler;
        WakeLock wakeLock = dozeUi.mWakeLock;
        DozeServiceHost dozeServiceHost = dozeUi.mHost;
        Objects.requireNonNull(dozeServiceHost);
        DozeUi$$ExternalSyntheticLambda0 dozeUi$$ExternalSyntheticLambda0 = new DozeUi$$ExternalSyntheticLambda0();
        dozeUi$$ExternalSyntheticLambda0.f$0 = dozeServiceHost;
        VarHandle.storeStoreFence();
        handler.post(wakeLock.wrap(dozeUi$$ExternalSyntheticLambda0));
        dozeUi.mTimeTickScheduled = false;
        dozeUi.scheduleTimeTick();
    }
}
