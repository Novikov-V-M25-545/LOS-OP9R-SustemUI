package com.android.app.displaylib;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DisplayRepositoryKt$pairwiseBy$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $this_pairwiseBy;
    final /* synthetic */ Function3 $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: renamed from: com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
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
                boolean r1 = r9 instanceof com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1 r1 = (com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1 r1 = new com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1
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
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRepositoryKt$pairwiseBy$1(Flow flow, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_pairwiseBy = flow;
        this.$transform = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplayRepositoryKt$pairwiseBy$1 displayRepositoryKt$pairwiseBy$1 = new DisplayRepositoryKt$pairwiseBy$1(this.$this_pairwiseBy, this.$transform, continuation);
        displayRepositoryKt$pairwiseBy$1.L$0 = obj;
        return displayRepositoryKt$pairwiseBy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplayRepositoryKt$pairwiseBy$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$previousValue = ref$ObjectRef;
            anonymousClass1.$noVal = obj2;
            anonymousClass1.$$this$flow = flowCollector;
            anonymousClass1.$transform = function3;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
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
