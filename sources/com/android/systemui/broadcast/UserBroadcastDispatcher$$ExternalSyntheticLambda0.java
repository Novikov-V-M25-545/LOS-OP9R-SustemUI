package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Trace;
import android.os.UserHandle;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UserBroadcastDispatcher$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ UserBroadcastDispatcher f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        UserBroadcastDispatcher userBroadcastDispatcher = this.f$1;
        int i = userBroadcastDispatcher.userId;
        String str2 = this.f$2;
        int i2 = this.f$3;
        BroadcastReceiver broadcastReceiver = (BroadcastReceiver) obj;
        IntentFilter intentFilter = (IntentFilter) obj2;
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(i, "registerReceiver act=", str, " user="));
        }
        userBroadcastDispatcher.context.registerReceiverAsUser(broadcastReceiver, UserHandle.of(i), intentFilter, str2, userBroadcastDispatcher.workerHandler, i2);
        Trace.endSection();
        BroadcastDispatcherLogger broadcastDispatcherLogger = userBroadcastDispatcher.logger;
        String strJoinToString$default = SequencesKt.joinToString$default(SequencesKt.asSequence(intentFilter.actionsIterator()), ",", "Actions(", 56);
        String strJoinToString$default2 = intentFilter.countCategories() != 0 ? SequencesKt.joinToString$default(SequencesKt.asSequence(intentFilter.categoriesIterator()), ",", "Categories(", 56) : "";
        LogLevel logLevel = LogLevel.INFO;
        BroadcastDispatcherLogger$$ExternalSyntheticLambda0 broadcastDispatcherLogger$$ExternalSyntheticLambda0 = new BroadcastDispatcherLogger$$ExternalSyntheticLambda0(4);
        LogBuffer logBuffer = broadcastDispatcherLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("BroadcastDispatcherLog", logLevel, broadcastDispatcherLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        if (!strJoinToString$default2.equals("")) {
            strJoinToString$default = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(strJoinToString$default, "\n", strJoinToString$default2);
        }
        logMessageImpl.str1 = strJoinToString$default;
        StringBuilder sb = new StringBuilder("");
        if ((i2 & 1) != 0) {
            sb.append("instant_apps,");
        }
        if ((i2 & 4) != 0) {
            sb.append("not_exported,");
        }
        if ((i2 & 2) != 0) {
            sb.append("exported");
        }
        if (sb.length() == 0) {
            sb.append(i2);
        }
        logMessageImpl.str2 = sb.toString();
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
