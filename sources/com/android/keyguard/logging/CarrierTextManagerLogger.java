package com.android.keyguard.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CarrierTextManagerLogger {
    public LogBuffer buffer;
    public String location;

    public final void logUpdateCarrierTextForReason(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        CarrierTextManagerLogger$$ExternalSyntheticLambda2 carrierTextManagerLogger$$ExternalSyntheticLambda2 = new CarrierTextManagerLogger$$ExternalSyntheticLambda2();
        carrierTextManagerLogger$$ExternalSyntheticLambda2.f$0 = i;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", logLevel, carrierTextManagerLogger$$ExternalSyntheticLambda2, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = this.location;
        logBuffer.commit(logMessageObtain);
    }
}
