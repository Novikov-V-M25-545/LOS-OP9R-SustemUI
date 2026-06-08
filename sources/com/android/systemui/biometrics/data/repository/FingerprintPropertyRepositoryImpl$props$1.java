package com.android.systemui.biometrics.data.repository;

import android.hardware.fingerprint.FingerprintManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FingerprintPropertyRepositoryImpl$props$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FingerprintPropertyRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FingerprintPropertyRepositoryImpl$props$1$callback$1 $callback;
        int label;
        final /* synthetic */ FingerprintPropertyRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, FingerprintPropertyRepositoryImpl$props$1$callback$1 fingerprintPropertyRepositoryImpl$props$1$callback$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fingerprintPropertyRepositoryImpl;
            this.$callback = fingerprintPropertyRepositoryImpl$props$1$callback$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FingerprintManager fingerprintManager = this.this$0.fingerprintManager;
            if (fingerprintManager == null) {
                return null;
            }
            fingerprintManager.addAuthenticatorsRegisteredCallback(this.$callback);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FingerprintPropertyRepositoryImpl$props$1(FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fingerprintPropertyRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FingerprintPropertyRepositoryImpl$props$1 fingerprintPropertyRepositoryImpl$props$1 = new FingerprintPropertyRepositoryImpl$props$1(this.this$0, continuation);
        fingerprintPropertyRepositoryImpl$props$1.L$0 = obj;
        return fingerprintPropertyRepositoryImpl$props$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FingerprintPropertyRepositoryImpl$props$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r9, r8) == r1) goto L15;
     */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r8 = r8.L$1
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1 r8 = (com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L21:
            java.lang.Object r2 = r8.L$1
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1 r2 = (com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L47
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1 r9 = new com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1
            r9.<init>()
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl r2 = r8.this$0
            kotlinx.coroutines.CoroutineDispatcher r6 = r2.backgroundDispatcher
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$1 r7 = new com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$1
            r7.<init>(r2, r9, r5)
            r8.L$0 = r0
            r8.L$1 = r5
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r8)
            if (r9 != r1) goto L47
            goto L58
        L47:
            com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4 r9 = new com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4
            r9.<init>()
            r8.L$0 = r5
            r8.L$1 = r5
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r9, r8)
            if (r8 != r1) goto L59
        L58:
            return r1
        L59:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
