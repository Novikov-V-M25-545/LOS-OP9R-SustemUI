package okio;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeekSource implements Source {
    public final Buffer buffer;
    public boolean closed;
    public int expectedPos;
    public Segment expectedSegment;
    public long pos;
    public final BufferedSource upstream;

    public PeekSource(BufferedSource bufferedSource) {
        this.upstream = bufferedSource;
        Buffer buffer = bufferedSource.getBuffer();
        this.buffer = buffer;
        Segment segment = buffer.head;
        this.expectedSegment = segment;
        this.expectedPos = segment != null ? segment.pos : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.closed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r11 == r12.pos) goto L13;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(okio.Buffer r10, long r11) {
        /*
            r9 = this;
            boolean r11 = r9.closed
            if (r11 != 0) goto Lb5
            okio.Segment r11 = r9.expectedSegment
            if (r11 == 0) goto L20
            okio.Buffer r12 = r9.buffer
            okio.Segment r12 = r12.head
            if (r11 != r12) goto L18
            int r11 = r9.expectedPos
            r12.getClass()
            int r12 = r12.pos
            if (r11 != r12) goto L18
            goto L20
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L20:
            okio.BufferedSource r11 = r9.upstream
            long r0 = r9.pos
            r2 = 1
            long r0 = r0 + r2
            boolean r11 = r11.request(r0)
            if (r11 != 0) goto L30
            r9 = -1
            return r9
        L30:
            okio.Segment r11 = r9.expectedSegment
            if (r11 != 0) goto L40
            okio.Buffer r11 = r9.buffer
            okio.Segment r11 = r11.head
            if (r11 == 0) goto L40
            r9.expectedSegment = r11
            int r11 = r11.pos
            r9.expectedPos = r11
        L40:
            okio.Buffer r11 = r9.buffer
            long r11 = r11.size
            long r0 = r9.pos
            long r11 = r11 - r0
            r0 = 8192(0x2000, double:4.0474E-320)
            long r6 = java.lang.Math.min(r0, r11)
            okio.Buffer r11 = r9.buffer
            long r4 = r9.pos
            long r2 = r11.size
            okio.SegmentedByteString.checkOffsetAndCount(r2, r4, r6)
            r0 = 0
            int r12 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r12 != 0) goto L5d
            goto Laf
        L5d:
            long r2 = r10.size
            long r2 = r2 + r6
            r10.size = r2
            okio.Segment r11 = r11.head
        L64:
            r11.getClass()
            int r12 = r11.limit
            int r2 = r11.pos
            int r12 = r12 - r2
            long r2 = (long) r12
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 < 0) goto L75
            long r4 = r4 - r2
            okio.Segment r11 = r11.next
            goto L64
        L75:
            r2 = r6
        L76:
            int r12 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r12 <= 0) goto Laf
            r11.getClass()
            okio.Segment r12 = r11.sharedCopy()
            int r8 = r12.pos
            int r4 = (int) r4
            int r8 = r8 + r4
            r12.pos = r8
            int r4 = (int) r2
            int r8 = r8 + r4
            int r4 = r12.limit
            int r4 = java.lang.Math.min(r8, r4)
            r12.limit = r4
            okio.Segment r4 = r10.head
            if (r4 != 0) goto L9c
            r12.prev = r12
            r12.next = r12
            r10.head = r12
            goto La4
        L9c:
            okio.Segment r4 = r4.prev
            r4.getClass()
            r4.push(r12)
        La4:
            int r4 = r12.limit
            int r12 = r12.pos
            int r4 = r4 - r12
            long r4 = (long) r4
            long r2 = r2 - r4
            okio.Segment r11 = r11.next
            r4 = r0
            goto L76
        Laf:
            long r10 = r9.pos
            long r10 = r10 + r6
            r9.pos = r10
            return r6
        Lb5:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.PeekSource.read(okio.Buffer, long):long");
    }
}
