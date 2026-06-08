package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LocalNetwork$activateSpec$2$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $$this$coroutineScope;
    final /* synthetic */ CoalescingMutableEvents $childEndSignal;
    final /* synthetic */ Ref$ObjectRef $completionHandle;
    final /* synthetic */ NameData $nameData;
    final /* synthetic */ Function1 $spec;
    Object L$0;
    int label;
    final /* synthetic */ LocalNetwork this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalNetwork$activateSpec$2$job$1(LocalNetwork localNetwork, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, CoalescingMutableEvents coalescingMutableEvents, NameData nameData, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = localNetwork;
        this.$completionHandle = ref$ObjectRef;
        this.$$this$coroutineScope = coroutineScope;
        this.$childEndSignal = coalescingMutableEvents;
        this.$nameData = nameData;
        this.$spec = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LocalNetwork$activateSpec$2$job$1(this.this$0, this.$completionHandle, this.$$this$coroutineScope, this.$childEndSignal, this.$nameData, this.$spec, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalNetwork$activateSpec$2$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        if (com.android.systemui.kairos.LocalNetwork.access$joinOrCancel(r1, (kotlinx.coroutines.Job) r11, r10) == r0) goto L15;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5e
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L19:
            java.lang.Object r1 = r10.L$0
            com.android.systemui.kairos.LocalNetwork r1 = (com.android.systemui.kairos.LocalNetwork) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L51
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.kairos.LocalNetwork r1 = r10.this$0
            com.android.systemui.kairos.internal.Network r11 = r1.network
            kotlinx.coroutines.CoroutineScope r5 = r10.$$this$coroutineScope
            com.android.systemui.kairos.CoalescingMutableEvents r6 = r10.$childEndSignal
            com.android.systemui.kairos.util.NameData r7 = r10.$nameData
            kotlin.jvm.functions.Function1 r8 = r10.$spec
            com.android.systemui.kairos.LocalNetwork$activateSpec$2$job$1$$ExternalSyntheticLambda0 r9 = new com.android.systemui.kairos.LocalNetwork$activateSpec$2$job$1$$ExternalSyntheticLambda0
            r9.<init>()
            r9.f$0 = r1
            r9.f$1 = r5
            r9.f$2 = r6
            r9.f$3 = r7
            r9.f$4 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.CompletableDeferredImpl r11 = r11.transaction(r9)
            r10.L$0 = r1
            r10.label = r4
            java.lang.Object r11 = r1.awaitOrCancel(r11, r10)
            if (r11 != r0) goto L51
            goto L5d
        L51:
            kotlinx.coroutines.Job r11 = (kotlinx.coroutines.Job) r11
            r10.L$0 = r2
            r10.label = r3
            java.lang.Object r11 = com.android.systemui.kairos.LocalNetwork.access$joinOrCancel(r1, r11, r10)
            if (r11 != r0) goto L5e
        L5d:
            return r0
        L5e:
            kotlin.jvm.internal.Ref$ObjectRef r10 = r10.$completionHandle
            java.lang.Object r10 = r10.element
            if (r10 != 0) goto L65
            goto L68
        L65:
            r2 = r10
            kotlinx.coroutines.DisposableHandle r2 = (kotlinx.coroutines.DisposableHandle) r2
        L68:
            r2.dispose()
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.LocalNetwork$activateSpec$2$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
