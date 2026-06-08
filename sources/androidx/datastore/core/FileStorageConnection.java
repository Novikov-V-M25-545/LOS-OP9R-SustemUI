package androidx.datastore.core;

import androidx.constraintlayout.widget.ConstraintSet;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FileStorageConnection implements Closeable {
    public AtomicBoolean closed;
    public SingleProcessCoordinator coordinator;
    public File file;
    public FileStorage$$ExternalSyntheticLambda1 onClose;
    public Serializer serializer;
    public MutexImpl transactionMutex;

    /* JADX INFO: renamed from: androidx.datastore.core.FileStorageConnection$readScope$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return FileStorageConnection.this.readScope(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.FileStorageConnection$writeScope$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05481(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return FileStorageConnection.this.writeScope(null, this);
        }
    }

    @Override // androidx.datastore.core.Closeable
    public final void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077 A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0078, blocks: (B:33:0x0077, B:43:0x008a, B:42:0x0087, B:39:0x0082), top: B:56:0x0022, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.datastore.core.FileStorageConnection] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object readScope(kotlin.jvm.functions.Function3 r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r7 = this;
            kotlinx.coroutines.sync.MutexImpl r0 = r7.transactionMutex
            boolean r1 = r9 instanceof androidx.datastore.core.FileStorageConnection.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r9
            androidx.datastore.core.FileStorageConnection$readScope$1 r1 = (androidx.datastore.core.FileStorageConnection.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.datastore.core.FileStorageConnection$readScope$1 r1 = new androidx.datastore.core.FileStorageConnection$readScope$1
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L3a
            if (r3 != r4) goto L32
            boolean r7 = r1.Z$0
            java.lang.Object r8 = r1.L$0
            androidx.datastore.core.Closeable r8 = (androidx.datastore.core.Closeable) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L30
            goto L69
        L30:
            r9 = move-exception
            goto L82
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.closed
            boolean r9 = r9.get()
            if (r9 != 0) goto L92
            boolean r9 = r0.tryLock()
            androidx.datastore.core.FileReadScope r3 = new androidx.datastore.core.FileReadScope     // Catch: java.lang.Throwable -> L8b
            java.io.File r6 = r7.file     // Catch: java.lang.Throwable -> L8b
            androidx.datastore.core.Serializer r7 = r7.serializer     // Catch: java.lang.Throwable -> L8b
            r3.<init>(r6, r7)     // Catch: java.lang.Throwable -> L8b
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L80
            r1.L$0 = r3     // Catch: java.lang.Throwable -> L80
            r1.Z$0 = r9     // Catch: java.lang.Throwable -> L80
            r1.label = r4     // Catch: java.lang.Throwable -> L80
            androidx.datastore.core.StorageConnectionKt$readData$2 r8 = (androidx.datastore.core.StorageConnectionKt$readData$2) r8     // Catch: java.lang.Throwable -> L80
            java.lang.Object r7 = r8.invoke(r3, r7, r1)     // Catch: java.lang.Throwable -> L80
            if (r7 != r2) goto L65
            return r2
        L65:
            r8 = r9
            r9 = r7
            r7 = r8
            r8 = r3
        L69:
            r8.close()     // Catch: java.lang.Throwable -> L6e
            r8 = r5
            goto L6f
        L6e:
            r8 = move-exception
        L6f:
            if (r8 != 0) goto L77
            if (r7 == 0) goto L76
            r0.unlock(r5)
        L76:
            return r9
        L77:
            throw r8     // Catch: java.lang.Throwable -> L78
        L78:
            r8 = move-exception
            r9 = r7
            goto L8c
        L7b:
            r8 = r9
            r9 = r7
            r7 = r8
            r8 = r3
            goto L82
        L80:
            r7 = move-exception
            goto L7b
        L82:
            r8.close()     // Catch: java.lang.Throwable -> L86
            goto L8a
        L86:
            r8 = move-exception
            kotlin.ExceptionsKt.addSuppressed(r9, r8)     // Catch: java.lang.Throwable -> L78
        L8a:
            throw r9     // Catch: java.lang.Throwable -> L78
        L8b:
            r8 = move-exception
        L8c:
            if (r9 == 0) goto L91
            r0.unlock(r5)
        L91:
            throw r8
        L92:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "StorageConnection has already been disposed."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileStorageConnection.readScope(kotlin.jvm.functions.Function3, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4 A[Catch: all -> 0x0112, IOException -> 0x0114, TRY_ENTER, TryCatch #1 {all -> 0x0112, blocks: (B:42:0x00d4, B:44:0x00da, B:45:0x00dc, B:48:0x00f1, B:49:0x0111, B:56:0x011e, B:63:0x012b, B:62:0x0128), top: B:77:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e A[Catch: all -> 0x0112, IOException -> 0x0114, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0112, blocks: (B:42:0x00d4, B:44:0x00da, B:45:0x00dc, B:48:0x00f1, B:49:0x0111, B:56:0x011e, B:63:0x012b, B:62:0x0128), top: B:77:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.File, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object writeScope(kotlin.jvm.functions.Function2 r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileStorageConnection.writeScope(kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
