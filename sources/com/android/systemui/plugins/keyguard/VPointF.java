package com.android.systemui.plugins.keyguard;

import android.graphics.PointF;
import android.graphics.RectF;
import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VPointF {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m2402constructorimpl(0);
    private final long data;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: div-3VAJFok, reason: not valid java name */
        public final long m2438div3VAJFok(int i, long j) {
            float f = i;
            return VPointF.m2400constructorimpl(f / VPointF.m2414getXimpl(j), f / VPointF.m2415getYimpl(j));
        }

        /* JADX INFO: renamed from: fromLong-P4Swj8A, reason: not valid java name */
        public final long m2439fromLongP4Swj8A(long j) {
            return VPointF.m2405constructorimpl(j);
        }

        /* JADX INFO: renamed from: getCenter-P4Swj8A, reason: not valid java name */
        public final long m2440getCenterP4Swj8A(RectF rectF) {
            return VPointF.m2400constructorimpl(rectF.centerX(), rectF.centerY());
        }

        /* JADX INFO: renamed from: getSize-P4Swj8A, reason: not valid java name */
        public final long m2441getSizeP4Swj8A(RectF rectF) {
            return VPointF.m2400constructorimpl(rectF.width(), rectF.height());
        }

        /* JADX INFO: renamed from: getZERO-ksJYWW8, reason: not valid java name */
        public final long m2442getZEROksJYWW8() {
            return VPointF.ZERO;
        }

        /* JADX INFO: renamed from: max-GUw2cu0, reason: not valid java name */
        public final long m2443maxGUw2cu0(long j, long j2) {
            return VPointF.m2400constructorimpl(Math.max(VPointF.m2414getXimpl(j), VPointF.m2414getXimpl(j2)), Math.max(VPointF.m2415getYimpl(j), VPointF.m2415getYimpl(j2)));
        }

        /* JADX INFO: renamed from: min-GUw2cu0, reason: not valid java name */
        public final long m2444minGUw2cu0(long j, long j2) {
            return VPointF.m2400constructorimpl(Math.min(VPointF.m2414getXimpl(j), VPointF.m2414getXimpl(j2)), Math.min(VPointF.m2415getYimpl(j), VPointF.m2415getYimpl(j2)));
        }

        /* JADX INFO: renamed from: minus-3VAJFok, reason: not valid java name */
        public final long m2446minus3VAJFok(int i, long j) {
            float f = i;
            return VPointF.m2400constructorimpl(f - VPointF.m2414getXimpl(j), f - VPointF.m2415getYimpl(j));
        }

        /* JADX INFO: renamed from: plus-3VAJFok, reason: not valid java name */
        public final long m2447plus3VAJFok(float f, long j) {
            return VPointF.m2400constructorimpl(VPointF.m2414getXimpl(j) + f, VPointF.m2415getYimpl(j) + f);
        }

        /* JADX INFO: renamed from: times-3VAJFok, reason: not valid java name */
        public final long m2449times3VAJFok(int i, long j) {
            float f = i;
            return VPointF.m2400constructorimpl(VPointF.m2414getXimpl(j) * f, VPointF.m2415getYimpl(j) * f);
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: div-3VAJFok, reason: not valid java name */
        public final long m2437div3VAJFok(float f, long j) {
            return VPointF.m2400constructorimpl(f / VPointF.m2414getXimpl(j), f / VPointF.m2415getYimpl(j));
        }

        /* JADX INFO: renamed from: minus-3VAJFok, reason: not valid java name */
        public final long m2445minus3VAJFok(float f, long j) {
            return VPointF.m2400constructorimpl(f - VPointF.m2414getXimpl(j), f - VPointF.m2415getYimpl(j));
        }

        /* JADX INFO: renamed from: times-3VAJFok, reason: not valid java name */
        public final long m2448times3VAJFok(float f, long j) {
            return VPointF.m2400constructorimpl(VPointF.m2414getXimpl(j) * f, VPointF.m2415getYimpl(j) * f);
        }
    }

    private /* synthetic */ VPointF(long j) {
        this.data = j;
    }

    /* JADX INFO: renamed from: abs-ksJYWW8, reason: not valid java name */
    public static final long m2395absksJYWW8(long j) {
        return m2400constructorimpl(Math.abs(m2414getXimpl(j)), Math.abs(m2415getYimpl(j)));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VPointF m2396boximpl(long j) {
        return new VPointF(j);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m2397component1impl(long j) {
        return m2414getXimpl(j);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m2398component2impl(long j) {
        return m2415getYimpl(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2405constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: div-P4Swj8A, reason: not valid java name */
    public static final long m2408divP4Swj8A(long j, int i) {
        float f = i;
        return m2400constructorimpl(m2414getXimpl(j) / f, m2415getYimpl(j) / f);
    }

    /* JADX INFO: renamed from: div-hPB5Kcg, reason: not valid java name */
    public static final long m2409divhPB5Kcg(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j) / VPoint.m2361getXimpl(j2), m2415getYimpl(j) / VPoint.m2362getYimpl(j2));
    }

    /* JADX INFO: renamed from: div-ity_Jpo, reason: not valid java name */
    public static final long m2410divity_Jpo(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j) / m2414getXimpl(j2), m2415getYimpl(j) / m2415getYimpl(j2));
    }

    /* JADX INFO: renamed from: dot-aWL2NMY, reason: not valid java name */
    public static final float m2411dotaWL2NMY(long j, long j2) {
        return (m2415getYimpl(j2) * m2415getYimpl(j)) + (m2414getXimpl(j2) * m2414getXimpl(j));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2412equalsimpl(long j, Object obj) {
        return (obj instanceof VPointF) && j == ((VPointF) obj).m2436unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2413equalsimpl0(long j, long j2) {
        return ULong.m2651equalsimpl0(j, j2);
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m2414getXimpl(long j) {
        return Float.intBitsToFloat(VPointKt.m2452unpackXVKZWuLQ(j));
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m2415getYimpl(long j) {
        return Float.intBitsToFloat(VPointKt.m2453unpackYVKZWuLQ(j));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2416hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: length-impl, reason: not valid java name */
    public static final float m2417lengthimpl(long j) {
        return (float) Math.sqrt(m2418lengthSqimpl(j));
    }

    /* JADX INFO: renamed from: lengthSq-impl, reason: not valid java name */
    public static final float m2418lengthSqimpl(long j) {
        return (m2415getYimpl(j) * m2415getYimpl(j)) + (m2414getXimpl(j) * m2414getXimpl(j));
    }

    /* JADX INFO: renamed from: minus-P4Swj8A, reason: not valid java name */
    public static final long m2420minusP4Swj8A(long j, int i) {
        float f = i;
        return m2400constructorimpl(m2414getXimpl(j) - f, m2415getYimpl(j) - f);
    }

    /* JADX INFO: renamed from: minus-hPB5Kcg, reason: not valid java name */
    public static final long m2421minushPB5Kcg(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j) - VPoint.m2361getXimpl(j2), m2415getYimpl(j) - VPoint.m2362getYimpl(j2));
    }

    /* JADX INFO: renamed from: minus-ity_Jpo, reason: not valid java name */
    public static final long m2422minusity_Jpo(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j) - m2414getXimpl(j2), m2415getYimpl(j) - m2415getYimpl(j2));
    }

    /* JADX INFO: renamed from: normalize-ksJYWW8, reason: not valid java name */
    public static final long m2423normalizeksJYWW8(long j) {
        float fM2417lengthimpl = m2417lengthimpl(j);
        return m2400constructorimpl(m2414getXimpl(j) / fM2417lengthimpl, m2415getYimpl(j) / fM2417lengthimpl);
    }

    /* JADX INFO: renamed from: plus-P4Swj8A, reason: not valid java name */
    public static final long m2425plusP4Swj8A(long j, int i) {
        float f = i;
        return m2400constructorimpl(m2414getXimpl(j) + f, m2415getYimpl(j) + f);
    }

    /* JADX INFO: renamed from: plus-hPB5Kcg, reason: not valid java name */
    public static final long m2426plushPB5Kcg(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j) + VPoint.m2361getXimpl(j2), m2415getYimpl(j) + VPoint.m2362getYimpl(j2));
    }

    /* JADX INFO: renamed from: plus-ity_Jpo, reason: not valid java name */
    public static final long m2427plusity_Jpo(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j2) + m2414getXimpl(j), m2415getYimpl(j2) + m2415getYimpl(j));
    }

    /* JADX INFO: renamed from: times-P4Swj8A, reason: not valid java name */
    public static final long m2429timesP4Swj8A(long j, int i) {
        float f = i;
        return m2400constructorimpl(m2414getXimpl(j) * f, m2415getYimpl(j) * f);
    }

    /* JADX INFO: renamed from: times-hPB5Kcg, reason: not valid java name */
    public static final long m2430timeshPB5Kcg(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j) * VPoint.m2361getXimpl(j2), m2415getYimpl(j) * VPoint.m2362getYimpl(j2));
    }

    /* JADX INFO: renamed from: times-ity_Jpo, reason: not valid java name */
    public static final long m2431timesity_Jpo(long j, long j2) {
        return m2400constructorimpl(m2414getXimpl(j2) * m2414getXimpl(j), m2415getYimpl(j2) * m2415getYimpl(j));
    }

    /* JADX INFO: renamed from: toPointF-impl, reason: not valid java name */
    public static final PointF m2433toPointFimpl(long j) {
        return new PointF(m2414getXimpl(j), m2415getYimpl(j));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2434toStringimpl(long j) {
        return AppCompatTextHelper$$ExternalSyntheticOutline0.m("(", m2414getXimpl(j), ", ", m2415getYimpl(j), ")");
    }

    public boolean equals(Object obj) {
        return m2412equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m2435getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m2416hashCodeimpl(this.data);
    }

    public String toString() {
        return m2434toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2436unboximpl() {
        return this.data;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2406constructorimpl(PointF pointF) {
        return m2400constructorimpl(pointF.x, pointF.y);
    }

    /* JADX INFO: renamed from: div-P4Swj8A, reason: not valid java name */
    public static final long m2407divP4Swj8A(long j, float f) {
        return m2400constructorimpl(m2414getXimpl(j) / f, m2415getYimpl(j) / f);
    }

    /* JADX INFO: renamed from: minus-P4Swj8A, reason: not valid java name */
    public static final long m2419minusP4Swj8A(long j, float f) {
        return m2400constructorimpl(m2414getXimpl(j) - f, m2415getYimpl(j) - f);
    }

    /* JADX INFO: renamed from: plus-P4Swj8A, reason: not valid java name */
    public static final long m2424plusP4Swj8A(long j, float f) {
        return m2400constructorimpl(m2414getXimpl(j) + f, m2415getYimpl(j) + f);
    }

    /* JADX INFO: renamed from: times-P4Swj8A, reason: not valid java name */
    public static final long m2428timesP4Swj8A(long j, float f) {
        return m2400constructorimpl(m2414getXimpl(j) * f, m2415getYimpl(j) * f);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2402constructorimpl(int i) {
        return m2399constructorimpl(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2399constructorimpl(float f) {
        return m2400constructorimpl(f, f);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2404constructorimpl(int i, int i2) {
        return m2400constructorimpl(i, i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2403constructorimpl(int i, float f) {
        return m2400constructorimpl(i, f);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2401constructorimpl(float f, int i) {
        return m2400constructorimpl(f, i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2400constructorimpl(float f, float f2) {
        return m2405constructorimpl(VPointKt.pack(Float.floatToIntBits(f), Float.floatToIntBits(f2)));
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m2432toLongimpl(long j) {
        return j;
    }
}
