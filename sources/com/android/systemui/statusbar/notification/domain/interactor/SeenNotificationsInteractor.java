package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SeenNotificationsInteractor {
    public final CoroutineDispatcher bgDispatcher;
    public final StateFlowImpl hasFilteredOutSeenNotifications;
    public final ActiveNotificationListRepository notificationListRepository;
    public final SecureSettings secureSettings;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor$isLockScreenShowOnlyUnseenNotificationsEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07901 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C07901 c07901 = new C07901(2, continuation);
            c07901.L$0 = obj;
            return c07901;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07901) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    public SeenNotificationsInteractor(CoroutineDispatcher coroutineDispatcher, ActiveNotificationListRepository activeNotificationListRepository, SecureSettings secureSettings) {
        this.bgDispatcher = coroutineDispatcher;
        this.notificationListRepository = activeNotificationListRepository;
        this.secureSettings = secureSettings;
        this.hasFilteredOutSeenNotifications = activeNotificationListRepository.hasFilteredOutSeenNotifications;
    }

    public final Flow isLockScreenNotificationMinimalismEnabled() {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(this.secureSettings, -1, "lock_screen_notification_minimalism"), new AnonymousClass1(2, null));
        SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 = new SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1(0);
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.buffer$default(FlowKt.flowOn(FlowKt.distinctUntilChanged(seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1), this.bgDispatcher), -1, 2);
    }

    public final Flow isLockScreenShowOnlyUnseenNotificationsEnabled() {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(this.secureSettings, -1, "lock_screen_show_only_unseen_notifications"), new C07901(2, null));
        SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 = new SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1(1);
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.buffer$default(FlowKt.flowOn(FlowKt.distinctUntilChanged(seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1), this.bgDispatcher), -1, 2);
    }

    public final boolean isTopOngoingNotification(NotificationEntry notificationEntry) {
        return notificationEntry != null && Intrinsics.areEqual(this.notificationListRepository.topOngoingNotificationKey.getValue(), notificationEntry.key);
    }
}
