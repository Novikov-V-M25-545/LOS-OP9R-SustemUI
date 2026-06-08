package com.android.systemui.statusbar.notification.collection.coordinator;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Set $notificationsSeenWhileLocked;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Set set, Continuation continuation) {
        super(2, continuation);
        this.this$0 = originalUnseenKeyguardCoordinator;
        this.$notificationsSeenWhileLocked = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2 originalUnseenKeyguardCoordinator$trackSeenNotifications$2 = new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2(this.this$0, this.$notificationsSeenWhileLocked, continuation);
        originalUnseenKeyguardCoordinator$trackSeenNotifications$2.Z$0 = ((Boolean) obj).booleanValue();
        return originalUnseenKeyguardCoordinator$trackSeenNotifications$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            boolean r0 = r10.Z$0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r10.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L20
            if (r2 == r4) goto L1c
            if (r2 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r11)
            return r5
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            kotlin.ResultKt.throwOnFailure(r11)
            return r5
        L20:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 0
            if (r0 == 0) goto L43
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r2 = r10.this$0
            java.util.Set r3 = r10.$notificationsSeenWhileLocked
            r10.Z$0 = r0
            r10.label = r4
            int r0 = com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator.$r8$clinit
            r2.getClass()
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileLocked$2 r0 = new com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileLocked$2
            r0.<init>(r2, r3, r11)
            java.lang.Object r10 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r10, r0)
            if (r10 != r1) goto L3f
            goto L40
        L3f:
            r10 = r5
        L40:
            if (r10 != r1) goto Laa
            goto La9
        L43:
            java.util.Set r2 = r10.$notificationsSeenWhileLocked
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L88
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r2 = r10.this$0
            java.util.Set r2 = r2.unseenNotifications
            java.util.Set r4 = r10.$notificationsSeenWhileLocked
            java.util.Collection r4 = (java.util.Collection) r4
            r2.removeAll(r4)
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r2 = r10.this$0
            com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinatorLogger r2 = r2.logger
            java.util.Set r4 = r10.$notificationsSeenWhileLocked
            int r4 = r4.size()
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r6 = r10.this$0
            java.util.Set r6 = r6.unseenNotifications
            int r6 = r6.size()
            com.android.systemui.log.LogBuffer r2 = r2.buffer
            com.android.systemui.log.core.LogLevel r7 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 r8 = new com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinatorLogger$$ExternalSyntheticLambda0
            r8.<init>(r3)
            java.lang.String r9 = "KeyguardCoordinator"
            com.android.systemui.log.core.LogMessage r7 = r2.obtain(r9, r7, r8, r11)
            r8 = r7
            com.android.systemui.log.LogMessageImpl r8 = (com.android.systemui.log.LogMessageImpl) r8
            r8.int1 = r4
            r8.int2 = r6
            r2.commit(r7)
            java.util.Set r2 = r10.$notificationsSeenWhileLocked
            r2.clear()
        L88:
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r2 = r10.this$0
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$unseenNotifFilter$1 r2 = r2.unseenNotifFilter
            java.lang.String r4 = "keyguard no longer showing"
            r2.invalidateList(r4)
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r2 = r10.this$0
            r10.Z$0 = r0
            r10.label = r3
            r2.getClass()
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2 r0 = new com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2
            r0.<init>(r2, r11)
            java.lang.Object r10 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r10, r0)
            if (r10 != r1) goto La6
            goto La7
        La6:
            r10 = r5
        La7:
            if (r10 != r1) goto Laa
        La9:
            return r1
        Laa:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
