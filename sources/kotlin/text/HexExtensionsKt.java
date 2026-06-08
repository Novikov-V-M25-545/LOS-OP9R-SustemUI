package kotlin.text;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class HexExtensionsKt {
    static {
        int[] iArr = new int[LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = "0123456789abcdef".charAt(i2 & 15) | ("0123456789abcdef".charAt(i2 >> 4) << '\b');
        }
        int[] iArr2 = new int[LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        int[] iArr3 = new int[LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        long[] jArr = new long[LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
    }

    public static String toHexString$default(int i) {
        String string;
        HexFormat hexFormat = HexFormat.Default;
        hexFormat.getClass();
        if (hexFormat.number.isDigitsOnlyAndNoPadding) {
            return new String(new char[]{"0123456789abcdef".charAt((i >> 28) & 15), "0123456789abcdef".charAt((i >> 24) & 15), "0123456789abcdef".charAt((i >> 20) & 15), "0123456789abcdef".charAt((i >> 16) & 15), "0123456789abcdef".charAt((i >> 12) & 15), "0123456789abcdef".charAt((i >> 8) & 15), "0123456789abcdef".charAt((i >> 4) & 15), "0123456789abcdef".charAt(i & 15)});
        }
        long j = i;
        long j2 = 0;
        long j3 = ((long) 0) + j2 + ((long) 8) + j2;
        if (0 > j3 || j3 > 2147483647L) {
            StringBuilder sb = new StringBuilder("The resulting string length is too big: ");
            if (j3 < 0) {
                long j4 = 10;
                long j5 = ((j3 >>> 1) / j4) << 1;
                long j6 = j3 - (j5 * j4);
                if (j6 >= j4) {
                    j6 -= j4;
                    j5++;
                }
                StringBuilder sb2 = new StringBuilder();
                CharsKt.checkRadix(10);
                sb2.append(Long.toString(j5, 10));
                CharsKt.checkRadix(10);
                sb2.append(Long.toString(j6, 10));
                string = sb2.toString();
            } else {
                CharsKt.checkRadix(10);
                string = Long.toString(j3, 10);
            }
            sb.append((Object) string);
            throw new IllegalArgumentException(sb.toString());
        }
        int i2 = (int) j3;
        char[] cArr = new char[i2];
        int i3 = 32;
        int i4 = 0;
        int length = 0;
        while (i4 < 8) {
            i3 -= 4;
            cArr[length] = "0123456789abcdef".charAt((int) ((j >> i3) & 15));
            i4++;
            length++;
        }
        if (length == i2) {
            return new String(cArr);
        }
        if ((1 & 2) != 0) {
            length = cArr.length;
        }
        int length2 = cArr.length;
        if (length <= length2) {
            if (length >= 0) {
                return new String(cArr, 0, length - 0);
            }
            throw new IllegalArgumentException(TextFieldBuffer$$ExternalSyntheticOutline0.m("startIndex: ", 0, length, " > endIndex: "));
        }
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(0, length, "startIndex: ", ", endIndex: ", ", size: ");
        sbM.append(length2);
        throw new IndexOutOfBoundsException(sbM.toString());
    }
}
