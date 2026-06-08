package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.os.Trace;
import android.util.Log;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UserBroadcastDispatcher$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ UserBroadcastDispatcher f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        UserBroadcastDispatcher userBroadcastDispatcher = this.f$1;
        BroadcastReceiver broadcastReceiver = (BroadcastReceiver) obj;
        try {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "unregisterReceiver act=" + str + " user=" + userBroadcastDispatcher.userId);
            }
            userBroadcastDispatcher.context.unregisterReceiver(broadcastReceiver);
            Trace.endSection();
            BroadcastDispatcherLogger broadcastDispatcherLogger = userBroadcastDispatcher.logger;
            int i = userBroadcastDispatcher.userId;
            broadcastDispatcherLogger.getClass();
            LogLevel logLevel = LogLevel.INFO;
            BroadcastDispatcherLogger$$ExternalSyntheticLambda0 broadcastDispatcherLogger$$ExternalSyntheticLambda0 = new BroadcastDispatcherLogger$$ExternalSyntheticLambda0(5);
            LogBuffer logBuffer = broadcastDispatcherLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("BroadcastDispatcherLog", logLevel, broadcastDispatcherLogger$$ExternalSyntheticLambda0, null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
        } catch (IllegalArgumentException e) {
            Log.e("UserBroadcastDispatcher", BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(userBroadcastDispatcher.userId, "Trying to unregister unregistered receiver for user ", ", action ", str), new IllegalStateException(e));
        }
        return Unit.INSTANCE;
    }
}
