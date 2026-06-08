package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationLoggerViewModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationStatsLoggerBinder$bindLogger$6 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationStatsLogger $logger;
    final /* synthetic */ SystemClock $systemClock;
    final /* synthetic */ NotificationStackScrollLayout $view;
    final /* synthetic */ NotificationLoggerViewModel $viewModel;
    /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinder$bindLogger$6$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair((Callable) obj, (Map) obj2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinder$bindLogger$6$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements FlowCollector {
        public /* synthetic */ NotificationStatsLogger $logger;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            Callable callable = (Callable) pair.component1();
            Map map = (Map) pair.component2();
            NotificationStatsLogger notificationStatsLogger = this.$logger;
            callable.getClass();
            BufferedChannel bufferedChannel = ((NotificationStatsLoggerImpl) notificationStatsLogger).visibilityLogger;
            Map map2 = (Map) callable.call();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
            for (Map.Entry entry : map2.entrySet()) {
                Object key = entry.getKey();
                String str = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                Integer num = (Integer) map.get(entry.getKey());
                int iIntValue2 = num != null ? num.intValue() : -1;
                NotificationStatsLoggerImpl.VisibilityState visibilityState = new NotificationStatsLoggerImpl.VisibilityState();
                visibilityState.key = str;
                visibilityState.location = iIntValue;
                visibilityState.rank = iIntValue2;
                VarHandle.storeStoreFence();
                linkedHashMap.put(key, visibilityState);
            }
            int size = map.size();
            NotificationStatsLoggerImpl.VisibilityAction.Change change = new NotificationStatsLoggerImpl.VisibilityAction.Change();
            change.visibilities = linkedHashMap;
            change.activeCount = size;
            VarHandle.storeStoreFence();
            bufferedChannel.mo2676trySendJP2dKIU(change);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationStatsLoggerBinder$bindLogger$6(NotificationStatsLogger notificationStatsLogger, NotificationStackScrollLayout notificationStackScrollLayout, SystemClock systemClock, NotificationLoggerViewModel notificationLoggerViewModel, Continuation continuation) {
        super(2, continuation);
        this.$logger = notificationStatsLogger;
        this.$view = notificationStackScrollLayout;
        this.$systemClock = systemClock;
        this.$viewModel = notificationLoggerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationStatsLoggerBinder$bindLogger$6 notificationStatsLoggerBinder$bindLogger$6 = new NotificationStatsLoggerBinder$bindLogger$6(this.$logger, this.$view, this.$systemClock, this.$viewModel, continuation);
        notificationStatsLoggerBinder$bindLogger$6.L$0 = obj;
        return notificationStatsLoggerBinder$bindLogger$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationStatsLoggerBinder$bindLogger$6) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Triple triple = (Triple) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
            List list = (List) triple.component3();
            if (zBooleanValue) {
                ((NotificationStatsLoggerImpl) this.$logger).onLockscreenOrShadeInteractive(list, zBooleanValue2);
                SafeFlow safeFlowSample = FlowKt.sample(FlowKt.throttle(FlowConflatedKt.conflatedCallbackFlow(new NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1(this.$view, null)), 500L, this.$systemClock), this.$viewModel.activeNotificationRanks, AnonymousClass3.INSTANCE);
                NotificationStatsLogger notificationStatsLogger = this.$logger;
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.$logger = notificationStatsLogger;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.Z$0 = zBooleanValue;
                this.Z$1 = zBooleanValue2;
                this.label = 1;
                if (safeFlowSample.collect(anonymousClass4, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                BufferedChannel bufferedChannel = ((NotificationStatsLoggerImpl) this.$logger).visibilityLogger;
                int size = list.size();
                NotificationStatsLoggerImpl.VisibilityAction.Clear clear = new NotificationStatsLoggerImpl.VisibilityAction.Clear();
                clear.activeCount = size;
                VarHandle.storeStoreFence();
                bufferedChannel.mo2676trySendJP2dKIU(clear);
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
