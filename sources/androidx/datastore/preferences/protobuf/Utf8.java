package androidx.datastore.preferences.protobuf;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Utf8 {
    public static final SafeProcessor processor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SafeProcessor {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ SafeProcessor(int i) {
            this.$r8$classId = i;
        }

        public static boolean isNotTrailingByte(byte b) {
            return b > -65;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String decodeUtf8(byte[] r10, int r11, int r12) {
            /*
                Method dump skipped, instruction units count: 352
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.SafeProcessor.decodeUtf8(byte[], int, int):java.lang.String");
        }

        public final int encodeUtf8(String str, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            char cCharAt;
            long j;
            long j2;
            long j3;
            int i5;
            char cCharAt2;
            switch (this.$r8$classId) {
                case 0:
                    int length = str.length();
                    int i6 = i2 + i;
                    int i7 = 0;
                    while (i7 < length && (i4 = i7 + i) < i6 && (cCharAt = str.charAt(i7)) < 128) {
                        bArr[i4] = (byte) cCharAt;
                        i7++;
                    }
                    if (i7 == length) {
                        return i + length;
                    }
                    int i8 = i + i7;
                    while (i7 < length) {
                        char cCharAt3 = str.charAt(i7);
                        if (cCharAt3 < 128 && i8 < i6) {
                            bArr[i8] = (byte) cCharAt3;
                            i8++;
                        } else if (cCharAt3 < 2048 && i8 <= i6 - 2) {
                            int i9 = i8 + 1;
                            bArr[i8] = (byte) ((cCharAt3 >>> 6) | 960);
                            i8 += 2;
                            bArr[i9] = (byte) ((cCharAt3 & '?') | 128);
                        } else {
                            if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i8 > i6 - 3) {
                                if (i8 > i6 - 4) {
                                    if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i7 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i3)))) {
                                        throw new UnpairedSurrogateException(i7, length);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i8);
                                }
                                int i10 = i7 + 1;
                                if (i10 != str.length()) {
                                    char cCharAt4 = str.charAt(i10);
                                    if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                        int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                        bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                                        bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        int i11 = i8 + 3;
                                        bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i8 += 4;
                                        bArr[i11] = (byte) ((codePoint & 63) | 128);
                                        i7 = i10;
                                    } else {
                                        i7 = i10;
                                    }
                                }
                                throw new UnpairedSurrogateException(i7 - 1, length);
                            }
                            bArr[i8] = (byte) ((cCharAt3 >>> '\f') | 480);
                            int i12 = i8 + 2;
                            bArr[i8 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                            i8 += 3;
                            bArr[i12] = (byte) ((cCharAt3 & '?') | 128);
                        }
                        i7++;
                    }
                    return i8;
                default:
                    long j4 = i;
                    long j5 = ((long) i2) + j4;
                    int length2 = str.length();
                    if (length2 > i2 || bArr.length - i2 < i) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i + i2));
                    }
                    int i13 = 0;
                    while (true) {
                        j = 1;
                        if (i13 < length2 && (cCharAt2 = str.charAt(i13)) < 128) {
                            UnsafeUtil.putByte(bArr, j4, (byte) cCharAt2);
                            i13++;
                            j4 = 1 + j4;
                        }
                    }
                    if (i13 != length2) {
                        while (i13 < length2) {
                            char cCharAt5 = str.charAt(i13);
                            if (cCharAt5 < 128 && j4 < j5) {
                                UnsafeUtil.putByte(bArr, j4, (byte) cCharAt5);
                                j3 = j5;
                                j2 = j;
                                j4 += j;
                            } else if (cCharAt5 >= 2048 || j4 > j5 - 2) {
                                j2 = j;
                                if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j4 > j5 - 3) {
                                    j3 = j5;
                                    if (j4 > j3 - 4) {
                                        if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i5 = i13 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i5)))) {
                                            throw new UnpairedSurrogateException(i13, length2);
                                        }
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j4);
                                    }
                                    int i14 = i13 + 1;
                                    if (i14 != length2) {
                                        char cCharAt6 = str.charAt(i14);
                                        if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                            int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                            UnsafeUtil.putByte(bArr, j4, (byte) ((codePoint2 >>> 18) | 240));
                                            UnsafeUtil.putByte(bArr, j4 + j2, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                            long j6 = j4 + 3;
                                            UnsafeUtil.putByte(bArr, j4 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                            j4 += 4;
                                            UnsafeUtil.putByte(bArr, j6, (byte) ((codePoint2 & 63) | 128));
                                            i13 = i14;
                                        } else {
                                            i13 = i14;
                                        }
                                    }
                                    throw new UnpairedSurrogateException(i13 - 1, length2);
                                }
                                UnsafeUtil.putByte(bArr, j4, (byte) ((cCharAt5 >>> '\f') | 480));
                                long j7 = j4 + 2;
                                j3 = j5;
                                UnsafeUtil.putByte(bArr, j4 + j2, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                                j4 += 3;
                                UnsafeUtil.putByte(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
                            } else {
                                j2 = j;
                                long j8 = j4 + j2;
                                UnsafeUtil.putByte(bArr, j4, (byte) ((cCharAt5 >>> 6) | 960));
                                j4 += 2;
                                UnsafeUtil.putByte(bArr, j8, (byte) ((cCharAt5 & '?') | 128));
                                j3 = j5;
                            }
                            i13++;
                            j = j2;
                            j5 = j3;
                        }
                    }
                    return (int) j4;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i, int i2) {
            super(TextFieldBuffer$$ExternalSyntheticOutline0.m("Unpaired surrogate at index ", i, i2, " of "));
        }
    }

    static {
        processor = (UnsafeUtil.HAS_UNSAFE_ARRAY_OPERATIONS && UnsafeUtil.HAS_UNSAFE_BYTEBUFFER_OPERATIONS && !Android.isOnAndroidDevice()) ? new SafeProcessor(1) : new SafeProcessor(0);
    }

    public static int encodedLength(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt < 2048) {
                i3 += (127 - cCharAt) >>> 31;
                i2++;
            } else {
                int length2 = str.length();
                while (i2 < length2) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i2) < 65536) {
                                throw new UnpairedSurrogateException(i2, length2);
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i3) + 4294967296L));
    }
}
