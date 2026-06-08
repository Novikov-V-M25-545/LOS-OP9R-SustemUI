package com.android.systemui.kairos;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class MutableEvents$emit$2$newEmit$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef $jobOrNull;
    final /* synthetic */ Object $value;
    int label;
    final /* synthetic */ MutableEvents this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableEvents$emit$2$newEmit$1(Ref$ObjectRef ref$ObjectRef, MutableEvents mutableEvents, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$jobOrNull = ref$ObjectRef;
        this.this$0 = mutableEvents;
        this.$value = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MutableEvents$emit$2$newEmit$1(this.$jobOrNull, this.this$0, this.$value, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutableEvents$emit$2$newEmit$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r6.awaitInternal(r5) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L30
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = r5.$jobOrNull
            java.lang.Object r6 = r6.element
            kotlinx.coroutines.Job r6 = (kotlinx.coroutines.Job) r6
            if (r6 == 0) goto L30
            r5.label = r3
            java.lang.Object r6 = r6.join(r5)
            if (r6 != r0) goto L30
            goto L53
        L30:
            kotlin.jvm.internal.Ref$ObjectRef r6 = r5.$jobOrNull
            r1 = 0
            r6.element = r1
            com.android.systemui.kairos.MutableEvents r6 = r5.this$0
            com.android.systemui.kairos.internal.Network r1 = r6.network
            java.lang.Object r3 = r5.$value
            com.android.systemui.kairos.MutableEvents$emit$2$newEmit$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.kairos.MutableEvents$emit$2$newEmit$1$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r6
            r4.f$1 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.CompletableDeferredImpl r6 = r1.transaction(r4)
            r5.label = r2
            java.lang.Object r5 = r6.awaitInternal(r5)
            if (r5 != r0) goto L54
        L53:
            return r0
        L54:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.MutableEvents$emit$2$newEmit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
