package androidx.datastore.core;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RunOnce {
    public CompletableDeferredImpl didRun;
    public MutexImpl runMutex;

    /* JADX INFO: renamed from: androidx.datastore.core.RunOnce$runIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return RunOnce.this.runIfNeeded(this);
        }
    }

    public abstract Object doRun(ContinuationImpl continuationImpl);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object runIfNeeded(kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r9 = this;
            kotlinx.coroutines.CompletableDeferredImpl r0 = r9.didRun
            boolean r1 = r10 instanceof androidx.datastore.core.RunOnce.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r10
            androidx.datastore.core.RunOnce$runIfNeeded$1 r1 = (androidx.datastore.core.RunOnce.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.datastore.core.RunOnce$runIfNeeded$1 r1 = new androidx.datastore.core.RunOnce$runIfNeeded$1
            r1.<init>(r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r7 = 0
            if (r3 == 0) goto L46
            if (r3 == r5) goto L3d
            if (r3 != r4) goto L35
            java.lang.Object r9 = r1.L$0
            kotlinx.coroutines.sync.Mutex r9 = (kotlinx.coroutines.sync.Mutex) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L33
            goto L73
        L33:
            r10 = move-exception
            goto L7e
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            java.lang.Object r3 = r1.L$0
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r3
            goto L5d
        L46:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r0.isCompleted()
            if (r10 == 0) goto L50
            return r6
        L50:
            kotlinx.coroutines.sync.MutexImpl r10 = r9.runMutex
            r1.L$0 = r10
            r1.label = r5
            java.lang.Object r3 = r10.lock(r1)
            if (r3 != r2) goto L5d
            goto L71
        L5d:
            boolean r3 = r0.isCompleted()     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L67
            r10.unlock(r7)
            return r6
        L67:
            r1.L$0 = r10     // Catch: java.lang.Throwable -> L7a
            r1.label = r4     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r9 = r9.doRun(r1)     // Catch: java.lang.Throwable -> L7a
            if (r9 != r2) goto L72
        L71:
            return r2
        L72:
            r9 = r10
        L73:
            r0.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r6)     // Catch: java.lang.Throwable -> L33
            r9.unlock(r7)
            return r6
        L7a:
            r9 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
        L7e:
            r9.unlock(r7)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.RunOnce.runIfNeeded(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
