package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4 implements FlowCollector {
    public /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Pair pair = (Pair) obj;
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        NotificationEntry notificationEntry = (NotificationEntry) pair.component1();
        if (((Boolean) pair.component2()).booleanValue()) {
            KeyguardCoordinatorLogger keyguardCoordinatorLogger = originalUnseenKeyguardCoordinator.logger;
            String str = notificationEntry.key;
            LogBuffer logBuffer = keyguardCoordinatorLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardCoordinator", LogLevel.DEBUG, new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(12), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
            originalUnseenKeyguardCoordinator.unseenNotifications.remove(notificationEntry);
        }
        return Unit.INSTANCE;
    }
}
