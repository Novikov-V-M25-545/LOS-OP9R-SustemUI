package androidx.graphics.shapes;

import androidx.collection.MutableFloatList;
import androidx.collection.internal.RuntimeHelpersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FloatMappingKt {
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final float linearMap(androidx.collection.MutableFloatList r6, androidx.collection.MutableFloatList r7, float r8) {
        /*
            r0 = 0
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 > 0) goto L8b
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 > 0) goto L8b
            r0 = 0
            int r1 = r6._size
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        L16:
            r1 = r0
            kotlin.ranges.IntProgressionIterator r1 = (kotlin.ranges.IntProgressionIterator) r1
            boolean r1 = r1.hasNext
            if (r1 == 0) goto L83
            r1 = r0
            kotlin.collections.IntIterator r1 = (kotlin.collections.IntIterator) r1
            int r1 = r1.nextInt()
            float r2 = r6.get(r1)
            int r3 = r1 + 1
            int r4 = r6._size
            int r4 = r3 % r4
            float r4 = r6.get(r4)
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 < 0) goto L3f
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 > 0) goto L16
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r2 > 0) goto L16
            goto L47
        L3f:
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 >= 0) goto L47
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r2 > 0) goto L16
        L47:
            int r0 = r6._size
            int r3 = r3 % r0
            float r0 = r6.get(r3)
            float r2 = r6.get(r1)
            float r0 = r0 - r2
            float r0 = androidx.graphics.shapes.Utils.positiveModulo(r0)
            float r2 = r7.get(r3)
            float r3 = r7.get(r1)
            float r2 = r2 - r3
            float r2 = androidx.graphics.shapes.Utils.positiveModulo(r2)
            r3 = 981668463(0x3a83126f, float:0.001)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L6e
            r6 = 1056964608(0x3f000000, float:0.5)
            goto L78
        L6e:
            float r6 = r6.get(r1)
            float r8 = r8 - r6
            float r6 = androidx.graphics.shapes.Utils.positiveModulo(r8)
            float r6 = r6 / r0
        L78:
            float r7 = r7.get(r1)
            float r2 = r2 * r6
            float r2 = r2 + r7
            float r6 = androidx.graphics.shapes.Utils.positiveModulo(r2)
            return r6
        L83:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Collection contains no element matching the predicate."
            r6.<init>(r7)
            throw r6
        L8b:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid progress: "
            r6.<init>(r7)
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.shapes.FloatMappingKt.linearMap(androidx.collection.MutableFloatList, androidx.collection.MutableFloatList, float):float");
    }

    public static final float progressDistance(float f, float f2) {
        float fAbs = Math.abs(f - f2);
        return Math.min(fAbs, 1.0f - fAbs);
    }

    public static final void validateProgress(MutableFloatList mutableFloatList) {
        int i = mutableFloatList._size;
        if (i == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("FloatList is empty.");
            throw null;
        }
        float f = mutableFloatList.content[i - 1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            float f2 = mutableFloatList.get(i2);
            if (f2 < 0.0f || f2 >= 1.0f) {
                throw new IllegalArgumentException("FloatMapping - Progress outside of range: ".concat(MutableFloatList.joinToString$default(mutableFloatList, 31)).toString());
            }
            if (progressDistance(f2, f) <= 1.0E-4f) {
                throw new IllegalArgumentException("FloatMapping - Progress repeats a value: ".concat(MutableFloatList.joinToString$default(mutableFloatList, 31)).toString());
            }
            if (f2 < f && (i3 = i3 + 1) > 1) {
                throw new IllegalArgumentException("FloatMapping - Progress wraps more than once: ".concat(MutableFloatList.joinToString$default(mutableFloatList, 31)).toString());
            }
            i2++;
            f = f2;
        }
    }
}
