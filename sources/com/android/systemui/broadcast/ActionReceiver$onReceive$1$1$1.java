package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActionReceiver$onReceive$1$1$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ int $id;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ ReceiverData $it;
    public /* synthetic */ ActionReceiver this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.receiver.setPendingResult(this.this$0.getPendingResult());
        this.$it.receiver.onReceive(this.$context, this.$intent);
        ActionReceiver actionReceiver = this.this$0;
        BroadcastDispatcherLogger broadcastDispatcherLogger = actionReceiver.logger;
        int i = this.$id;
        String str = actionReceiver.action;
        BroadcastReceiver broadcastReceiver = this.$it.receiver;
        broadcastDispatcherLogger.getClass();
        String string = broadcastReceiver.toString();
        LogLevel logLevel = LogLevel.DEBUG;
        BroadcastDispatcherLogger$$ExternalSyntheticLambda0 broadcastDispatcherLogger$$ExternalSyntheticLambda0 = new BroadcastDispatcherLogger$$ExternalSyntheticLambda0(6);
        LogBuffer logBuffer = broadcastDispatcherLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("BroadcastDispatcherLog", logLevel, broadcastDispatcherLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = string;
        logBuffer.commit(logMessageObtain);
    }
}
