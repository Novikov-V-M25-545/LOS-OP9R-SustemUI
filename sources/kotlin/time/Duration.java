package kotlin.time;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements Comparable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long INFINITE;
    public static final long NEG_INFINITE;
    public long rawValue;

    static {
        int i = DurationJvmKt.$r8$clinit;
        INFINITE = DurationKt.durationOfMillis(4611686018427387903L);
        NEG_INFINITE = DurationKt.durationOfMillis(-4611686018427387903L);
    }

    /* JADX INFO: renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    public static final long m2654addValuesMixedRangesUwyO8pc(long j, long j2) {
        long j3 = 1000000;
        long j4 = j2 / j3;
        long j5 = j + j4;
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return DurationKt.durationOfMillis(RangesKt.coerceIn(j5, -4611686018427387903L, 4611686018427387903L));
        }
        return DurationKt.durationOfNanos((j5 * j3) + (j2 - (j4 * j3)));
    }

    /* JADX INFO: renamed from: appendFractional-impl, reason: not valid java name */
    public static final void m2655appendFractionalimpl(StringBuilder sb, int i, int i2, int i3, String str) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strPadStart = StringsKt.padStart(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (i6 < 3) {
                sb.append((CharSequence) strPadStart, 0, i6);
            } else {
                sb.append((CharSequence) strPadStart, 0, ((i4 + 3) / 3) * 3);
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m2656boximpl(long j) {
        Duration duration = new Duration();
        duration.rawValue = j;
        VarHandle.storeStoreFence();
        return duration;
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m2657compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    /* JADX INFO: renamed from: div-LRDsOJo, reason: not valid java name */
    public static final double m2658divLRDsOJo(long j, long j2) {
        DurationUnit durationUnitM2660getStorageUnitimpl = m2660getStorageUnitimpl(j);
        DurationUnit durationUnitM2660getStorageUnitimpl2 = m2660getStorageUnitimpl(j2);
        if (durationUnitM2660getStorageUnitimpl.compareTo(durationUnitM2660getStorageUnitimpl2) < 0) {
            durationUnitM2660getStorageUnitimpl = durationUnitM2660getStorageUnitimpl2;
        }
        return m2663toDoubleimpl(j, durationUnitM2660getStorageUnitimpl) / m2663toDoubleimpl(j2, durationUnitM2660getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m2659getInWholeMillisecondsimpl(long j) {
        return ((((int) j) & 1) != 1 || m2661isInfiniteimpl(j)) ? m2665toLongimpl(j, DurationUnit.MILLISECONDS) : j >> 1;
    }

    /* JADX INFO: renamed from: getStorageUnit-impl, reason: not valid java name */
    public static final DurationUnit m2660getStorageUnitimpl(long j) {
        return (((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m2661isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m2662plusLRDsOJo(long j, long j2) {
        if (m2661isInfiniteimpl(j)) {
            if (!m2661isInfiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m2661isInfiniteimpl(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? m2654addValuesMixedRangesUwyO8pc(j >> 1, j2 >> 1) : m2654addValuesMixedRangesUwyO8pc(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        return i == 0 ? (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? DurationKt.durationOfMillis(j3 / ((long) 1000000)) : DurationKt.durationOfNanos(j3) : DurationKt.durationOfMillisNormalized(j3);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m2663toDoubleimpl(long j, DurationUnit durationUnit) {
        if (j == INFINITE) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == NEG_INFINITE) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(j >> 1, m2660getStorageUnitimpl(j), durationUnit);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m2664toIntimpl(long j, DurationUnit durationUnit) {
        return (int) RangesKt.coerceIn(m2665toLongimpl(j, durationUnit), -2147483648L, 2147483647L);
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m2665toLongimpl(long j, DurationUnit durationUnit) {
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return durationUnit.getTimeUnit$kotlin_stdlib().convert(j >> 1, m2660getStorageUnitimpl(j).getTimeUnit$kotlin_stdlib());
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2666toStringimpl(long j) {
        long j2;
        int iM2665toLongimpl;
        int i;
        int i2;
        int i3;
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        long jM2667unaryMinusUwyO8pc = j < 0 ? m2667unaryMinusUwyO8pc(j) : j;
        long jM2665toLongimpl = m2665toLongimpl(jM2667unaryMinusUwyO8pc, DurationUnit.DAYS);
        int iM2665toLongimpl2 = m2661isInfiniteimpl(jM2667unaryMinusUwyO8pc) ? 0 : (int) (m2665toLongimpl(jM2667unaryMinusUwyO8pc, DurationUnit.HOURS) % ((long) 24));
        if (m2661isInfiniteimpl(jM2667unaryMinusUwyO8pc)) {
            j2 = 0;
            iM2665toLongimpl = 0;
        } else {
            j2 = 0;
            iM2665toLongimpl = (int) (m2665toLongimpl(jM2667unaryMinusUwyO8pc, DurationUnit.MINUTES) % ((long) 60));
        }
        int iM2665toLongimpl3 = m2661isInfiniteimpl(jM2667unaryMinusUwyO8pc) ? 0 : (int) (m2665toLongimpl(jM2667unaryMinusUwyO8pc, DurationUnit.SECONDS) % ((long) 60));
        if (m2661isInfiniteimpl(jM2667unaryMinusUwyO8pc)) {
            i = 1;
            i2 = 0;
        } else if ((((int) jM2667unaryMinusUwyO8pc) & 1) == 1) {
            i = 1;
            i2 = (int) (((jM2667unaryMinusUwyO8pc >> 1) % ((long) 1000)) * ((long) 1000000));
        } else {
            i = 1;
            i2 = (int) ((jM2667unaryMinusUwyO8pc >> 1) % ((long) 1000000000));
        }
        int i4 = jM2665toLongimpl != j2 ? i : 0;
        int i5 = iM2665toLongimpl2 != 0 ? i : 0;
        int i6 = iM2665toLongimpl != 0 ? i : 0;
        int i7 = (iM2665toLongimpl3 == 0 && i2 == 0) ? 0 : i;
        if (i4 != 0) {
            sb.append(jM2665toLongimpl);
            sb.append('d');
            i3 = i;
        } else {
            i3 = 0;
        }
        if (i5 != 0 || (i4 != 0 && (i6 != 0 || i7 != 0))) {
            int i8 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(iM2665toLongimpl2);
            sb.append('h');
            i3 = i8;
        }
        if (i6 != 0 || (i7 != 0 && (i5 != 0 || i4 != 0))) {
            int i9 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(iM2665toLongimpl);
            sb.append('m');
            i3 = i9;
        }
        if (i7 != 0) {
            int i10 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            if (iM2665toLongimpl3 != 0 || i4 != 0 || i5 != 0 || i6 != 0) {
                m2655appendFractionalimpl(sb, iM2665toLongimpl3, i2, 9, "s");
            } else if (i2 >= 1000000) {
                m2655appendFractionalimpl(sb, i2 / 1000000, i2 % 1000000, 6, "ms");
            } else if (i2 >= 1000) {
                m2655appendFractionalimpl(sb, i2 / 1000, i2 % 1000, 3, "us");
            } else {
                sb.append(i2);
                sb.append("ns");
            }
            i3 = i10;
        }
        if (z && i3 > i) {
            sb.insert(i, '(').append(')');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m2667unaryMinusUwyO8pc(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = DurationJvmKt.$r8$clinit;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m2657compareToLRDsOJo(this.rawValue, ((Duration) obj).rawValue);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Duration) && this.rawValue == ((Duration) obj).rawValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.rawValue);
    }

    public final String toString() {
        return m2666toStringimpl(this.rawValue);
    }
}
