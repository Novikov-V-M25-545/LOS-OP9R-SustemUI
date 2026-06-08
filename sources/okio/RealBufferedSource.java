package okio;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RealBufferedSource implements BufferedSource {
    public Buffer bufferField;
    public boolean closed;
    public Source source;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        Buffer buffer = this.bufferField;
        buffer.skip(buffer.size);
    }

    @Override // okio.BufferedSource
    public final Buffer getBuffer() {
        return this.bufferField;
    }

    public final long indexOfElement(ByteString byteString) {
        int i;
        int i2;
        long j;
        int i3;
        int i4;
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            Buffer buffer = this.bufferField;
            long j2 = 0;
            if (jMax < 0) {
                buffer.getClass();
                throw new IllegalArgumentException(("fromIndex < 0: " + jMax).toString());
            }
            Segment segment = buffer.head;
            if (segment == null) {
                j = -1;
            } else {
                long j3 = buffer.size;
                int i5 = 0;
                if (j3 - jMax < jMax) {
                    while (j3 > jMax) {
                        segment = segment.prev;
                        segment.getClass();
                        j3 -= (long) (segment.limit - segment.pos);
                    }
                    if (byteString.getSize$external__okio__android_common__okio_lib() == 2) {
                        byte bInternalGet$external__okio__android_common__okio_lib = byteString.internalGet$external__okio__android_common__okio_lib(0);
                        byte bInternalGet$external__okio__android_common__okio_lib2 = byteString.internalGet$external__okio__android_common__okio_lib(1);
                        long j4 = jMax;
                        while (j3 < buffer.size) {
                            byte[] bArr = segment.data;
                            i3 = (int) ((((long) segment.pos) + j4) - j3);
                            int i6 = segment.limit;
                            while (i3 < i6) {
                                byte b = bArr[i3];
                                if (b == bInternalGet$external__okio__android_common__okio_lib || b == bInternalGet$external__okio__android_common__okio_lib2) {
                                    i4 = segment.pos;
                                    j = ((long) (i3 - i4)) + j3;
                                    break;
                                }
                                i3++;
                            }
                            j4 = j3 + ((long) (segment.limit - segment.pos));
                            segment = segment.next;
                            segment.getClass();
                            j3 = j4;
                        }
                        j = -1;
                    } else {
                        byte[] bArrInternalArray$external__okio__android_common__okio_lib = byteString.internalArray$external__okio__android_common__okio_lib();
                        long j5 = jMax;
                        while (j3 < buffer.size) {
                            byte[] bArr2 = segment.data;
                            i3 = (int) ((((long) segment.pos) + j5) - j3);
                            int i7 = segment.limit;
                            while (i3 < i7) {
                                byte b2 = bArr2[i3];
                                int length = bArrInternalArray$external__okio__android_common__okio_lib.length;
                                for (int i8 = i5; i8 < length; i8++) {
                                    if (b2 == bArrInternalArray$external__okio__android_common__okio_lib[i8]) {
                                        i4 = segment.pos;
                                        j = ((long) (i3 - i4)) + j3;
                                        break;
                                    }
                                }
                                i3++;
                                i5 = 0;
                            }
                            j5 = ((long) (segment.limit - segment.pos)) + j3;
                            segment = segment.next;
                            segment.getClass();
                            j3 = j5;
                            i5 = 0;
                        }
                        j = -1;
                    }
                } else {
                    while (true) {
                        long j6 = ((long) (segment.limit - segment.pos)) + j2;
                        if (j6 > jMax) {
                            break;
                        }
                        segment = segment.next;
                        segment.getClass();
                        j2 = j6;
                    }
                    if (byteString.getSize$external__okio__android_common__okio_lib() == 2) {
                        byte bInternalGet$external__okio__android_common__okio_lib3 = byteString.internalGet$external__okio__android_common__okio_lib(0);
                        byte bInternalGet$external__okio__android_common__okio_lib4 = byteString.internalGet$external__okio__android_common__okio_lib(1);
                        long j7 = jMax;
                        while (j2 < buffer.size) {
                            byte[] bArr3 = segment.data;
                            i = (int) ((((long) segment.pos) + j7) - j2);
                            int i9 = segment.limit;
                            while (i < i9) {
                                byte b3 = bArr3[i];
                                if (b3 == bInternalGet$external__okio__android_common__okio_lib3 || b3 == bInternalGet$external__okio__android_common__okio_lib4) {
                                    i2 = segment.pos;
                                    j = ((long) (i - i2)) + j2;
                                    break;
                                }
                                i++;
                            }
                            j7 = ((long) (segment.limit - segment.pos)) + j2;
                            segment = segment.next;
                            segment.getClass();
                            j2 = j7;
                        }
                        j = -1;
                    } else {
                        int i10 = 0;
                        byte[] bArrInternalArray$external__okio__android_common__okio_lib2 = byteString.internalArray$external__okio__android_common__okio_lib();
                        long j8 = jMax;
                        while (j2 < buffer.size) {
                            byte[] bArr4 = segment.data;
                            i = (int) ((((long) segment.pos) + j8) - j2);
                            int i11 = segment.limit;
                            while (i < i11) {
                                byte b4 = bArr4[i];
                                int length2 = bArrInternalArray$external__okio__android_common__okio_lib2.length;
                                for (int i12 = i10; i12 < length2; i12++) {
                                    if (b4 == bArrInternalArray$external__okio__android_common__okio_lib2[i12]) {
                                        i2 = segment.pos;
                                        j = ((long) (i - i2)) + j2;
                                        break;
                                    }
                                }
                                i++;
                                i10 = 0;
                            }
                            j8 = ((long) (segment.limit - segment.pos)) + j2;
                            segment = segment.next;
                            segment.getClass();
                            j2 = j8;
                            i10 = 0;
                        }
                        j = -1;
                    }
                }
            }
            if (j != -1) {
                return j;
            }
            Buffer buffer2 = this.bufferField;
            long j9 = buffer2.size;
            if (this.source.read(buffer2, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j9);
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.closed;
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        Buffer buffer2 = this.bufferField;
        if (buffer2.size == 0 && this.source.read(buffer2, 8192L) == -1) {
            return -1L;
        }
        return this.bufferField.read(buffer, Math.min(8192L, this.bufferField.size));
    }

    @Override // okio.BufferedSource
    public final boolean request(long j) {
        Buffer buffer;
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        do {
            buffer = this.bufferField;
            if (buffer.size >= j) {
                return true;
            }
        } while (this.source.read(buffer, 8192L) != -1);
        return false;
    }

    public final String toString() {
        return "buffer(" + this.source + ")";
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        Buffer buffer = this.bufferField;
        if (buffer.size == 0 && this.source.read(buffer, 8192L) == -1) {
            return -1;
        }
        return this.bufferField.read(byteBuffer);
    }
}
