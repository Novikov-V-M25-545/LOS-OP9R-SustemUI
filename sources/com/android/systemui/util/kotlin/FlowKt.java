package com.android.systemui.util.kotlin;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$1;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.ChannelFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FlowKt {

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$pairwise$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, WithPrev.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new WithPrev(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$pairwise$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(3, WithPrev.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new WithPrev(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_pairwiseBy;
        final /* synthetic */ Function3 $transform;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C04831 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Object $noVal;
            public /* synthetic */ Ref$ObjectRef $previousValue;
            public /* synthetic */ Function3 $transform;

            /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
            
                if (r7.emit(r9, r1) != r2) goto L25;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    kotlin.jvm.internal.Ref$ObjectRef r0 = r7.$previousValue
                    boolean r1 = r9 instanceof com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r9
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1 r1 = (com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1 r1 = new com.android.systemui.util.kotlin.FlowKt$pairwiseBy$1$1$emit$1
                    r1.<init>(r7, r9)
                L1a:
                    java.lang.Object r9 = r1.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r3 = r1.label
                    r4 = 2
                    r5 = 1
                    if (r3 == 0) goto L41
                    if (r3 == r5) goto L37
                    if (r3 != r4) goto L2f
                    java.lang.Object r7 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r9)
                    r8 = r7
                    goto L72
                L2f:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L37:
                    java.lang.Object r7 = r1.L$1
                    kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                    java.lang.Object r8 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L64
                L41:
                    kotlin.ResultKt.throwOnFailure(r9)
                    java.lang.Object r9 = r0.element
                    java.lang.Object r3 = r7.$noVal
                    boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r3)
                    if (r9 != 0) goto L72
                    kotlinx.coroutines.flow.FlowCollector r9 = r7.$$this$flow
                    kotlin.jvm.functions.Function3 r7 = r7.$transform
                    java.lang.Object r3 = r0.element
                    r1.L$0 = r8
                    r1.L$1 = r9
                    r1.label = r5
                    java.lang.Object r7 = r7.invoke(r3, r8, r1)
                    if (r7 != r2) goto L61
                    goto L71
                L61:
                    r6 = r9
                    r9 = r7
                    r7 = r6
                L64:
                    r1.L$0 = r8
                    r3 = 0
                    r1.L$1 = r3
                    r1.label = r4
                    java.lang.Object r7 = r7.emit(r9, r1)
                    if (r7 != r2) goto L72
                L71:
                    return r2
                L72:
                    r0.element = r8
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.AnonymousClass1.C04831.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_pairwiseBy = flow;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_pairwiseBy, this.$transform, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = new Object();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = obj2;
                Flow flow = this.$this_pairwiseBy;
                Function3 function3 = this.$transform;
                C04831 c04831 = new C04831();
                c04831.$previousValue = ref$ObjectRef;
                c04831.$noVal = obj2;
                c04831.$$this$flow = flowCollector;
                c04831.$transform = function3;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (flow.collect(c04831, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Object $initialValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, Continuation continuation) {
            super(1, continuation);
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass2(this.$initialValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$initialValue;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08283 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $getInitialValue;
        final /* synthetic */ Flow $this_pairwiseBy;
        final /* synthetic */ Function3 $transform;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Ref$ObjectRef $previousValue;
            public /* synthetic */ Function3 $transform;

            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    kotlin.jvm.internal.Ref$ObjectRef r0 = r7.$previousValue
                    boolean r1 = r9 instanceof com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r9
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1 r1 = (com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1 r1 = new com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1$emit$1
                    r1.<init>(r7, r9)
                L1a:
                    java.lang.Object r9 = r1.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r3 = r1.label
                    r4 = 2
                    r5 = 1
                    if (r3 == 0) goto L40
                    if (r3 == r5) goto L36
                    if (r3 != r4) goto L2e
                    java.lang.Object r7 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L68
                L2e:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L36:
                    java.lang.Object r7 = r1.L$1
                    kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                    java.lang.Object r8 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L59
                L40:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlinx.coroutines.flow.FlowCollector r9 = r7.$$this$flow
                    kotlin.jvm.functions.Function3 r7 = r7.$transform
                    java.lang.Object r3 = r0.element
                    r1.L$0 = r8
                    r1.L$1 = r9
                    r1.label = r5
                    java.lang.Object r7 = r7.invoke(r3, r8, r1)
                    if (r7 != r2) goto L56
                    goto L66
                L56:
                    r6 = r9
                    r9 = r7
                    r7 = r6
                L59:
                    r1.L$0 = r8
                    r3 = 0
                    r1.L$1 = r3
                    r1.label = r4
                    java.lang.Object r7 = r7.emit(r9, r1)
                    if (r7 != r2) goto L67
                L66:
                    return r2
                L67:
                    r7 = r8
                L68:
                    r0.element = r7
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C08283.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08283(Function1 function1, Flow flow, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$getInitialValue = function1;
            this.$this_pairwiseBy = flow;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08283 c08283 = new C08283(this.$getInitialValue, this.$this_pairwiseBy, this.$transform, continuation);
            c08283.L$0 = obj;
            return c08283;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08283) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
        
            if (r7.collect(r2, r6) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L2c
                if (r2 == r4) goto L20
                if (r2 != r3) goto L18
                java.lang.Object r6 = r6.L$1
                kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref$ObjectRef) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L66
            L18:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L20:
                java.lang.Object r2 = r6.L$2
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
                java.lang.Object r4 = r6.L$1
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L2c:
                kotlin.jvm.internal.Ref$ObjectRef r2 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r7)
                kotlin.jvm.functions.Function1 r7 = r6.$getInitialValue
                r6.L$0 = r0
                r6.L$1 = r2
                r6.L$2 = r2
                r6.label = r4
                java.lang.Object r7 = r7.invoke(r6)
                if (r7 != r1) goto L41
                goto L65
            L41:
                r4 = r2
            L42:
                r2.element = r7
                kotlinx.coroutines.flow.Flow r7 = r6.$this_pairwiseBy
                com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1 r2 = new com.android.systemui.util.kotlin.FlowKt$pairwiseBy$3$1
                kotlin.jvm.functions.Function3 r5 = r6.$transform
                r2.<init>()
                r2.$$this$flow = r0
                r2.$transform = r5
                r2.$previousValue = r4
                java.lang.invoke.VarHandle.storeStoreFence()
                r0 = 0
                r6.L$0 = r0
                r6.L$1 = r0
                r6.L$2 = r0
                r6.label = r3
                java.lang.Object r6 = r7.collect(r2, r6)
                if (r6 != r1) goto L66
            L65:
                return r1
            L66:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C08283.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$sample$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08291 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $other;
        final /* synthetic */ Flow $this_sample;
        final /* synthetic */ Function3 $transform;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$sample$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04841 extends SuspendLambda implements Function2 {
            final /* synthetic */ FlowCollector $$this$flow;
            final /* synthetic */ Flow $other;
            final /* synthetic */ Flow $this_sample;
            final /* synthetic */ Function3 $transform;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$sample$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C04851 implements FlowCollector {
                public /* synthetic */ FlowCollector $$this$flow;
                public /* synthetic */ Object $noVal;
                public /* synthetic */ AtomicReference $sampledRef;
                public /* synthetic */ Function3 $transform;

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1 r0 = (com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1 r0 = new com.android.systemui.util.kotlin.FlowKt$sample$1$1$1$emit$1
                        r0.<init>(r7, r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        kotlin.Unit r3 = kotlin.Unit.INSTANCE
                        r4 = 2
                        r5 = 1
                        r6 = 0
                        if (r2 == 0) goto L3d
                        if (r2 == r5) goto L35
                        if (r2 != r4) goto L2d
                        kotlin.ResultKt.throwOnFailure(r9)
                        return r3
                    L2d:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L35:
                        java.lang.Object r7 = r0.L$2
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L62
                    L3d:
                        kotlin.ResultKt.throwOnFailure(r9)
                        java.util.concurrent.atomic.AtomicReference r9 = r7.$sampledRef
                        java.lang.Object r9 = r9.get()
                        java.lang.Object r2 = r7.$noVal
                        boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
                        if (r2 != 0) goto L71
                        kotlinx.coroutines.flow.FlowCollector r2 = r7.$$this$flow
                        kotlin.jvm.functions.Function3 r7 = r7.$transform
                        r0.L$0 = r6
                        r0.L$1 = r6
                        r0.L$2 = r2
                        r0.label = r5
                        java.lang.Object r9 = r7.invoke(r8, r9, r0)
                        if (r9 != r1) goto L61
                        goto L70
                    L61:
                        r7 = r2
                    L62:
                        r0.L$0 = r6
                        r0.L$1 = r6
                        r0.L$2 = r6
                        r0.label = r4
                        java.lang.Object r7 = r7.emit(r9, r0)
                        if (r7 != r1) goto L71
                    L70:
                        return r1
                    L71:
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C08291.C04841.C04851.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04841(Flow flow, Flow flow2, FlowCollector flowCollector, Function3 function3, Continuation continuation) {
                super(2, continuation);
                this.$this_sample = flow;
                this.$other = flow2;
                this.$$this$flow = flowCollector;
                this.$transform = function3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04841 c04841 = new C04841(this.$this_sample, this.$other, this.$$this$flow, this.$transform, continuation);
                c04841.L$0 = obj;
                return c04841;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Job job;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = new Object();
                    AtomicReference atomicReference = new AtomicReference(obj2);
                    Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, Dispatchers.Unconfined, null, new FlowKt$sample$1$1$job$1(this.$other, atomicReference, null), 5);
                    Flow flow = this.$this_sample;
                    FlowCollector flowCollector = this.$$this$flow;
                    Function3 function3 = this.$transform;
                    C04851 c04851 = new C04851();
                    c04851.$sampledRef = atomicReference;
                    c04851.$noVal = obj2;
                    c04851.$$this$flow = flowCollector;
                    c04851.$transform = function3;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = jobLaunchTraced$default;
                    this.label = 1;
                    if (flow.collect(c04851, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    job = jobLaunchTraced$default;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    job = (Job) this.L$3;
                    ResultKt.throwOnFailure(obj);
                }
                job.cancel(null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08291(Flow flow, Flow flow2, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_sample = flow;
            this.$other = flow2;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08291 c08291 = new C08291(this.$this_sample, this.$other, this.$transform, continuation);
            c08291.L$0 = obj;
            return c08291;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08291) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C04841 c04841 = new C04841(this.$this_sample, this.$other, flowCollector, this.$transform, null);
                this.L$0 = null;
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(this, c04841) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$sample$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08302 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C08302 c08302 = new C08302(3, (Continuation) obj3);
            c08302.L$0 = obj2;
            return c08302.invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08311 extends SuspendLambda implements Function2 {
        final /* synthetic */ SystemClock $clock;
        final /* synthetic */ long $periodMs;
        final /* synthetic */ Flow $this_throttle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04871 extends SuspendLambda implements Function2 {
            final /* synthetic */ ProducerScope $$this$channelFlow;
            final /* synthetic */ SystemClock $clock;
            final /* synthetic */ long $periodMs;
            final /* synthetic */ Flow $this_throttle;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C04881 implements FlowCollector {
                public /* synthetic */ ProducerScope $$this$channelFlow;
                public /* synthetic */ CoroutineScope $$this$coroutineScope;
                public /* synthetic */ SystemClock $clock;
                public /* synthetic */ Ref$ObjectRef $delayJob;
                public /* synthetic */ CoroutineScope $outerScope;
                public /* synthetic */ long $periodMs;
                public /* synthetic */ Ref$LongRef $previousEmitTimeMs;
                public /* synthetic */ Ref$ObjectRef $sendJob;

                /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04891 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ProducerScope $$this$channelFlow;
                    final /* synthetic */ SystemClock $clock;
                    final /* synthetic */ Object $it;
                    final /* synthetic */ CoroutineScope $outerScope;
                    final /* synthetic */ Ref$LongRef $previousEmitTimeMs;
                    final /* synthetic */ Ref$ObjectRef $sendJob;
                    final /* synthetic */ long $timeUntilNextEmit;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.FlowKt$throttle$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    final class C04901 extends SuspendLambda implements Function2 {
                        final /* synthetic */ ProducerScope $$this$channelFlow;
                        final /* synthetic */ SystemClock $clock;
                        final /* synthetic */ Object $it;
                        final /* synthetic */ Ref$LongRef $previousEmitTimeMs;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C04901(ProducerScope producerScope, Object obj, Ref$LongRef ref$LongRef, SystemClock systemClock, Continuation continuation) {
                            super(2, continuation);
                            this.$$this$channelFlow = producerScope;
                            this.$it = obj;
                            this.$previousEmitTimeMs = ref$LongRef;
                            this.$clock = systemClock;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C04901(this.$$this$channelFlow, this.$it, this.$previousEmitTimeMs, this.$clock, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C04901) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                ProducerScope producerScope = this.$$this$channelFlow;
                                Object obj2 = this.$it;
                                this.label = 1;
                                if (((ProducerCoroutine) producerScope)._channel.send(obj2, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            Ref$LongRef ref$LongRef = this.$previousEmitTimeMs;
                            ((SystemClockImpl) this.$clock).getClass();
                            ref$LongRef.element = android.os.SystemClock.elapsedRealtime();
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04891(long j, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, ProducerScope producerScope, Object obj, Ref$LongRef ref$LongRef, SystemClock systemClock, Continuation continuation) {
                        super(2, continuation);
                        this.$timeUntilNextEmit = j;
                        this.$sendJob = ref$ObjectRef;
                        this.$outerScope = coroutineScope;
                        this.$$this$channelFlow = producerScope;
                        this.$it = obj;
                        this.$previousEmitTimeMs = ref$LongRef;
                        this.$clock = systemClock;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04891(this.$timeUntilNextEmit, this.$sendJob, this.$outerScope, this.$$this$channelFlow, this.$it, this.$previousEmitTimeMs, this.$clock, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            long j = this.$timeUntilNextEmit;
                            this.label = 1;
                            if (DelayKt.delay(j, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.$sendJob.element = CoroutineTracingKt.launchTraced$default(this.$outerScope, null, null, CoroutineStart.UNDISPATCHED, new C04901(this.$$this$channelFlow, this.$it, this.$previousEmitTimeMs, this.$clock, null), 3);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r25, kotlin.coroutines.Continuation r26) {
                    /*
                        Method dump skipped, instruction units count: 203
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt.C08311.C04871.C04881.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04871(Flow flow, SystemClock systemClock, long j, ProducerScope producerScope, Continuation continuation) {
                super(2, continuation);
                this.$this_throttle = flow;
                this.$clock = systemClock;
                this.$periodMs = j;
                this.$$this$channelFlow = producerScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04871 c04871 = new C04871(this.$this_throttle, this.$clock, this.$periodMs, this.$$this$channelFlow, continuation);
                c04871.L$0 = obj;
                return c04871;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04871) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref$LongRef ref$LongRef = new Ref$LongRef();
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    Flow flow = this.$this_throttle;
                    SystemClock systemClock = this.$clock;
                    long j = this.$periodMs;
                    ProducerScope producerScope = this.$$this$channelFlow;
                    C04881 c04881 = new C04881();
                    c04881.$delayJob = ref$ObjectRef;
                    c04881.$sendJob = ref$ObjectRef2;
                    c04881.$clock = systemClock;
                    c04881.$previousEmitTimeMs = ref$LongRef;
                    c04881.$periodMs = j;
                    c04881.$$this$coroutineScope = coroutineScope;
                    c04881.$$this$channelFlow = producerScope;
                    c04881.$outerScope = coroutineScope;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 1;
                    if (flow.collect(c04881, this) == coroutineSingletons) {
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
        public C08311(long j, SystemClock systemClock, Continuation continuation, Flow flow) {
            super(2, continuation);
            this.$this_throttle = flow;
            this.$clock = systemClock;
            this.$periodMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            Flow flow = this.$this_throttle;
            C08311 c08311 = new C08311(this.$periodMs, this.$clock, continuation, flow);
            c08311.L$0 = obj;
            return c08311;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08311) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C04871 c04871 = new C04871(this.$this_throttle, this.$clock, this.$periodMs, producerScope, null);
                this.L$0 = null;
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(this, c04871) == coroutineSingletons) {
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

    public static final FlowKt$onSubscriberAdded$$inlined$map$1 onSubscriberAdded(MutableSharedFlow mutableSharedFlow) {
        SafeFlow safeFlowPairwiseBy = pairwiseBy((Flow) mutableSharedFlow.getSubscriptionCount(), (Object) 0, (Function3) AnonymousClass6.INSTANCE);
        FlowKt$onSubscriberAdded$$inlined$map$1 flowKt$onSubscriberAdded$$inlined$map$1 = new FlowKt$onSubscriberAdded$$inlined$map$1(1);
        flowKt$onSubscriberAdded$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowPairwiseBy;
        VarHandle.storeStoreFence();
        FlowKt$onSubscriberAdded$$inlined$map$1 flowKt$onSubscriberAdded$$inlined$map$12 = new FlowKt$onSubscriberAdded$$inlined$map$1(0);
        flowKt$onSubscriberAdded$$inlined$map$12.$this_unsafeTransform$inlined = flowKt$onSubscriberAdded$$inlined$map$1;
        VarHandle.storeStoreFence();
        return flowKt$onSubscriberAdded$$inlined$map$12;
    }

    public static final SafeFlow pairwise(Flow flow) {
        return pairwiseBy(flow, AnonymousClass3.INSTANCE);
    }

    public static final SafeFlow pairwiseBy(Flow flow, Function3 function3) {
        return kotlinx.coroutines.flow.FlowKt.flow(new AnonymousClass1(flow, function3, null));
    }

    public static final SafeFlow sample(Flow flow, Flow flow2, Function3 function3) {
        return kotlinx.coroutines.flow.FlowKt.flow(new C08291(flow, flow2, function3, null));
    }

    /* JADX INFO: renamed from: slidingWindow-8Mi8wO0, reason: not valid java name */
    public static final ChannelFlowBuilder m2600slidingWindow8Mi8wO0(PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1, long j, SystemClock systemClock) {
        return new ChannelFlowBuilder(new FlowKt$slidingWindow$1(j, systemClock, null, posturingInteractor$special$$inlined$map$1), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final ChannelFlowBuilder throttle(Flow flow, long j, SystemClock systemClock) {
        return new ChannelFlowBuilder(new C08311(j, systemClock, null, flow), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final SafeFlow pairwise(Flow flow, Object obj) {
        return pairwiseBy(flow, obj, AnonymousClass6.INSTANCE);
    }

    public static final SafeFlow pairwiseBy(Flow flow, Object obj, Function3 function3) {
        return pairwiseBy(flow, (Function1) new AnonymousClass2(obj, null), function3);
    }

    public static final SafeFlow sample(Flow flow, Flow flow2) {
        return sample(flow, flow2, new C08302(3, null));
    }

    public static final SafeFlow pairwiseBy(Flow flow, Function1 function1, Function3 function3) {
        return kotlinx.coroutines.flow.FlowKt.flow(new C08283(function1, flow, function3, null));
    }
}
