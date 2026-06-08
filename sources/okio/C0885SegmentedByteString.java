package okio;

/* JADX INFO: renamed from: okio.SegmentedByteString, reason: case insensitive filesystem */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class C0885SegmentedByteString extends ByteString {
    public transient int[] directory;
    public transient byte[][] segments;

    private final Object writeReplace() {
        return new ByteString(toByteArray());
    }

    @Override // okio.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        return byteString.getSize$external__okio__android_common__okio_lib() == getSize$external__okio__android_common__okio_lib() && rangeEquals(byteString, getSize$external__okio__android_common__okio_lib());
    }

    @Override // okio.ByteString
    public final int getSize$external__okio__android_common__okio_lib() {
        return this.directory[this.segments.length - 1];
    }

    @Override // okio.ByteString
    public final int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int length = this.segments.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.directory;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr = this.segments[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.hashCode = i3;
        return i3;
    }

    @Override // okio.ByteString
    public final String hex() {
        return new ByteString(toByteArray()).hex();
    }

    @Override // okio.ByteString
    public final byte[] internalArray$external__okio__android_common__okio_lib() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public final byte internalGet$external__okio__android_common__okio_lib(int i) {
        SegmentedByteString.checkOffsetAndCount(this.directory[this.segments.length - 1], i, 1L);
        int iSegment = okio.internal.SegmentedByteString.segment(this, i);
        int i2 = iSegment == 0 ? 0 : this.directory[iSegment - 1];
        int[] iArr = this.directory;
        byte[][] bArr = this.segments;
        return bArr[iSegment][(i - i2) + iArr[bArr.length + iSegment]];
    }

    @Override // okio.ByteString
    public final boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0 && i <= getSize$external__okio__android_common__okio_lib() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iSegment = okio.internal.SegmentedByteString.segment(this, i);
            while (i < i4) {
                int i5 = iSegment == 0 ? 0 : this.directory[iSegment - 1];
                int[] iArr = this.directory;
                int i6 = iArr[iSegment] - i5;
                int i7 = iArr[this.segments.length + iSegment];
                int iMin = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr2 = this.segments[iSegment];
                for (int i9 = 0; i9 < iMin; i9++) {
                    if (bArr2[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += iMin;
                i += iMin;
                iSegment++;
            }
            return true;
        }
        return false;
    }

    public final byte[] toByteArray() {
        byte[] bArr = new byte[getSize$external__okio__android_common__okio_lib()];
        int length = this.segments.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.directory;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            System.arraycopy(this.segments[i], i4, bArr, i3, (i4 + i6) - i4);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public final String toString() {
        return new ByteString(toByteArray()).toString();
    }

    @Override // okio.ByteString
    public final boolean rangeEquals(ByteString byteString, int i) {
        if (getSize$external__okio__android_common__okio_lib() - i >= 0) {
            int iSegment = okio.internal.SegmentedByteString.segment(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = iSegment == 0 ? 0 : this.directory[iSegment - 1];
                int[] iArr = this.directory;
                int i5 = iArr[iSegment] - i4;
                int i6 = iArr[this.segments.length + iSegment];
                int iMin = Math.min(i, i5 + i4) - i2;
                if (byteString.rangeEquals(i3, this.segments[iSegment], (i2 - i4) + i6, iMin)) {
                    i3 += iMin;
                    i2 += iMin;
                    iSegment++;
                }
            }
            return true;
        }
        return false;
    }
}
