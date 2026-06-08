package com.android.systemui.media.taptotransfer.receiver;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.temporarydisplay.TemporaryViewLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttReceiverLogger extends TemporaryViewLogger {
    public MediaTttReceiverLogger(LogBuffer logBuffer) {
        super(logBuffer, "MediaTttReceiver");
    }

    public final void logRippleAnimationEnd(int i, String str) {
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttReceiverLogger$$ExternalSyntheticLambda0 mediaTttReceiverLogger$$ExternalSyntheticLambda0 = new MediaTttReceiverLogger$$ExternalSyntheticLambda0(1);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(this.tag, logLevel, mediaTttReceiverLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logRippleAnimationStart(int i, String str) {
        LogLevel logLevel = LogLevel.DEBUG;
        MediaTttReceiverLogger$$ExternalSyntheticLambda0 mediaTttReceiverLogger$$ExternalSyntheticLambda0 = new MediaTttReceiverLogger$$ExternalSyntheticLambda0(0);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(this.tag, logLevel, mediaTttReceiverLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = str;
        logBuffer.commit(logMessageObtain);
    }
}
