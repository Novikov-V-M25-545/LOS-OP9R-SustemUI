package kotlinx.coroutines;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CancellableContinuationKt {
    public static final void disposeOnCancellation(CancellableContinuationImpl cancellableContinuationImpl, DisposableHandle disposableHandle) {
        DisposeOnCancel disposeOnCancel = new DisposeOnCancel();
        disposeOnCancel.handle = disposableHandle;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellationImpl(disposeOnCancel);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        r0 = r3._state.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if ((r0 instanceof kotlinx.coroutines.CompletedContinuation) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (((kotlinx.coroutines.CompletedContinuation) r0).idempotentResume == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        r3.detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r3._decisionAndIndex.value = 536870911;
        r3._state.value = kotlinx.coroutines.Active.INSTANCE;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r4 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        return new kotlinx.coroutines.CancellableContinuationImpl(2, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlinx.coroutines.CancellableContinuationImpl getOrCreateCancellableContinuation(kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.internal.DispatchedContinuation
            if (r0 != 0) goto Lb
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            r1 = 1
            r0.<init>(r1, r7)
            return r0
        Lb:
            r0 = r7
            kotlinx.coroutines.internal.DispatchedContinuation r0 = (kotlinx.coroutines.internal.DispatchedContinuation) r0
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.internal.DispatchedContinuationKt.REUSABLE_CLAIMED
            kotlinx.atomicfu.AtomicRef r2 = r0._reusableCancellableContinuation
        L12:
            java.lang.Object r3 = r2.value
            r4 = 0
            if (r3 != 0) goto L1d
            kotlinx.atomicfu.AtomicRef r0 = r0._reusableCancellableContinuation
            r0.value = r1
            r3 = r4
            goto L30
        L1d:
            boolean r5 = r3 instanceof kotlinx.coroutines.CancellableContinuationImpl
            if (r5 == 0) goto L5d
            kotlinx.atomicfu.AtomicRef r5 = r0._reusableCancellableContinuation
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = kotlinx.atomicfu.AtomicRef.FU
            boolean r5 = r6.compareAndSet(r5, r3, r1)
            if (r5 == 0) goto L12
            kotlinx.coroutines.CancellableContinuationImpl r3 = (kotlinx.coroutines.CancellableContinuationImpl) r3
        L30:
            if (r3 == 0) goto L56
            kotlinx.atomicfu.AtomicRef r0 = r3._state
            java.lang.Object r0 = r0.value
            boolean r1 = r0 instanceof kotlinx.coroutines.CompletedContinuation
            if (r1 == 0) goto L44
            kotlinx.coroutines.CompletedContinuation r0 = (kotlinx.coroutines.CompletedContinuation) r0
            java.lang.Object r0 = r0.idempotentResume
            if (r0 == 0) goto L44
            r3.detachChild$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            goto L52
        L44:
            kotlinx.atomicfu.AtomicInt r0 = r3._decisionAndIndex
            r1 = 536870911(0x1fffffff, float:1.0842021E-19)
            r0.value = r1
            kotlinx.atomicfu.AtomicRef r0 = r3._state
            kotlinx.coroutines.Active r1 = kotlinx.coroutines.Active.INSTANCE
            r0.value = r1
            r4 = r3
        L52:
            if (r4 != 0) goto L55
            goto L56
        L55:
            return r4
        L56:
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            r1 = 2
            r0.<init>(r1, r7)
            return r0
        L5d:
            if (r3 == r1) goto L12
            boolean r4 = r3 instanceof java.lang.Throwable
            if (r4 == 0) goto L64
            goto L12
        L64:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Inconsistent state "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(kotlin.coroutines.Continuation):kotlinx.coroutines.CancellableContinuationImpl");
    }
}
