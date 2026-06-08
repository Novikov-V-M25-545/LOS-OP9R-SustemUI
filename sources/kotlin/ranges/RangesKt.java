package kotlin.ranges;

import java.lang.invoke.VarHandle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RangesKt {
    public static int coerceIn(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static ClosedFloatRange rangeTo(float f, float f2) {
        ClosedFloatRange closedFloatRange = new ClosedFloatRange();
        closedFloatRange._start = f;
        closedFloatRange._endInclusive = f2;
        VarHandle.storeStoreFence();
        return closedFloatRange;
    }

    public static IntProgression step(IntRange intRange, int i) {
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = intRange.first;
        int i3 = intRange.last;
        if (intRange.step <= 0) {
            i = -i;
        }
        return new IntProgression(i2, i3, i);
    }

    public static IntRange until(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new IntRange(i, i2 - 1, 1);
        }
        IntRange intRange = IntRange.EMPTY;
        return IntRange.EMPTY;
    }

    public static long coerceIn(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static float coerceIn(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static double coerceIn(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static Comparable coerceIn(Comparable comparable, ClosedFloatingPointRange closedFloatingPointRange) {
        ClosedFloatRange closedFloatRange = (ClosedFloatRange) closedFloatingPointRange;
        boolean zIsEmpty = closedFloatRange.isEmpty();
        float f = closedFloatRange._endInclusive;
        float f2 = closedFloatRange._start;
        if (!zIsEmpty) {
            if (!closedFloatRange.lessThanOrEquals(comparable, Float.valueOf(f2)) || closedFloatRange.lessThanOrEquals(Float.valueOf(f2), comparable)) {
                return (!closedFloatRange.lessThanOrEquals(Float.valueOf(f), comparable) || closedFloatRange.lessThanOrEquals(comparable, Float.valueOf(f))) ? comparable : Float.valueOf(f);
            }
            return Float.valueOf(f2);
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + closedFloatRange + '.');
    }
}
