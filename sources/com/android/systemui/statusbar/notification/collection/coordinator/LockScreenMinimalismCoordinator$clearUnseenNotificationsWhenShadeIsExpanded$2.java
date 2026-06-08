package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class LockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ LockScreenMinimalismCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lockScreenMinimalismCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2 lockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2 = new LockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2(this.this$0, continuation);
        lockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2.Z$0 = ((Boolean) obj).booleanValue();
        return lockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((LockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = LockScreenMinimalismCoordinator.SHADE_VISIBLE_SEEN_TIMEOUT;
            this.Z$0 = z;
            this.label = 1;
            if (DelayKt.m2668delayVtjQ1oo(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        lockScreenMinimalismCoordinator.isShadeVisible = z;
        LockScreenMinimalismCoordinatorLogger lockScreenMinimalismCoordinatorLogger = lockScreenMinimalismCoordinator.logger;
        if (z) {
            int size = lockScreenMinimalismCoordinator.unseenNotifications.size();
            LogBuffer logBuffer = lockScreenMinimalismCoordinatorLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(5), null);
            ((LogMessageImpl) logMessageObtain).int1 = size;
            logBuffer.commit(logMessageObtain);
            this.this$0.unseenNotifications.clear();
        } else {
            lockScreenMinimalismCoordinatorLogger.buffer.log("LockScreenMinimalismCoordinator", LogLevel.DEBUG, "Shade no longer expanded.", null);
        }
        return Unit.INSTANCE;
    }
}
