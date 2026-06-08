package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChannelFlowOperator extends ChannelFlow {
    public final Flow flow;

    public ChannelFlowOperator(int i, CoroutineContext coroutineContext, BufferOverflow bufferOverflow, Flow flow) {
        super(coroutineContext, i, bufferOverflow);
        this.flow = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            int r0 = r5.capacity
            r1 = -3
            if (r0 != r1) goto L7f
            kotlin.coroutines.CoroutineContext r0 = r7.getContext()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0 r2 = new kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0
            r3 = 0
            r2.<init>(r3)
            kotlin.coroutines.CoroutineContext r4 = r5.context
            java.lang.Object r1 = r4.fold(r1, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L24
            kotlin.coroutines.CoroutineContext r1 = r0.plus(r4)
            goto L28
        L24:
            kotlin.coroutines.CoroutineContext r1 = kotlinx.coroutines.CoroutineContextKt.foldCopies(r0, r4, r3)
        L28:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r2 == 0) goto L37
            java.lang.Object r5 = r5.flowCollect(r6, r7)
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r5 != r6) goto L88
            return r5
        L37:
            kotlin.coroutines.ContinuationInterceptor$Key r2 = kotlin.coroutines.ContinuationInterceptor$Key.$$INSTANCE
            kotlin.coroutines.CoroutineContext$Element r3 = r1.get(r2)
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L7f
            kotlin.coroutines.CoroutineContext r0 = r7.getContext()
            boolean r2 = r6 instanceof kotlinx.coroutines.flow.internal.SendingCollector
            r3 = 0
            if (r2 != 0) goto L6d
            boolean r2 = r6 instanceof kotlinx.coroutines.flow.internal.NopCollector
            if (r2 == 0) goto L55
            goto L6d
        L55:
            kotlinx.coroutines.flow.internal.UndispatchedContextCollector r2 = new kotlinx.coroutines.flow.internal.UndispatchedContextCollector
            r2.<init>()
            r2.emitContext = r0
            java.lang.Object r0 = kotlinx.coroutines.internal.ThreadContextKt.threadContextElements(r0)
            r2.countOrElement = r0
            kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1 r0 = new kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1
            r0.<init>(r6, r3)
            r2.emitRef = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = r2
        L6d:
            kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2 r0 = new kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2
            r0.<init>(r5, r3)
            java.lang.Object r5 = kotlinx.coroutines.internal.ThreadContextKt.threadContextElements(r1)
            java.lang.Object r5 = kotlinx.coroutines.flow.internal.ChannelFlowKt.withContextUndispatched(r1, r6, r5, r0, r7)
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r5 != r6) goto L88
            return r5
        L7f:
            java.lang.Object r5 = super.collect(r6, r7)
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r5 != r6) goto L88
            return r5
        L88:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.ChannelFlowOperator.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object collectTo(ProducerScope producerScope, Continuation continuation) {
        Object objFlowCollect = flowCollect(new SendingCollector(producerScope), continuation);
        return objFlowCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objFlowCollect : Unit.INSTANCE;
    }

    public abstract Object flowCollect(FlowCollector flowCollector, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public final String toString() {
        return this.flow + " -> " + super.toString();
    }
}
