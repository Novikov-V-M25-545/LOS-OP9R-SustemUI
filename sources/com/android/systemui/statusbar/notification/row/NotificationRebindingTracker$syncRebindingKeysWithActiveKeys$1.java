package com.android.systemui.statusbar.notification.row;

import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationRebindingTracker$syncRebindingKeysWithActiveKeys$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NotificationRebindingTracker this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotificationRebindingTracker$syncRebindingKeysWithActiveKeys$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ NotificationRebindingTracker this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Object value;
            Set set = (Set) obj;
            StateFlowImpl stateFlowImpl = this.this$0.rebindingKeys;
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, CollectionsKt.intersect((Set) value, set)));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationRebindingTracker$syncRebindingKeysWithActiveKeys$1(NotificationRebindingTracker notificationRebindingTracker, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationRebindingTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationRebindingTracker$syncRebindingKeysWithActiveKeys$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationRebindingTracker$syncRebindingKeysWithActiveKeys$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NotificationRebindingTracker notificationRebindingTracker = this.this$0;
            FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = notificationRebindingTracker.activeKeys;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = notificationRebindingTracker;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.collect(anonymousClass1, this) == coroutineSingletons) {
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
