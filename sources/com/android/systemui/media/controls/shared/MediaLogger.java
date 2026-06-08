package com.android.systemui.media.controls.shared;

import com.android.internal.logging.InstanceId;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaLogger {
    public final LogBuffer buffer;

    public MediaLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logMediaLoaded(InstanceId instanceId, boolean z, String str) {
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLogger$$ExternalSyntheticLambda0 mediaLogger$$ExternalSyntheticLambda0 = new MediaLogger$$ExternalSyntheticLambda0(1);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaLog", logLevel, mediaLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = instanceId.toString();
        logMessageImpl.bool1 = z;
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logMediaRemoved(InstanceId instanceId, String str) {
        LogLevel logLevel = LogLevel.DEBUG;
        MediaLogger$$ExternalSyntheticLambda0 mediaLogger$$ExternalSyntheticLambda0 = new MediaLogger$$ExternalSyntheticLambda0(0);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaLog", logLevel, mediaLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = instanceId.toString();
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
    }
}
