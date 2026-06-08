package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InputStreamSource implements Source {
    public InputStream input;
    public Timeout timeout;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.input.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(okio.Buffer r5, long r6) throws java.io.IOException {
        /*
            r4 = this;
            r6 = 1
            java.lang.Thread r7 = java.lang.Thread.currentThread()     // Catch: java.lang.AssertionError -> L38
            boolean r7 = r7.isInterrupted()     // Catch: java.lang.AssertionError -> L38
            if (r7 != 0) goto L49
            okio.Segment r7 = r5.writableSegment$external__okio__android_common__okio_lib(r6)     // Catch: java.lang.AssertionError -> L38
            int r0 = r7.limit     // Catch: java.lang.AssertionError -> L38
            int r0 = 8192 - r0
            long r0 = (long) r0     // Catch: java.lang.AssertionError -> L38
            r2 = 8192(0x2000, double:4.0474E-320)
            long r0 = java.lang.Math.min(r2, r0)     // Catch: java.lang.AssertionError -> L38
            int r0 = (int) r0     // Catch: java.lang.AssertionError -> L38
            java.io.InputStream r4 = r4.input     // Catch: java.lang.AssertionError -> L38
            byte[] r1 = r7.data     // Catch: java.lang.AssertionError -> L38
            int r2 = r7.limit     // Catch: java.lang.AssertionError -> L38
            int r4 = r4.read(r1, r2, r0)     // Catch: java.lang.AssertionError -> L38
            r0 = -1
            if (r4 != r0) goto L3d
            int r4 = r7.pos     // Catch: java.lang.AssertionError -> L38
            int r0 = r7.limit     // Catch: java.lang.AssertionError -> L38
            if (r4 != r0) goto L3a
            okio.Segment r4 = r7.pop()     // Catch: java.lang.AssertionError -> L38
            r5.head = r4     // Catch: java.lang.AssertionError -> L38
            okio.SegmentPool.recycle(r7)     // Catch: java.lang.AssertionError -> L38
            goto L3a
        L38:
            r4 = move-exception
            goto L51
        L3a:
            r4 = -1
            return r4
        L3d:
            int r0 = r7.limit     // Catch: java.lang.AssertionError -> L38
            int r0 = r0 + r4
            r7.limit = r0     // Catch: java.lang.AssertionError -> L38
            long r0 = r5.size     // Catch: java.lang.AssertionError -> L38
            long r2 = (long) r4     // Catch: java.lang.AssertionError -> L38
            long r0 = r0 + r2
            r5.size = r0     // Catch: java.lang.AssertionError -> L38
            return r2
        L49:
            java.io.InterruptedIOException r4 = new java.io.InterruptedIOException     // Catch: java.lang.AssertionError -> L38
            java.lang.String r5 = "interrupted"
            r4.<init>(r5)     // Catch: java.lang.AssertionError -> L38
            throw r4     // Catch: java.lang.AssertionError -> L38
        L51:
            int r5 = okio.Okio__JvmOkioKt.$r8$clinit
            java.lang.Throwable r5 = r4.getCause()
            r7 = 0
            if (r5 == 0) goto L6b
            java.lang.String r5 = r4.getMessage()
            if (r5 == 0) goto L67
            java.lang.String r0 = "getsockname failed"
            boolean r5 = kotlin.text.StringsKt.contains(r5, r0, r7)
            goto L68
        L67:
            r5 = r7
        L68:
            if (r5 == 0) goto L6b
            goto L6c
        L6b:
            r6 = r7
        L6c:
            if (r6 == 0) goto L74
            java.io.IOException r5 = new java.io.IOException
            r5.<init>(r4)
            throw r5
        L74:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.InputStreamSource.read(okio.Buffer, long):long");
    }

    public final String toString() {
        return "source(" + this.input + ")";
    }
}
