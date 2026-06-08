package com.android.settingslib.notification.data.repository;

import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.service.notification.Condition;
import android.service.notification.ZenModeConfig;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.settingslib.notification.modes.ZenModesBackend;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZenModeRepositoryImpl {
    public CoroutineScope applicationScope;
    public ZenModesBackend backend;
    public CoroutineContext backgroundCoroutineContext;
    public Handler backgroundHandler;
    public Lazy consolidatedNotificationPolicy$delegate;
    public ContentResolver contentResolver;
    public Context context;
    public Lazy globalZenMode$delegate;
    public ReadonlyStateFlow modes;
    public Lazy notificationBroadcasts$delegate;
    public NotificationManager notificationManager;

    /* JADX INFO: renamed from: com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl$flowFromBroadcast$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $mapper;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$mapper = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.$mapper);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object objInvoke = this.$mapper.invoke(null);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(objInvoke, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void activateMode(ZenMode zenMode, Duration duration) {
        ZenModesBackend zenModesBackend = this.backend;
        zenModesBackend.getClass();
        if (zenMode.isManualDnd()) {
            zenModesBackend.mNotificationManager.setZenMode(1, duration != null ? ZenModeConfig.toTimeCondition(zenModesBackend.mContext, (int) duration.toMinutes(), ActivityManager.getCurrentUser(), true).id : null, "ZenModeBackend", true);
        } else {
            if (duration != null) {
                throw new IllegalArgumentException("Only the manual DND mode can be activated for a specific duration");
            }
            zenModesBackend.mNotificationManager.setAutomaticZenRuleState(zenMode.mId, new Condition(zenMode.mRule.getConditionId(), "", 1, 1));
        }
    }

    public final ReadonlyStateFlow flowFromBroadcast(String str, Function1 function1) {
        SharedFlow sharedFlow = (SharedFlow) this.notificationBroadcasts$delegate.getValue();
        ZenModeRepositoryImpl$special$$inlined$map$1 zenModeRepositoryImpl$special$$inlined$map$1 = new ZenModeRepositoryImpl$special$$inlined$map$1(1);
        zenModeRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlow;
        zenModeRepositoryImpl$special$$inlined$map$1.this$0 = str;
        VarHandle.storeStoreFence();
        ZenModeRepositoryImpl$special$$inlined$map$1 zenModeRepositoryImpl$special$$inlined$map$12 = new ZenModeRepositoryImpl$special$$inlined$map$1(2);
        zenModeRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = zenModeRepositoryImpl$special$$inlined$map$1;
        zenModeRepositoryImpl$special$$inlined$map$12.this$0 = function1;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(zenModeRepositoryImpl$special$$inlined$map$12, new AnonymousClass3(null, function1)), this.backgroundCoroutineContext), this.applicationScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }

    public final StateFlow getConsolidatedNotificationPolicy() {
        return (StateFlow) this.consolidatedNotificationPolicy$delegate.getValue();
    }
}
