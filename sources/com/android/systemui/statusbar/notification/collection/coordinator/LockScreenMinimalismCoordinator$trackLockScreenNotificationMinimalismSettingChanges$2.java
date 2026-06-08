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
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ LockScreenMinimalismCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lockScreenMinimalismCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2 lockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2 = new LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2(this.this$0, continuation);
        lockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2.Z$0 = ((Boolean) obj).booleanValue();
        return lockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        if (z != lockScreenMinimalismCoordinator.minimalismEnabled) {
            lockScreenMinimalismCoordinator.minimalismEnabled = z;
            lockScreenMinimalismCoordinator.unseenNotifications.clear();
            invalidateList("unseen setting changed");
        }
        LogBuffer logBuffer = this.this$0.logger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(4), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        if (z) {
            LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator2 = this.this$0;
            this.Z$0 = z;
            this.label = 1;
            lockScreenMinimalismCoordinator2.getClass();
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new LockScreenMinimalismCoordinator$trackSeenNotifications$2(lockScreenMinimalismCoordinator2, null));
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            if (objCoroutineScope == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
