package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.base.domain.model.DataUpdateTrigger;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.CancellableFlow;
import kotlinx.coroutines.flow.CancellableFlowImpl;
import kotlinx.coroutines.flow.ChannelFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class QSTileViewModelImpl$createTileDataFlow$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ QSTileViewModelImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$createTileDataFlow$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FlowCollector $$this$transformLatest;
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ QSTileViewModelImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$createTileDataFlow$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02921 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C02921 c02921 = new C02921(3, (Continuation) obj3);
                c02921.L$0 = obj;
                return c02921.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2 = this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$createTileDataFlow$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$transformLatest;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.$$this$transformLatest.emit(obj, continuation);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QSTileViewModelImpl qSTileViewModelImpl, UserHandle userHandle, FlowCollector flowCollector, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSTileViewModelImpl;
            this.$user = userHandle;
            this.$$this$transformLatest = flowCollector;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$user, this.$$this$transformLatest, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSTileViewModelImpl qSTileViewModelImpl = this.this$0;
                UserHandle userHandle = this.$user;
                SharedFlowImpl sharedFlowImpl = qSTileViewModelImpl.userInputs;
                QSTileViewModelImpl$special$$inlined$map$1 qSTileViewModelImpl$special$$inlined$map$1 = new QSTileViewModelImpl$special$$inlined$map$1(i2);
                qSTileViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlowImpl;
                qSTileViewModelImpl$special$$inlined$map$1.this$0 = qSTileViewModelImpl;
                VarHandle.storeStoreFence();
                QSTilePolicy qSTilePolicy = qSTileViewModelImpl.config.policy;
                Flow flow = qSTileViewModelImpl$special$$inlined$map$1;
                if (!(qSTilePolicy instanceof QSTilePolicy.NoRestrictions)) {
                    if (!(qSTilePolicy instanceof QSTilePolicy.Restricted)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    QSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1 qSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1 = new QSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1();
                    qSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1.$this_unsafeTransform$inlined = qSTileViewModelImpl$special$$inlined$map$1;
                    qSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1.$policy$inlined = qSTilePolicy;
                    qSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1.this$0 = qSTileViewModelImpl;
                    qSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1.$user$inlined = userHandle;
                    VarHandle.storeStoreFence();
                    flow = qSTileViewModelImpl$filterByPolicy$lambda$8$$inlined$filter$1;
                }
                ChannelFlowBuilder channelFlowBuilderThrottle = FlowKt.throttle(flow, 200L, qSTileViewModelImpl.systemClock);
                QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1 qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1 = new QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1();
                qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = channelFlowBuilderThrottle;
                qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.this$0 = qSTileViewModelImpl;
                qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.$user$inlined = userHandle;
                VarHandle.storeStoreFence();
                Flow flowFlowOn = kotlinx.coroutines.flow.FlowKt.flowOn(kotlinx.coroutines.flow.FlowKt.onEach(qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1, new QSTileViewModelImpl$userInputFlow$2(qSTileViewModelImpl, null)), qSTileViewModelImpl.backgroundDispatcher);
                QSTileViewModelImpl qSTileViewModelImpl2 = this.this$0;
                SharedFlowImpl sharedFlowImpl2 = qSTileViewModelImpl2.forceUpdates;
                QSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1 qSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1 = new QSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1();
                qSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlowImpl2;
                VarHandle.storeStoreFence();
                ReadonlyStateFlow readonlyStateFlowStateIn = kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.flowOn(kotlinx.coroutines.flow.FlowKt.onStart(kotlinx.coroutines.flow.FlowKt.merge(flowFlowOn, kotlinx.coroutines.flow.FlowKt.onEach(qSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1, new QSTileViewModelImpl$createTileDataFlow$1$1$updateTriggers$2(qSTileViewModelImpl2, null))), new QSTileViewModelImpl$createTileDataFlow$1$1$updateTriggers$3(this.this$0, null)), this.this$0.backgroundDispatcher), coroutineScope, SharingStarted.Companion.Eagerly, DataUpdateTrigger.InitialRequest.INSTANCE);
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = kotlinx.coroutines.flow.FlowKt.flowCombine(((QSTileDataInteractor) this.this$0.tileDataInteractor.invoke()).tileData(this.$user, readonlyStateFlowStateIn), readonlyStateFlowStateIn, new C02921(3, null));
                boolean z = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine instanceof CancellableFlow;
                Flow flow2 = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
                if (!z) {
                    CancellableFlowImpl cancellableFlowImpl = new CancellableFlowImpl();
                    cancellableFlowImpl.flow = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
                    VarHandle.storeStoreFence();
                    flow2 = cancellableFlowImpl;
                }
                Flow flowFlowOn2 = kotlinx.coroutines.flow.FlowKt.flowOn(flow2, this.this$0.backgroundDispatcher);
                FlowCollector flowCollector = this.$$this$transformLatest;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$$this$transformLatest = flowCollector;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flowFlowOn2.collect(anonymousClass2, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSTileViewModelImpl$createTileDataFlow$1(QSTileViewModelImpl qSTileViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = qSTileViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QSTileViewModelImpl$createTileDataFlow$1 qSTileViewModelImpl$createTileDataFlow$1 = new QSTileViewModelImpl$createTileDataFlow$1(this.this$0, (Continuation) obj3);
        qSTileViewModelImpl$createTileDataFlow$1.L$0 = (FlowCollector) obj;
        qSTileViewModelImpl$createTileDataFlow$1.L$1 = (UserHandle) obj2;
        return qSTileViewModelImpl$createTileDataFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        UserHandle userHandle = (UserHandle) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, userHandle, flowCollector, null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(this, anonymousClass1) == coroutineSingletons) {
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
