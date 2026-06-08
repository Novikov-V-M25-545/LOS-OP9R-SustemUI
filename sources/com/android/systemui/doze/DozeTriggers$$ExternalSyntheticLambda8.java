package com.android.systemui.doze;

import android.os.SystemClock;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda8 implements Consumer {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Consumer f$3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeTriggers dozeTriggers = this.f$0;
        long j = this.f$1;
        int i = this.f$2;
        Consumer consumer = this.f$3;
        Boolean bool = (Boolean) obj;
        long jUptimeMillis = SystemClock.uptimeMillis();
        DozeLog dozeLog = dozeTriggers.mDozeLog;
        boolean z = (bool == null || !bool.booleanValue()) ? 0 : 1;
        long j2 = jUptimeMillis - j;
        LogBuffer logBuffer = dozeLog.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda0(21), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.long1 = j2;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        dozeLog.mProxStats[i][!z].mCount++;
        consumer.accept(bool);
        dozeTriggers.mWakeLock.release("DozeTriggers");
    }
}
