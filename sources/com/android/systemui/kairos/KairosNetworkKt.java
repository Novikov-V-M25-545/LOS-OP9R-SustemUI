package com.android.systemui.kairos;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.kairos.internal.DeferScopeImpl;
import com.android.systemui.kairos.internal.Network;
import com.android.systemui.kairos.internal.NetworkKt;
import com.android.systemui.kairos.internal.SchedulerImpl;
import com.android.systemui.kairos.internal.TransactionStore;
import com.android.systemui.kairos.internal.util.CoroutinesKt;
import com.android.systemui.kairos.util.FullNameTag;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.InitializedLazyImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KairosNetworkKt {

    /* JADX INFO: renamed from: com.android.systemui.kairos.KairosNetworkKt$launchKairosNetwork$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Network $network;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Network network, Continuation continuation) {
            super(2, continuation);
            this.$network = network;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$network, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Network network = this.$network;
                this.label = 1;
                if (network.runInputScheduler(this) == coroutineSingletons) {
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

    public static final RootKairosNetwork launchKairosNetwork(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        CoalescingPolicy coalescingPolicy = CoalescingPolicy.Eager;
        ContextScope contextScopeChildScope = CoroutinesKt.childScope(coroutineScope, coroutineDispatcher);
        Network network = new Network();
        network.coroutineScope = contextScopeChildScope;
        network.networkId = Long.valueOf(NetworkKt.nextNetworkId.getAndIncrement());
        final int i = 0;
        network.compactor = new SchedulerImpl(new Function1() { // from class: com.android.systemui.kairos.internal.Network$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                boolean z2;
                MuxNode muxNode = (MuxNode) obj;
                switch (i) {
                    case 0:
                        if (muxNode.markedForCompaction) {
                            z = false;
                        } else {
                            z = true;
                            muxNode.markedForCompaction = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (muxNode.markedForEvaluation) {
                            z2 = false;
                        } else {
                            z2 = true;
                            muxNode.markedForEvaluation = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        final int i2 = 1;
        network.scheduler = new SchedulerImpl(new Function1() { // from class: com.android.systemui.kairos.internal.Network$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                boolean z2;
                MuxNode muxNode = (MuxNode) obj;
                switch (i2) {
                    case 0:
                        if (muxNode.markedForCompaction) {
                            z = false;
                        } else {
                            z = true;
                            muxNode.markedForCompaction = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (muxNode.markedForEvaluation) {
                            z2 = false;
                        } else {
                            z2 = true;
                            muxNode.markedForEvaluation = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        TransactionStore transactionStore = new TransactionStore();
        transactionStore.storage = arrayList;
        VarHandle.storeStoreFence();
        network.transactionStore = transactionStore;
        DeferScopeImpl deferScopeImpl = new DeferScopeImpl();
        deferScopeImpl.deferrals = new ArrayDeque();
        VarHandle.storeStoreFence();
        network.deferScopeImpl = deferScopeImpl;
        network.fastOutputs = new ArrayDeque();
        network.outputsByDispatcher = new HashMap();
        network.muxMovers = new ArrayDeque();
        network.deactivations = new ArrayDeque();
        network.outputDeactivations = new ArrayDeque();
        network.inputScheduleChan = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchTraced$default(contextScopeChildScope, "launchKairosNetwork scheduler", null, null, new AnonymousClass1(network, null), 6);
        Job job = JobKt.getJob(contextScopeChildScope.coroutineContext);
        RootKairosNetwork rootKairosNetwork = new RootKairosNetwork();
        rootKairosNetwork.$$delegate_0 = job;
        rootKairosNetwork.$$delegate_1 = new LocalNetwork(new FullNameTag(new InitializedLazyImpl("root"), "launchKairosNetwork"), network, contextScopeChildScope, new InitializedLazyImpl(EventsKt.emptyEvents));
        VarHandle.storeStoreFence();
        return rootKairosNetwork;
    }
}
