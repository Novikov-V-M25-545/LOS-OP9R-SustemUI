package com.android.systemui.security.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecurityRepositoryImpl$security$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SecurityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecurityRepositoryImpl$security$1(SecurityRepositoryImpl securityRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = securityRepositoryImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope r4, com.android.systemui.security.data.repository.SecurityRepositoryImpl r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1 r0 = (com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1 r0 = new com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$updateState$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r4 = r0.L$3
            kotlinx.coroutines.channels.SendChannel r4 = (kotlinx.coroutines.channels.SendChannel) r4
            java.lang.Object r5 = r0.L$2
            com.android.systemui.common.coroutine.ChannelExt r5 = (com.android.systemui.common.coroutine.ChannelExt) r5
            java.lang.Object r1 = r0.L$1
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r1 = (com.android.systemui.security.data.repository.SecurityRepositoryImpl) r1
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L37:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.policy.SecurityController r6 = r5.securityController
            kotlinx.coroutines.CoroutineDispatcher r5 = r5.bgDispatcher
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            com.android.systemui.common.coroutine.ChannelExt r2 = com.android.systemui.common.coroutine.ChannelExt.INSTANCE
            r0.L$2 = r2
            r0.L$3 = r4
            r0.label = r3
            java.lang.Object r6 = com.android.systemui.security.data.model.SecurityModel.Companion.create(r6, r5, r0)
            if (r6 != r1) goto L5a
            return r1
        L5a:
            r5 = r2
        L5b:
            java.lang.String r0 = "SecurityRepositoryImpl"
            com.android.systemui.common.coroutine.ChannelExt.trySendWithFailureLogging$default(r5, r4, r6, r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1.invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope, com.android.systemui.security.data.repository.SecurityRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SecurityRepositoryImpl$security$1 securityRepositoryImpl$security$1 = new SecurityRepositoryImpl$security$1(this.this$0, continuation);
        securityRepositoryImpl$security$1.L$0 = obj;
        return securityRepositoryImpl$security$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecurityRepositoryImpl$security$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r5) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L28
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            java.lang.Object r5 = r5.L$1
            com.android.systemui.statusbar.policy.SecurityController$SecurityControllerCallback r5 = (com.android.systemui.statusbar.policy.SecurityController.SecurityControllerCallback) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6b
        L18:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L20:
            java.lang.Object r2 = r5.L$1
            com.android.systemui.statusbar.policy.SecurityController$SecurityControllerCallback r2 = (com.android.systemui.statusbar.policy.SecurityController.SecurityControllerCallback) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L28:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$callback$1 r2 = new com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$callback$1
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r6 = r5.this$0
            r2.<init>()
            r2.$$this$conflatedCallbackFlow = r0
            r2.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.statusbar.policy.SecurityController r6 = r6.securityController
            com.android.systemui.statusbar.policy.SecurityControllerImpl r6 = (com.android.systemui.statusbar.policy.SecurityControllerImpl) r6
            r6.addCallback(r2)
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r6 = r5.this$0
            r5.L$0 = r0
            r5.L$1 = r2
            r5.label = r4
            java.lang.Object r6 = invokeSuspend$updateState(r0, r6, r5)
            if (r6 != r1) goto L4f
            goto L6a
        L4f:
            com.android.systemui.security.data.repository.SecurityRepositoryImpl r6 = r5.this$0
            com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r6
            r4.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = 0
            r5.L$0 = r6
            r5.L$1 = r6
            r5.label = r3
            java.lang.Object r5 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r5)
            if (r5 != r1) goto L6b
        L6a:
            return r1
        L6b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.security.data.repository.SecurityRepositoryImpl$security$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
