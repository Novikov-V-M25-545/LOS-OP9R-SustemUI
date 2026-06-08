package com.android.systemui.util.kotlin;

import androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FlowKt$slidingWindow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SystemClock $clock;
    final /* synthetic */ Flow $this_slidingWindow;
    final /* synthetic */ long $windowDuration;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProducerScope $$this$channelFlow;
        final /* synthetic */ ArrayDeque $buffer;
        final /* synthetic */ Mutex $bufferMutex;
        final /* synthetic */ SystemClock $clock;
        final /* synthetic */ Flow $this_slidingWindow;
        final /* synthetic */ long $windowDuration;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ ProducerScope $$this$channelFlow;
            public /* synthetic */ CoroutineScope $$this$coroutineScope;
            public /* synthetic */ ArrayDeque $buffer;
            public /* synthetic */ Mutex $bufferMutex;
            public /* synthetic */ SystemClock $clock;
            public /* synthetic */ Ref$ObjectRef $windowAdvancementJob;
            public /* synthetic */ long $windowDuration;

            /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C04862 extends SuspendLambda implements Function2 {
                final /* synthetic */ ProducerScope $$this$channelFlow;
                final /* synthetic */ ArrayDeque $buffer;
                final /* synthetic */ Mutex $bufferMutex;
                final /* synthetic */ SystemClock $clock;
                final /* synthetic */ long $windowDuration;
                int I$0;
                int I$1;
                int I$2;
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04862(Mutex mutex, ArrayDeque arrayDeque, SystemClock systemClock, long j, ProducerScope producerScope, Continuation continuation) {
                    super(2, continuation);
                    this.$bufferMutex = mutex;
                    this.$buffer = arrayDeque;
                    this.$clock = systemClock;
                    this.$windowDuration = j;
                    this.$$this$channelFlow = producerScope;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04862(this.$bufferMutex, this.$buffer, this.$clock, this.$windowDuration, this.$$this$channelFlow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04862) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:53:0x0199, code lost:
                
                    if (((kotlinx.coroutines.channels.ProducerCoroutine) r4)._channel.send(r6, r17) == r1) goto L54;
                 */
                /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[Catch: all -> 0x01b0, TRY_LEAVE, TryCatch #0 {all -> 0x01b0, blocks: (B:22:0x0091, B:25:0x0099), top: B:63:0x0091 }] */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00e1  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x0116  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x0157 A[Catch: all -> 0x0152, TryCatch #1 {all -> 0x0152, blocks: (B:39:0x0118, B:40:0x012a, B:42:0x0130, B:44:0x014a, B:48:0x0157, B:49:0x0166, B:51:0x016c, B:52:0x017a), top: B:65:0x0118 }] */
                /* JADX WARN: Removed duplicated region for block: B:56:0x019e  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0091 A[EXC_TOP_SPLITTER, PHI: r2 r5 r7 r8 r9 r11 r12
  0x0091: PHI (r2v4 com.android.systemui.util.time.SystemClock) = (r2v18 com.android.systemui.util.time.SystemClock), (r2v21 com.android.systemui.util.time.SystemClock) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r5v5 int) = (r5v6 int), (r5v0 int) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r7v11 int) = (r7v13 int), (r7v0 int) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r8v7 kotlin.time.Duration) = (r8v8 kotlin.time.Duration), (r8v0 kotlin.time.Duration) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r9v2 long) = (r9v6 long), (r9v7 long) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r11v2 kotlin.collections.ArrayDeque) = (r11v3 kotlin.collections.ArrayDeque), (r11v6 kotlin.collections.ArrayDeque) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r12v2 kotlinx.coroutines.sync.Mutex) = (r12v3 kotlinx.coroutines.sync.Mutex), (r12v5 kotlinx.coroutines.sync.Mutex) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0199 -> B:55:0x019c). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x019e -> B:55:0x019c). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 438
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1.AnonymousClass2.AnonymousClass1.C04862.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 316
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1.AnonymousClass2.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Flow flow, SystemClock systemClock, Mutex mutex, ArrayDeque arrayDeque, long j, ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.$this_slidingWindow = flow;
            this.$clock = systemClock;
            this.$bufferMutex = mutex;
            this.$buffer = arrayDeque;
            this.$windowDuration = j;
            this.$$this$channelFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_slidingWindow, this.$clock, this.$bufferMutex, this.$buffer, this.$windowDuration, this.$$this$channelFlow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(obj);
                Flow flow = this.$this_slidingWindow;
                SystemClock systemClock = this.$clock;
                Mutex mutex = this.$bufferMutex;
                ArrayDeque arrayDeque = this.$buffer;
                long j = this.$windowDuration;
                ProducerScope producerScope = this.$$this$channelFlow;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$windowAdvancementJob = ref$ObjectRefM;
                anonymousClass1.$clock = systemClock;
                anonymousClass1.$bufferMutex = mutex;
                anonymousClass1.$$this$coroutineScope = coroutineScope;
                anonymousClass1.$buffer = arrayDeque;
                anonymousClass1.$windowDuration = j;
                anonymousClass1.$$this$channelFlow = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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
    public FlowKt$slidingWindow$1(long j, SystemClock systemClock, Continuation continuation, Flow flow) {
        super(2, continuation);
        this.$windowDuration = j;
        this.$this_slidingWindow = flow;
        this.$clock = systemClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt$slidingWindow$1 flowKt$slidingWindow$1 = new FlowKt$slidingWindow$1(this.$windowDuration, this.$clock, continuation, this.$this_slidingWindow);
        flowKt$slidingWindow$1.L$0 = obj;
        return flowKt$slidingWindow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt$slidingWindow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$windowDuration;
            int i2 = Duration.$r8$clinit;
            if (j <= 0) {
                throw new IllegalArgumentException("Window duration must be positive");
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_slidingWindow, this.$clock, MutexKt.Mutex(false), new ArrayDeque(), this.$windowDuration, producerScope, null);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(this, anonymousClass2) == coroutineSingletons) {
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
