package com.android.systemui.deviceentry.domain.interactor;

import android.util.Log;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceUnlockedInteractor$handleLockEvents$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DeviceUnlockedInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockEvents$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ DeviceUnlockedInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = deviceUnlockedInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
            anonymousClass4.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass4) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return EmptyFlow.INSTANCE;
            }
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.this$0.keyguardInteractor.isDreamingAny);
            DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1(1);
            deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
            VarHandle.storeStoreFence();
            return deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUnlockedInteractor$handleLockEvents$2(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceUnlockedInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceUnlockedInteractor$handleLockEvents$2 deviceUnlockedInteractor$handleLockEvents$2 = new DeviceUnlockedInteractor$handleLockEvents$2(this.this$0, continuation);
        deviceUnlockedInteractor$handleLockEvents$2.Z$0 = ((Boolean) obj).booleanValue();
        return deviceUnlockedInteractor$handleLockEvents$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DeviceUnlockedInteractor$handleLockEvents$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            Log.d("DeviceUnlockedInteractor", "In trusted environment, ignoring power-related lock events");
            return FlowKt.flowOf(new DeviceUnlockedInteractor.CancelDelayedLock("in trusted environment"));
        }
        Log.d("DeviceUnlockedInteractor", "Not in trusted environment, power-related lock events treated as normal");
        StateFlow stateFlow = this.this$0.powerInteractor.detailedWakefulness;
        DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$filter$1(2);
        deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        DistinctFlowImpl distinctFlowImplDistinctUntilChangedBy$FlowKt__DistinctKt = FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(deviceUnlockedInteractor$handleLockEvents$$inlined$filter$1, new DeviceUnlockedInteractor$handleLockEvents$2$$ExternalSyntheticLambda0(), FlowKt__DistinctKt.defaultAreEquivalent);
        DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
        DeviceUnlockedInteractor$special$$inlined$map$1 deviceUnlockedInteractor$special$$inlined$map$1 = new DeviceUnlockedInteractor$special$$inlined$map$1(2);
        deviceUnlockedInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = distinctFlowImplDistinctUntilChangedBy$FlowKt__DistinctKt;
        deviceUnlockedInteractor$special$$inlined$map$1.this$0 = deviceUnlockedInteractor;
        VarHandle.storeStoreFence();
        return FlowKt.merge(deviceUnlockedInteractor$special$$inlined$map$1, LatestConflatedKt.flatMapLatestConflated(deviceUnlockedInteractor.powerInteractor.isInteractive, new AnonymousClass4(deviceUnlockedInteractor, null)));
    }
}
