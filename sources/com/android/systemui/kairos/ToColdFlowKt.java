package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.ChannelFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ToColdFlowKt {

    /* JADX INFO: renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ Events $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KairosNetwork kairosNetwork, NameData nameData, Events events, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = events;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                Events events = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0(0);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$0 = events;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.kairos.ToColdFlowKt$toColdConflatedFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameData $nameData;
        final /* synthetic */ KairosNetwork $network;
        final /* synthetic */ State $this_toColdConflatedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KairosNetwork kairosNetwork, NameData nameData, State state, Continuation continuation) {
            super(2, continuation);
            this.$network = kairosNetwork;
            this.$nameData = nameData;
            this.$this_toColdConflatedFlow = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$network, this.$nameData, this.$this_toColdConflatedFlow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KairosNetwork kairosNetwork = this.$network;
                NameData nameData = this.$nameData;
                State state = this.$this_toColdConflatedFlow;
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0(1);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$1 = nameData;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$0 = state;
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0.f$2 = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (kairosNetwork.activateSpec(nameData, toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public static final Flow toColdConflatedFlow(Events events, KairosNetwork kairosNetwork, PartialNameTag partialNameTag) {
        return FlowKt.buffer$default(new ChannelFlowBuilder(new AnonymousClass1(kairosNetwork, TaggingKt.toNameData(partialNameTag, "Events.toColdConflatedFlow"), events, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), -1, 2);
    }

    public static final Flow toColdConflatedFlow(State state, KairosNetwork kairosNetwork, PartialNameTag partialNameTag) {
        return FlowKt.buffer$default(new ChannelFlowBuilder(new AnonymousClass2(kairosNetwork, TaggingKt.toNameData(partialNameTag, "State.toColdConflatedFlow"), state, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), -1, 2);
    }
}
