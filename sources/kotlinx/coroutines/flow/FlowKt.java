package kotlinx.coroutines.flow;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.flow.internal.NopCollector;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FlowKt {
    public static final FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 asFlow(Iterable iterable) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3.$this_asFlow$inlined = iterable;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3;
    }

    public static final Flow buffer(Flow flow, int i, BufferOverflow bufferOverflow) {
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i == -1 && bufferOverflow != BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == -1) {
            bufferOverflow = BufferOverflow.DROP_OLDEST;
            i = 0;
        }
        int i2 = i;
        BufferOverflow bufferOverflow2 = bufferOverflow;
        return flow instanceof FusibleFlow ? FusibleFlow.fuse$default((FusibleFlow) flow, null, i2, bufferOverflow2, 1) : new ChannelFlowOperatorImpl(flow, null, i2, bufferOverflow2, 2);
    }

    public static /* synthetic */ Flow buffer$default(Flow flow, int i, int i2) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        return buffer(flow, i, BufferOverflow.SUSPEND);
    }

    public static final CallbackFlowBuilder callbackFlow(Function2 function2) {
        return new CallbackFlowBuilder(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: catch, reason: not valid java name */
    public static final FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 m2681catch(Flow flow, Function3 function3) {
        FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = new FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1();
        flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.$this_catch$inlined = flow;
        flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.$action$inlined = (SuspendLambda) function3;
        VarHandle.storeStoreFence();
        return flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object catchImpl(kotlinx.coroutines.flow.Flow r5, kotlinx.coroutines.flow.FlowCollector r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L34
            return r4
        L34:
            r6 = move-exception
            goto L65
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            kotlin.jvm.internal.Ref$ObjectRef r7 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r7)
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2 r2 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2     // Catch: java.lang.Throwable -> L5e
            r2.<init>()     // Catch: java.lang.Throwable -> L63
            r2.$collector = r6     // Catch: java.lang.Throwable -> L63
            r2.$fromDownstream = r7     // Catch: java.lang.Throwable -> L63
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L63
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L5e
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L5e
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L5e
            r0.label = r3     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: java.lang.Throwable -> L5e
            if (r5 != r1) goto L5d
            return r1
        L5d:
            return r4
        L5e:
            r6 = move-exception
        L5f:
            r5 = r7
            goto L65
        L61:
            r6 = r5
            goto L5f
        L63:
            r5 = move-exception
            goto L61
        L65:
            java.lang.Object r5 = r5.element
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto L71
            boolean r7 = r5.equals(r6)
            if (r7 != 0) goto L93
        L71:
            kotlin.coroutines.CoroutineContext r7 = r0.getContext()
            kotlinx.coroutines.Job$Key r0 = kotlinx.coroutines.Job.Key.$$INSTANCE
            kotlin.coroutines.CoroutineContext$Element r7 = r7.get(r0)
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7
            if (r7 == 0) goto L94
            boolean r0 = r7.isCancelled$1()
            if (r0 != 0) goto L86
            goto L94
        L86:
            java.util.concurrent.CancellationException r7 = r7.getCancellationException()
            if (r7 == 0) goto L94
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L93
            goto L94
        L93:
            throw r6
        L94:
            if (r5 != 0) goto L97
            return r6
        L97:
            boolean r7 = r6 instanceof java.util.concurrent.CancellationException
            if (r7 == 0) goto L9f
            kotlin.ExceptionsKt.addSuppressed(r5, r6)
            throw r5
        L9f:
            kotlin.ExceptionsKt.addSuppressed(r6, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt.catchImpl(kotlinx.coroutines.flow.Flow, kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object collect(Continuation continuation, Flow flow) {
        Object objCollect = flow.collect(NopCollector.INSTANCE, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }

    public static final Object collectLatest(Flow flow, Function2 function2, Continuation continuation) {
        Object objCollect = collect(continuation, buffer$default(mapLatest(flow, function2), 0, 2));
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }

    public static final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 combine(Flow flow, Flow flow2, Flow flow3, Function4 function4) {
        Flow[] flowArr = {flow, flow2, flow3};
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1(0);
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$flows$inlined = flowArr;
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$transform$inlined$1 = function4;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
    }

    public static final SafeFlow combineTransform(Flow flow, Flow flow2, Function4 function4) {
        return flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2(new Flow[]{flow, flow2}, null, function4));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object count(kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1 r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__CountKt$count$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__CountKt$count$1 r0 = (kotlinx.coroutines.flow.FlowKt__CountKt$count$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__CountKt$count$1 r0 = new kotlinx.coroutines.flow.FlowKt__CountKt$count$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r5 = (kotlin.jvm.internal.Ref$IntRef) r5
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.Ref$IntRef r6 = new kotlin.jvm.internal.Ref$IntRef
            r6.<init>()
            kotlinx.coroutines.flow.FlowKt__CountKt$count$2 r2 = new kotlinx.coroutines.flow.FlowKt__CountKt$count$2
            r2.<init>()
            r2.$i = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = 0
            r0.L$0 = r4
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r5 = r5.collect(r2, r0)
            if (r5 != r1) goto L57
            return r1
        L57:
            r5 = r6
        L58:
            int r5 = r5.element
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt.count(kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Flow debounce(Flow flow, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Debounce timeout should not be negative");
        }
        if (j == 0) {
            return flow;
        }
        FlowKt__DelayKt$$ExternalSyntheticLambda1 flowKt__DelayKt$$ExternalSyntheticLambda1 = new FlowKt__DelayKt$$ExternalSyntheticLambda1();
        flowKt__DelayKt$$ExternalSyntheticLambda1.f$0 = j;
        VarHandle.storeStoreFence();
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(flowKt__DelayKt$$ExternalSyntheticLambda1, flow, null);
        FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 = new FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1();
        flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1.$block$inlined = flowKt__DelayKt$debounceInternal$1;
        VarHandle.storeStoreFence();
        return flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1;
    }

    public static final FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 debounceDuration(Flow flow, Function1 function1) {
        FlowKt__DelayKt$$ExternalSyntheticLambda0 flowKt__DelayKt$$ExternalSyntheticLambda0 = new FlowKt__DelayKt$$ExternalSyntheticLambda0();
        flowKt__DelayKt$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(flowKt__DelayKt$$ExternalSyntheticLambda0, flow, null);
        FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 = new FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1();
        flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1.$block$inlined = flowKt__DelayKt$debounceInternal$1;
        VarHandle.storeStoreFence();
        return flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1;
    }

    public static final Flow distinctUntilChanged(Flow flow) {
        return flow instanceof StateFlow ? flow : FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(flow, FlowKt__DistinctKt.defaultKeySelector, FlowKt__DistinctKt.defaultAreEquivalent);
    }

    public static final FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 drop(Flow flow) {
        FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 flowKt__LimitKt$drop$$inlined$unsafeFlow$1 = new FlowKt__LimitKt$drop$$inlined$unsafeFlow$1();
        flowKt__LimitKt$drop$$inlined$unsafeFlow$1.$this_drop$inlined = flow;
        VarHandle.storeStoreFence();
        return flowKt__LimitKt$drop$$inlined$unsafeFlow$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 dropWhile(Flow flow, Function2 function2) {
        FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 = new FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1();
        flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1.$this_dropWhile$inlined = flow;
        flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1.$predicate$inlined = (SuspendLambda) function2;
        VarHandle.storeStoreFence();
        return flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1;
    }

    public static final Object emitAll(FlowCollector flowCollector, Flow flow, Continuation continuation) throws Throwable {
        ensureActive(flowCollector);
        Object objCollect = flow.collect(flowCollector, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }

    public static final void ensureActive(FlowCollector flowCollector) throws Throwable {
        if (flowCollector instanceof ThrowingCollector) {
            throw ((ThrowingCollector) flowCollector).e;
        }
    }

    public static final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 filterIsInstance(Flow flow, ClassReference classReference) {
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1(1);
        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.$action$inlined = classReference;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
    }

    public static final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 filterNotNull(Flow flow) {
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1(1);
        flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.$this_withIndex$inlined = flow;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object first(kotlin.coroutines.Continuation r6, kotlinx.coroutines.flow.Flow r7) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 != r4) goto L3b
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1 r7 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1) r7
            java.lang.Object r1 = r0.L$2
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            java.lang.Object r1 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L39
            goto L79
        L39:
            r6 = move-exception
            goto L6e
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            kotlin.jvm.internal.Ref$ObjectRef r6 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r6)
            r6.element = r3
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1 r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1
            r2.<init>()
            r2.$result$inlined = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 0
            r0.L$0 = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6a
            r0.L$1 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6a
            r0.L$2 = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6a
            r0.L$3 = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6a
            r5 = 0
            r0.I$0 = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6a
            r0.label = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6a
            java.lang.Object r7 = r7.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6a
            if (r7 != r1) goto L68
            return r1
        L68:
            r1 = r6
            goto L79
        L6a:
            r7 = move-exception
            r1 = r6
            r6 = r7
            r7 = r2
        L6e:
            java.lang.Object r2 = r6.owner
            if (r2 != r7) goto L86
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r6)
        L79:
            java.lang.Object r6 = r1.element
            if (r6 == r3) goto L7e
            return r6
        L7e:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L86:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt.first(kotlin.coroutines.Continuation, kotlinx.coroutines.flow.Flow):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object firstOrNull(kotlinx.coroutines.flow.CancellableFlow r4, kotlin.jvm.functions.Function2 r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r4 = r0.L$4
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 r4 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) r4
            java.lang.Object r5 = r0.L$3
            kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r1 = r0.L$1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r1 = r0.L$0
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L3b
            goto L7d
        L3b:
            r6 = move-exception
            goto L72
        L3d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L45:
            kotlin.jvm.internal.Ref$ObjectRef r6 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r6)
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2
            r2.<init>()
            r2.$predicate$inlined = r5
            r2.$result$inlined = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 0
            r0.L$0 = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            r0.L$1 = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            r0.L$2 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            r0.L$3 = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            r0.L$4 = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            r5 = 0
            r0.I$0 = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            r0.label = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L6e
            if (r4 != r1) goto L6c
            return r1
        L6c:
            r5 = r6
            goto L7d
        L6e:
            r4 = move-exception
            r5 = r6
            r6 = r4
            r4 = r2
        L72:
            java.lang.Object r1 = r6.owner
            if (r1 != r4) goto L80
            kotlin.coroutines.CoroutineContext r4 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r4)
        L7d:
            java.lang.Object r4 = r5.element
            return r4
        L80:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt.firstOrNull(kotlinx.coroutines.flow.CancellableFlow, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flatMapConcat(Flow flow, Function2 function2) {
        int i = FlowKt__MergeKt.DEFAULT_CONCURRENCY;
        FlowKt__MergeKt$flatMapMerge$$inlined$map$1 flowKt__MergeKt$flatMapMerge$$inlined$map$1 = new FlowKt__MergeKt$flatMapMerge$$inlined$map$1(1);
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$transform$inlined$1 = (SuspendLambda) function2;
        VarHandle.storeStoreFence();
        FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 = new FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1();
        flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1.$this_flattenConcat$inlined = flowKt__MergeKt$flatMapMerge$$inlined$map$1;
        VarHandle.storeStoreFence();
        return flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SafeFlow flow(Function2 function2) {
        SafeFlow safeFlow = new SafeFlow();
        safeFlow.block = (SuspendLambda) function2;
        VarHandle.storeStoreFence();
        return safeFlow;
    }

    public static final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowCombine(Flow flow, Flow flow2, Function3 function3) {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = new FlowKt__ZipKt$combine$$inlined$unsafeFlow$1();
        flowKt__ZipKt$combine$$inlined$unsafeFlow$1.$this_combine$inlined = flow;
        flowKt__ZipKt$combine$$inlined$unsafeFlow$1.$flow$inlined = flow2;
        flowKt__ZipKt$combine$$inlined$unsafeFlow$1.$transform$inlined = function3;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$unsafeFlow$1;
    }

    public static final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowOf(Object obj) {
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 = new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2();
        flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2.$value$inlined = obj;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
    }

    public static final Flow flowOn(Flow flow, CoroutineContext coroutineContext) {
        if (coroutineContext.get(Job.Key.$$INSTANCE) == null) {
            return coroutineContext.equals(EmptyCoroutineContext.INSTANCE) ? flow : flow instanceof FusibleFlow ? FusibleFlow.fuse$default((FusibleFlow) flow, coroutineContext, 0, null, 6) : new ChannelFlowOperatorImpl(flow, coroutineContext, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object lastOrNull(kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$1 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$1 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.jvm.internal.Ref$ObjectRef r6 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r6)
            kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$2 r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$2
            r2.<init>()
            r2.$result = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = 0
            r0.L$0 = r4
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r5 = r5.collect(r2, r0)
            if (r5 != r1) goto L53
            return r1
        L53:
            r5 = r6
        L54:
            java.lang.Object r5 = r5.element
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt.lastOrNull(kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Job launchIn(Flow flow, CoroutineScope coroutineScope) {
        return BuildersKt.launch$default(coroutineScope, null, null, new FlowKt__CollectKt$launchIn$1(null, flow), 3);
    }

    public static final ChannelFlowTransformLatest mapLatest(Flow flow, Function2 function2) {
        int i = FlowKt__MergeKt.DEFAULT_CONCURRENCY;
        return transformLatest(flow, new FlowKt__MergeKt$mapLatest$1(null, function2));
    }

    public static final ChannelLimitedFlowMerge merge(Iterable iterable) {
        int i = FlowKt__MergeKt.DEFAULT_CONCURRENCY;
        return new ChannelLimitedFlowMerge(iterable, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 onCompletion(Flow flow, Function3 function3) {
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1();
        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$this_onCompletion$inlined = flow;
        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined = (SuspendLambda) function3;
        VarHandle.storeStoreFence();
        return flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
    }

    public static final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 onEach(Flow flow, Function2 function2) {
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1(0);
        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = flow;
        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.$action$inlined = function2;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 onStart(Flow flow, Function2 function2) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = new FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1();
        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.$action$inlined = (SuspendLambda) function2;
        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.$this_onStart$inlined = flow;
        VarHandle.storeStoreFence();
        return flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
    }

    public static final ChannelAsFlow receiveAsFlow(Channel channel) {
        return new ChannelAsFlow(channel, false);
    }

    public static final FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 runningFold(Flow flow, Object obj, Function3 function3) {
        FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1();
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.$initial$inlined = obj;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.$this_runningFold$inlined = flow;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.$operation$inlined = function3;
        VarHandle.storeStoreFence();
        return flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
    }

    public static final ReadonlySharedFlow shareIn(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, int i) {
        SharingConfig sharingConfigConfigureSharing$FlowKt__ShareKt = FlowKt__ShareKt.configureSharing$FlowKt__ShareKt(flow, i);
        SharedFlowImpl sharedFlowImplMutableSharedFlow = SharedFlowKt.MutableSharedFlow(i, sharingConfigConfigureSharing$FlowKt__ShareKt.extraBufferCapacity, sharingConfigConfigureSharing$FlowKt__ShareKt.onBufferOverflow);
        BuildersKt.launch(coroutineScope, sharingConfigConfigureSharing$FlowKt__ShareKt.context, Intrinsics.areEqual(sharingStarted, SharingStarted.Companion.Eagerly) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(sharingStarted, sharingConfigConfigureSharing$FlowKt__ShareKt.upstream, sharedFlowImplMutableSharedFlow, SharedFlowKt.NO_VALUE, null));
        return new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow);
    }

    public static final ReadonlyStateFlow stateIn(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, Object obj) {
        SharingConfig sharingConfigConfigureSharing$FlowKt__ShareKt = FlowKt__ShareKt.configureSharing$FlowKt__ShareKt(flow, 1);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(obj);
        BuildersKt.launch(coroutineScope, sharingConfigConfigureSharing$FlowKt__ShareKt.context, Intrinsics.areEqual(sharingStarted, SharingStarted.Companion.Eagerly) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(sharingStarted, sharingConfigConfigureSharing$FlowKt__ShareKt.upstream, stateFlowImplMutableStateFlow, obj, null));
        return new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    public static final FlowKt__LimitKt$take$$inlined$unsafeFlow$1 take(Flow flow, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Requested element count ", " should be positive").toString());
        }
        FlowKt__LimitKt$take$$inlined$unsafeFlow$1 flowKt__LimitKt$take$$inlined$unsafeFlow$1 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1();
        flowKt__LimitKt$take$$inlined$unsafeFlow$1.$this_take$inlined = flow;
        flowKt__LimitKt$take$$inlined$unsafeFlow$1.$count$inlined = i;
        VarHandle.storeStoreFence();
        return flowKt__LimitKt$take$$inlined$unsafeFlow$1;
    }

    /* JADX INFO: renamed from: timeout-HG0u8IE, reason: not valid java name */
    public static final FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 m2682timeoutHG0u8IE(ChannelLimitedFlowMerge channelLimitedFlowMerge, long j) {
        FlowKt__DelayKt$timeoutInternal$1 flowKt__DelayKt$timeoutInternal$1 = new FlowKt__DelayKt$timeoutInternal$1(j, channelLimitedFlowMerge, null);
        FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1 = new FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1();
        flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1.$block$inlined = flowKt__DelayKt$timeoutInternal$1;
        VarHandle.storeStoreFence();
        return flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1;
    }

    public static final ChannelFlowTransformLatest transformLatest(Flow flow, Function3 function3) {
        int i = FlowKt__MergeKt.DEFAULT_CONCURRENCY;
        return new ChannelFlowTransformLatest(function3, flow, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final SafeFlow transformWhile(Flow flow, Function3 function3) {
        return flow(new FlowKt__LimitKt$transformWhile$1(flow, function3, null));
    }

    public static final SafeFlow combineTransform(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function6 function6) {
        return flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4(new Flow[]{flow, flow2, flow3, flow4}, null, function6));
    }

    public static final DistinctFlowImpl distinctUntilChanged(Flow flow, Function2 function2) {
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        return FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(flow, FlowKt__DistinctKt.defaultKeySelector, function2);
    }

    public static final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function5 function5) {
        Flow[] flowArr = {flow, flow2, flow3, flow4};
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1(1);
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$flows$inlined = flowArr;
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$transform$inlined$1 = function5;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
    }

    public static final ChannelLimitedFlowMerge merge(Flow... flowArr) {
        int i = FlowKt__MergeKt.DEFAULT_CONCURRENCY;
        return merge(ArraysKt.asIterable(flowArr));
    }

    public static final Object stateIn(Flow flow, CoroutineScope coroutineScope, ContinuationImpl continuationImpl) throws Throwable {
        SharingConfig sharingConfigConfigureSharing$FlowKt__ShareKt = FlowKt__ShareKt.configureSharing$FlowKt__ShareKt(flow, 1);
        CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default();
        BuildersKt.launch$default(coroutineScope, sharingConfigConfigureSharing$FlowKt__ShareKt.context, null, new FlowKt__ShareKt$launchSharingDeferred$1(sharingConfigConfigureSharing$FlowKt__ShareKt.upstream, completableDeferredImplCompletableDeferred$default, null), 2);
        Object objAwaitInternal = completableDeferredImplCompletableDeferred$default.awaitInternal(continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objAwaitInternal;
    }

    public static final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function6 function6) {
        Flow[] flowArr = {flow, flow2, flow3, flow4, flow5};
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1(2);
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$flows$inlined = flowArr;
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.$transform$inlined$1 = function6;
        VarHandle.storeStoreFence();
        return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object firstOrNull(kotlinx.coroutines.flow.Flow r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r5 = r0.L$3
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1 r5 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1) r5
            java.lang.Object r1 = r0.L$2
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            java.lang.Object r1 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L37
            goto L75
        L37:
            r6 = move-exception
            goto L6a
        L39:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L41:
            kotlin.jvm.internal.Ref$ObjectRef r6 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r6)
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1 r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1
            r2.<init>()
            r2.$result$inlined = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = 0
            r0.L$0 = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L66
            r0.L$1 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L66
            r0.L$2 = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L66
            r0.L$3 = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L66
            r4 = 0
            r0.I$0 = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L66
            r0.label = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L66
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L66
            if (r5 != r1) goto L64
            return r1
        L64:
            r1 = r6
            goto L75
        L66:
            r5 = move-exception
            r1 = r6
            r6 = r5
            r5 = r2
        L6a:
            java.lang.Object r2 = r6.owner
            if (r2 != r5) goto L78
            kotlin.coroutines.CoroutineContext r5 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r5)
        L75:
            java.lang.Object r5 = r1.element
            return r5
        L78:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt.firstOrNull(kotlinx.coroutines.flow.Flow, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object first(kotlinx.coroutines.flow.Flow r5, kotlin.jvm.functions.Function2 r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 != r4) goto L3f
            java.lang.Object r5 = r0.L$4
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2 r5 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2) r5
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
            java.lang.Object r6 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref$ObjectRef) r6
            java.lang.Object r1 = r0.L$1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r1 = r0.L$0
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L3d
            goto L81
        L3d:
            r7 = move-exception
            goto L76
        L3f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L47:
            kotlin.jvm.internal.Ref$ObjectRef r7 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r7)
            r7.element = r3
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2 r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2
            r2.<init>()
            r2.$predicate$inlined = r6
            r2.$result$inlined = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = 0
            r0.L$0 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            r0.L$1 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            r0.L$2 = r7     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            r0.L$3 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            r0.L$4 = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            r6 = 0
            r0.I$0 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            r0.label = r4     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L72
            if (r5 != r1) goto L70
            return r1
        L70:
            r6 = r7
            goto L81
        L72:
            r5 = move-exception
            r6 = r7
            r7 = r5
            r5 = r2
        L76:
            java.lang.Object r1 = r7.owner
            if (r1 != r5) goto L8e
            kotlin.coroutines.CoroutineContext r5 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r5)
        L81:
            java.lang.Object r5 = r6.element
            if (r5 == r3) goto L86
            return r5
        L86:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element matching the predicate"
            r5.<init>(r6)
            throw r5
        L8e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt.first(kotlinx.coroutines.flow.Flow, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
