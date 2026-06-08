package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SystemPropsKt {
    public static final long systemProp(String str, long j, long j2, long j3) {
        String property;
        boolean z;
        String str2;
        Long lValueOf;
        int i = SystemPropsKt__SystemPropsKt.AVAILABLE_PROCESSORS;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        CharsKt.checkRadix(10);
        int length = property.length();
        if (length == 0) {
            str2 = property;
            lValueOf = null;
            break;
        }
        int i2 = 0;
        char cCharAt = property.charAt(0);
        long j4 = -9223372036854775807L;
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            z = true;
            if (length != 1) {
                if (cCharAt == '+') {
                    z = false;
                    i2 = 1;
                } else if (cCharAt == '-') {
                    j4 = Long.MIN_VALUE;
                    i2 = 1;
                }
            }
            str2 = property;
            lValueOf = null;
            break;
        }
        z = false;
        long j5 = 0;
        long j6 = -256204778801521550L;
        while (i2 < length) {
            int iDigit = Character.digit((int) property.charAt(i2), 10);
            if (iDigit >= 0) {
                if (j5 >= j6) {
                    str2 = property;
                } else if (j6 == -256204778801521550L) {
                    str2 = property;
                    j6 = j4 / ((long) 10);
                    if (j5 < j6) {
                    }
                    lValueOf = null;
                    break;
                }
                long j7 = j5 * ((long) 10);
                long j8 = iDigit;
                if (j7 < j4 + j8) {
                    lValueOf = null;
                    break;
                }
                j5 = j7 - j8;
                i2++;
                property = str2;
            }
            str2 = property;
            lValueOf = null;
            break;
        }
        str2 = property;
        lValueOf = z ? Long.valueOf(j5) : Long.valueOf(-j5);
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + "'").toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + "'").toString());
    }

    public static int systemProp$default(int i, String str, int i2) {
        return (int) systemProp(str, i, 1, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }
}
