package com.android.app.tracing;

import android.os.Trace;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlowTracing {
    public static final FlowTracing INSTANCE = null;
    public static final AtomicInteger counter = new AtomicInteger(0);

    /* JADX INFO: renamed from: com.android.app.tracing.FlowTracing$traceEmissionCount$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$IntRef $count;
        final /* synthetic */ Lazy $trackName$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$IntRef ref$IntRef, Lazy lazy, Continuation continuation) {
            super(2, continuation);
            this.$count = ref$IntRef;
            this.$trackName$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$count, this.$trackName$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$count.element++;
            Lazy lazy = this.$trackName$delegate;
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            Trace.traceCounter(4096L, (String) lazy.getValue(), this.$count.element);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.android.app.tracing.FlowTracing$traceEmissionCount$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$IntRef $count;
        final /* synthetic */ Lazy $trackName$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref$IntRef ref$IntRef, Lazy lazy, Continuation continuation) {
            super(2, continuation);
            this.$count = ref$IntRef;
            this.$trackName$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$count, this.$trackName$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$count.element++;
            if (Trace.isEnabled()) {
                Lazy lazy = this.$trackName$delegate;
                FlowTracing flowTracing = FlowTracing.INSTANCE;
                Trace.traceCounter(4096L, (String) lazy.getValue(), this.$count.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.app.tracing.FlowTracing$tracedConflatedCallbackFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05541 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ String $name;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05541(String str, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05541 c05541 = new C05541(this.$name, this.$block, continuation);
            c05541.L$0 = obj;
            return c05541;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05541) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a5, code lost:
        
            if (r2.invoke(r0, r11) == r1) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r0 = r11.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r11.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3f
                if (r2 == r4) goto L21
                if (r2 != r3) goto L19
                java.lang.Object r11 = r11.L$1
                java.lang.String r11 = (java.lang.String) r11
                kotlin.ResultKt.throwOnFailure(r12)
                goto La8
            L19:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L21:
                int r0 = r11.I$4
                long r1 = r11.J$0
                java.lang.Object r3 = r11.L$5
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r3 = r11.L$4
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r4 = r11.L$3
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r4 = r11.L$2
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r11 = r11.L$1
                java.lang.String r11 = (java.lang.String) r11
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L3d
                goto L89
            L3d:
                r11 = move-exception
                goto L91
            L3f:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.String r12 = r11.$name
                kotlin.jvm.functions.Function2 r2 = r11.$block
                boolean r5 = android.os.Trace.isEnabled()
                r6 = 0
                r7 = 0
                if (r5 == 0) goto L95
                java.lang.String r3 = "#CallbackFlowBlock"
                java.lang.String r12 = androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0.m(r12, r3)
                java.util.concurrent.ThreadLocalRandom r3 = java.util.concurrent.ThreadLocalRandom.current()
                int r3 = r3.nextInt()
                r8 = 4096(0x1000, double:2.0237E-320)
                java.lang.String r10 = "FlowTracing"
                android.os.Trace.asyncTraceForTrackBegin(r8, r10, r12, r3)
                r11.L$0 = r7     // Catch: java.lang.Throwable -> L8d
                r11.L$1 = r7     // Catch: java.lang.Throwable -> L8d
                r11.L$2 = r7     // Catch: java.lang.Throwable -> L8d
                r11.L$3 = r7     // Catch: java.lang.Throwable -> L8d
                r11.L$4 = r10     // Catch: java.lang.Throwable -> L8d
                r11.L$5 = r7     // Catch: java.lang.Throwable -> L8d
                r11.I$0 = r6     // Catch: java.lang.Throwable -> L8d
                r11.Z$0 = r5     // Catch: java.lang.Throwable -> L8d
                r11.I$1 = r6     // Catch: java.lang.Throwable -> L8d
                r11.I$2 = r6     // Catch: java.lang.Throwable -> L8d
                r11.J$0 = r8     // Catch: java.lang.Throwable -> L8d
                r11.I$3 = r6     // Catch: java.lang.Throwable -> L8d
                r11.I$4 = r3     // Catch: java.lang.Throwable -> L8d
                r11.label = r4     // Catch: java.lang.Throwable -> L8d
                java.lang.Object r11 = r2.invoke(r0, r11)     // Catch: java.lang.Throwable -> L8d
                if (r11 != r1) goto L86
                goto La7
            L86:
                r0 = r3
                r1 = r8
                r3 = r10
            L89:
                android.os.Trace.asyncTraceForTrackEnd(r1, r3, r0)
                goto La8
            L8d:
                r11 = move-exception
                r0 = r3
                r1 = r8
                r3 = r10
            L91:
                android.os.Trace.asyncTraceForTrackEnd(r1, r3, r0)
                throw r11
            L95:
                r11.L$0 = r7
                r11.L$1 = r7
                r11.I$0 = r6
                r11.Z$0 = r5
                r11.I$1 = r6
                r11.label = r3
                java.lang.Object r11 = r2.invoke(r0, r11)
                if (r11 != r1) goto La8
            La7:
                return r1
            La8:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.FlowTracing.C05541.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 traceEmissionCount(Flow flow, String str, boolean z) {
        FlowTracing$$ExternalSyntheticLambda0 flowTracing$$ExternalSyntheticLambda0 = new FlowTracing$$ExternalSyntheticLambda0();
        flowTracing$$ExternalSyntheticLambda0.f$0 = str;
        flowTracing$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        return FlowKt.onEach(flow, new AnonymousClass1(new Ref$IntRef(), LazyKt__LazyJVMKt.lazy(flowTracing$$ExternalSyntheticLambda0), null));
    }

    public static FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 traceEmissionCount$default(ChannelFlowTransformLatest channelFlowTransformLatest, KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0 keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0) {
        FlowTracing$$ExternalSyntheticLambda2 flowTracing$$ExternalSyntheticLambda2 = new FlowTracing$$ExternalSyntheticLambda2();
        flowTracing$$ExternalSyntheticLambda2.f$0 = keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return FlowKt.onEach(channelFlowTransformLatest, new AnonymousClass2(new Ref$IntRef(), LazyKt__LazyJVMKt.lazy(flowTracing$$ExternalSyntheticLambda2), null));
    }

    public static Object tracedAwaitClose(ProducerScope producerScope, String str, Function0 function0, SuspendLambda suspendLambda) {
        FlowTracing$$ExternalSyntheticLambda1 flowTracing$$ExternalSyntheticLambda1 = new FlowTracing$$ExternalSyntheticLambda1();
        flowTracing$$ExternalSyntheticLambda1.f$0 = str;
        flowTracing$$ExternalSyntheticLambda1.f$1 = function0;
        VarHandle.storeStoreFence();
        Object objAwaitClose = ProduceKt.awaitClose(producerScope, flowTracing$$ExternalSyntheticLambda1, suspendLambda);
        return objAwaitClose == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitClose : Unit.INSTANCE;
    }

    public static FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 tracedConflatedCallbackFlow(String str, Function2 function2) {
        return traceEmissionCount(FlowKt.buffer$default(FlowKt.callbackFlow(new C05541(str, function2, null)), -1, 2), str, true);
    }
}
