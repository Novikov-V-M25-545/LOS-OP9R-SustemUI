package com.android.systemui.media.taptotransfer.receiver;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.taptotransfer.common.MediaTttLoggerUtils$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaTttChipControllerReceiver$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ MediaTttChipControllerReceiver f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = this.f$0;
        MediaTttChipControllerReceiver mediaTttChipControllerReceiver = this.f$1;
        if (str != null) {
            LogBuffer logBuffer = ((MediaTttReceiverLogger) mediaTttChipControllerReceiver.logger).buffer;
            LogMessage logMessageObtain = logBuffer.obtain("MediaTttReceiver", LogLevel.DEBUG, new MediaTttLoggerUtils$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }
}
