package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3 extends SuspendLambda implements Function2 {
    int I$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LockScreenMinimalismCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lockScreenMinimalismCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3 lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3 = new LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3(this.this$0, continuation);
        lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3.L$0 = obj;
        return lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r2 = 0;
            r2 = 0;
            if (str == null) {
                LogBuffer logBuffer = this.this$0.logger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(3), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = null;
                logMessageImpl.bool1 = false;
                logBuffer.commit(logMessageObtain);
            } else {
                Set set = this.this$0.unseenNotifications;
                if (set == null || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((NotificationEntry) it.next()).key, str)) {
                            r2 = 1;
                            break;
                        }
                    }
                }
                LogBuffer logBuffer2 = this.this$0.logger.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(3), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.str1 = str;
                logMessageImpl2.bool1 = r2;
                logBuffer2.commit(logMessageObtain2);
                if (r2 != 0) {
                    long j = LockScreenMinimalismCoordinator.HEADS_UP_SEEN_TIMEOUT;
                    this.L$0 = str;
                    this.I$0 = r2;
                    this.label = 1;
                    if (DelayKt.m2668delayVtjQ1oo(j, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Set set2 = this.this$0.unseenNotifications;
        LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1 lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1 = new LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1();
        lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1.$key = str;
        VarHandle.storeStoreFence();
        boolean zRemoveIf = set2.removeIf(lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1);
        LogBuffer logBuffer3 = this.this$0.logger.buffer;
        LogMessage logMessageObtain3 = logBuffer3.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
        logMessageImpl3.str1 = str;
        logMessageImpl3.bool1 = zRemoveIf;
        logBuffer3.commit(logMessageObtain3);
        return Unit.INSTANCE;
    }
}
