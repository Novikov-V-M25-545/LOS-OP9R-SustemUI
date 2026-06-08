package com.android.systemui.flags;

import android.util.Log;
import com.android.systemui.flags.ConditionalRestarter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ConditionalRestarter$scheduleRestart$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ConditionalRestarter this$0;

    /* JADX INFO: renamed from: com.android.systemui.flags.ConditionalRestarter$scheduleRestart$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ ConditionalRestarter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ConditionalRestarter conditionalRestarter, Continuation continuation) {
            super(3, continuation);
            this.this$0 = conditionalRestarter;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, (Continuation) obj3);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.Z$0 = zBooleanValue;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    this.this$0.getClass();
                    long millis = timeUnit.toMillis(1L);
                    this.L$0 = flowCollector;
                    this.Z$0 = z;
                    this.label = 1;
                    if (DelayKt.delay(millis, this) != coroutineSingletons) {
                    }
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            this.L$0 = null;
            this.Z$0 = z;
            this.label = 2;
            return flowCollector.emit(unit, this) == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConditionalRestarter$scheduleRestart$1(ConditionalRestarter conditionalRestarter, Continuation continuation) {
        super(2, continuation);
        this.this$0 = conditionalRestarter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConditionalRestarter$scheduleRestart$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConditionalRestarter$scheduleRestart$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Set set = this.this$0.conditions;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((ConditionalRestarter.Condition) it.next()).getCanRestartNow());
            }
            Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
            ConditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1 conditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1 = new ConditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1();
            conditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1.$flowArray$inlined = flowArr;
            VarHandle.storeStoreFence();
            ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(conditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1, new AnonymousClass3(this.this$0, null));
            this.label = 1;
            if (FlowKt.first(this, channelFlowTransformLatestTransformLatest) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ConditionalRestarter conditionalRestarter = this.this$0;
        SystemExitRestarter systemExitRestarter = conditionalRestarter.systemExitRestarter;
        String str = conditionalRestarter.pendingReason;
        systemExitRestarter.getClass();
        Log.d("SysUIFlags", "Restarting SystemUI: " + str);
        System.exit(0);
        return Unit.INSTANCE;
    }
}
