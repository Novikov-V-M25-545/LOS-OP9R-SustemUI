package com.android.keyguard;

import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ KeyguardUpdateMonitor f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(14), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        keyguardUpdateMonitor.mLockPatternUtils.reportSuccessfulBiometricUnlock(z, i);
    }
}
