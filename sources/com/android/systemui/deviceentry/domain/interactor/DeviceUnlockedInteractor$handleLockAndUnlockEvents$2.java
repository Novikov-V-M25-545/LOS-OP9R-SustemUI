package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceUnlockedInteractor$handleLockAndUnlockEvents$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceUnlockedInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ DeviceUnlockedInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = deviceUnlockedInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
            DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
            this.label = 1;
            ChannelFlowTransformLatest channelFlowTransformLatest = deviceUnlockedInteractor.deviceUnlockSource;
            DeviceUnlockedInteractor$handleUnlockEvents$2 deviceUnlockedInteractor$handleUnlockEvents$2 = new DeviceUnlockedInteractor$handleUnlockEvents$2();
            deviceUnlockedInteractor$handleUnlockEvents$2.this$0 = deviceUnlockedInteractor;
            VarHandle.storeStoreFence();
            Object objCollect = channelFlowTransformLatest.collect(deviceUnlockedInteractor$handleUnlockEvents$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ DeviceUnlockedInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = deviceUnlockedInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
            DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
            this.label = 1;
            Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(deviceUnlockedInteractor.trustInteractor.isTrusted, new DeviceUnlockedInteractor$handleLockEvents$2(deviceUnlockedInteractor, null));
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(deviceUnlockedInteractor.isInLockdown);
            DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1(0);
            deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
            VarHandle.storeStoreFence();
            DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = new DeviceUnlockedInteractor$special$$inlined$filter$1(7);
            deviceUnlockedInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1;
            VarHandle.storeStoreFence();
            ChannelAsFlow channelAsFlowReceiveAsFlow = FlowKt.receiveAsFlow(deviceUnlockedInteractor.lockNowRequests);
            DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$12 = new DeviceUnlockedInteractor$special$$inlined$filter$1(8);
            deviceUnlockedInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = channelAsFlowReceiveAsFlow;
            VarHandle.storeStoreFence();
            Object objCollectLatest = FlowKt.collectLatest(FlowKt.merge(flowFlatMapLatestConflated, deviceUnlockedInteractor$special$$inlined$filter$1, deviceUnlockedInteractor$special$$inlined$filter$12), new DeviceUnlockedInteractor$handleLockEvents$6(2, deviceUnlockedInteractor, DeviceUnlockedInteractor.class, "onLockEvent", "onLockEvent(Lcom/android/systemui/deviceentry/domain/interactor/DeviceUnlockedInteractor$LockEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), this);
            if (objCollectLatest != coroutineSingletons) {
                objCollectLatest = unit;
            }
            return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUnlockedInteractor$handleLockAndUnlockEvents$2(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceUnlockedInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceUnlockedInteractor$handleLockAndUnlockEvents$2 deviceUnlockedInteractor$handleLockAndUnlockEvents$2 = new DeviceUnlockedInteractor$handleLockAndUnlockEvents$2(this.this$0, continuation);
        deviceUnlockedInteractor$handleLockAndUnlockEvents$2.L$0 = obj;
        return deviceUnlockedInteractor$handleLockAndUnlockEvents$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceUnlockedInteractor$handleLockAndUnlockEvents$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.this$0, null), 3);
        return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
    }
}
