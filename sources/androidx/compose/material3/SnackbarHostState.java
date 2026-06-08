package androidx.compose.material3;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnackbarHostState {
    public ParcelableSnapshotMutableState currentSnackbarData$delegate;
    public MutexImpl mutex;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SnackbarDataImpl implements SnackbarData {
        public CancellableContinuationImpl continuation;
        public SnackbarVisualsWithIcon visuals;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SnackbarDataImpl.class != obj.getClass()) {
                return false;
            }
            SnackbarDataImpl snackbarDataImpl = (SnackbarDataImpl) obj;
            return Intrinsics.areEqual(this.visuals, snackbarDataImpl.visuals) && Intrinsics.areEqual(this.continuation, snackbarDataImpl.continuation);
        }

        public final int hashCode() {
            return this.continuation.hashCode() + (this.visuals.hashCode() * 31);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnackbarHostState$showSnackbar$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return SnackbarHostState.this.showSnackbar(null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        if (r9 == r2) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.compose.material3.SnackbarHostState] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showSnackbar(com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r7.currentSnackbarData$delegate
            boolean r1 = r9 instanceof androidx.compose.material3.SnackbarHostState.AnonymousClass2
            if (r1 == 0) goto L15
            r1 = r9
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r1 = (androidx.compose.material3.SnackbarHostState.AnonymousClass2) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r1 = new androidx.compose.material3.SnackbarHostState$showSnackbar$2
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L4f
            if (r3 == r5) goto L43
            if (r3 != r4) goto L3b
            java.lang.Object r7 = r1.L$2
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r7 = (androidx.compose.material3.SnackbarHostState.AnonymousClass2) r7
            java.lang.Object r7 = r1.L$1
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r1.L$0
            com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon r8 = (com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L39
            goto L8b
        L39:
            r8 = move-exception
            goto L94
        L3b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L43:
            java.lang.Object r7 = r1.L$1
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r1.L$0
            com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon r8 = (com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L61
        L4f:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.MutexImpl r7 = r7.mutex
            r1.L$0 = r8
            r1.L$1 = r7
            r1.label = r5
            java.lang.Object r9 = r7.lock(r1)
            if (r9 != r2) goto L61
            goto L8a
        L61:
            r1.L$0 = r8     // Catch: java.lang.Throwable -> L39
            r1.L$1 = r7     // Catch: java.lang.Throwable -> L39
            r1.L$2 = r1     // Catch: java.lang.Throwable -> L39
            r1.label = r4     // Catch: java.lang.Throwable -> L39
            kotlinx.coroutines.CancellableContinuationImpl r9 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> L39
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r1)     // Catch: java.lang.Throwable -> L39
            r9.<init>(r5, r1)     // Catch: java.lang.Throwable -> L39
            r9.initCancellability()     // Catch: java.lang.Throwable -> L39
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r1 = new androidx.compose.material3.SnackbarHostState$SnackbarDataImpl     // Catch: java.lang.Throwable -> L39
            r1.<init>()     // Catch: java.lang.Throwable -> L39
            r1.visuals = r8     // Catch: java.lang.Throwable -> L39
            r1.continuation = r9     // Catch: java.lang.Throwable -> L39
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L39
            r0.setValue(r1)     // Catch: java.lang.Throwable -> L39
            java.lang.Object r9 = r9.getResult()     // Catch: java.lang.Throwable -> L39
            if (r9 != r2) goto L8b
        L8a:
            return r2
        L8b:
            r0.setValue(r6)     // Catch: java.lang.Throwable -> L92
            r7.unlock(r6)
            return r9
        L92:
            r8 = move-exception
            goto L98
        L94:
            r0.setValue(r6)     // Catch: java.lang.Throwable -> L92
            throw r8     // Catch: java.lang.Throwable -> L92
        L98:
            r7.unlock(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarHostState.showSnackbar(com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
