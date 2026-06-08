package com.android.systemui.media.controls.ui.controller;

import android.view.ViewGroup;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardMediaControllerLogger {
    public LogBuffer logBuffer;

    public final void logActiveMediaContainer(ViewGroup viewGroup, String str) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardMediaControllerLog", LogLevel.DEBUG, new KeyguardMediaControllerLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = String.valueOf(viewGroup);
        logBuffer.commit(logMessageObtain);
    }
}
