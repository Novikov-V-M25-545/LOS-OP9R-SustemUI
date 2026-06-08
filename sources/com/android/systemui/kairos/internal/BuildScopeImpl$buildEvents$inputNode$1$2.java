package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.util.NameData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BuildScopeImpl$buildEvents$inputNode$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $builder;
    final /* synthetic */ CoroutineScope $childScope;
    final /* synthetic */ Ref$ObjectRef $emitterAndScope;
    final /* synthetic */ NameData $nameData;
    final /* synthetic */ CoalescingMutableEvents $stopEmitter;
    final /* synthetic */ EvalScope $this_InputNode;
    int label;
    final /* synthetic */ BuildScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildScopeImpl$buildEvents$inputNode$1$2(EvalScope evalScope, BuildScopeImpl buildScopeImpl, CoroutineScope coroutineScope, NameData nameData, Function2 function2, Ref$ObjectRef ref$ObjectRef, CoalescingMutableEvents coalescingMutableEvents, Continuation continuation) {
        super(2, continuation);
        this.$this_InputNode = evalScope;
        this.this$0 = buildScopeImpl;
        this.$childScope = coroutineScope;
        this.$nameData = nameData;
        this.$builder = function2;
        this.$emitterAndScope = ref$ObjectRef;
        this.$stopEmitter = coalescingMutableEvents;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildScopeImpl$buildEvents$inputNode$1$2(this.$this_InputNode, this.this$0, this.$childScope, this.$nameData, this.$builder, this.$emitterAndScope, this.$stopEmitter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildScopeImpl$buildEvents$inputNode$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        if (((kotlinx.coroutines.Job) r11).join(r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5d
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L18:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L52
        L1c:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.kairos.internal.EvalScope r11 = r10.$this_InputNode
            com.android.systemui.kairos.internal.Network r11 = r11.getNetwork()
            com.android.systemui.kairos.internal.BuildScopeImpl r1 = r10.this$0
            kotlinx.coroutines.CoroutineScope r4 = r10.$childScope
            com.android.systemui.kairos.util.NameData r5 = r10.$nameData
            kotlin.jvm.functions.Function2 r6 = r10.$builder
            kotlin.jvm.internal.Ref$ObjectRef r7 = r10.$emitterAndScope
            com.android.systemui.kairos.CoalescingMutableEvents r8 = r10.$stopEmitter
            com.android.systemui.kairos.internal.BuildScopeImpl$buildEvents$inputNode$1$2$$ExternalSyntheticLambda0 r9 = new com.android.systemui.kairos.internal.BuildScopeImpl$buildEvents$inputNode$1$2$$ExternalSyntheticLambda0
            r9.<init>()
            r9.f$0 = r1
            r9.f$1 = r4
            r9.f$2 = r5
            r9.f$3 = r6
            r9.f$4 = r7
            r9.f$5 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.CompletableDeferredImpl r11 = r11.transaction(r9)
            r10.label = r3
            java.lang.Object r11 = r11.awaitInternal(r10)
            if (r11 != r0) goto L52
            goto L5c
        L52:
            kotlinx.coroutines.Job r11 = (kotlinx.coroutines.Job) r11
            r10.label = r2
            java.lang.Object r10 = r11.join(r10)
            if (r10 != r0) goto L5d
        L5c:
            return r0
        L5d:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.BuildScopeImpl$buildEvents$inputNode$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
