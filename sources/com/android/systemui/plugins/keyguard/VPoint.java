package com.android.systemui.plugins.keyguard;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VPoint {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m2352constructorimpl(0);
    private final long data;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: div-HMssJmE, reason: not valid java name */
        public final long m2381divHMssJmE(float f, long j) {
            return VPointF.m2400constructorimpl(f / VPoint.m2361getXimpl(j), f / VPoint.m2362getYimpl(j));
        }

        /* JADX INFO: renamed from: div-WzEfZoI, reason: not valid java name */
        public final long m2382divWzEfZoI(int i, long j) {
            return VPoint.m2353constructorimpl(i / VPoint.m2361getXimpl(j), i / VPoint.m2362getYimpl(j));
        }

        /* JADX INFO: renamed from: fromLong-Hu75qyY, reason: not valid java name */
        public final long m2383fromLongHu75qyY(long j) {
            return VPoint.m2354constructorimpl(j);
        }

        /* JADX INFO: renamed from: getCenter-Hu75qyY, reason: not valid java name */
        public final long m2384getCenterHu75qyY(Rect rect) {
            return VPoint.m2353constructorimpl(rect.centerX(), rect.centerY());
        }

        /* JADX INFO: renamed from: getSize-Hu75qyY, reason: not valid java name */
        public final long m2385getSizeHu75qyY(Rect rect) {
            return VPoint.m2353constructorimpl(rect.width(), rect.height());
        }

        /* JADX INFO: renamed from: getZERO-fngGk2o, reason: not valid java name */
        public final long m2386getZEROfngGk2o() {
            return VPoint.ZERO;
        }

        /* JADX INFO: renamed from: max-9asGRLs, reason: not valid java name */
        public final long m2387max9asGRLs(long j, long j2) {
            return VPoint.m2353constructorimpl(Math.max(VPoint.m2361getXimpl(j), VPoint.m2361getXimpl(j2)), Math.max(VPoint.m2362getYimpl(j), VPoint.m2362getYimpl(j2)));
        }

        /* JADX INFO: renamed from: min-9asGRLs, reason: not valid java name */
        public final long m2388min9asGRLs(long j, long j2) {
            return VPoint.m2353constructorimpl(Math.min(VPoint.m2361getXimpl(j), VPoint.m2361getXimpl(j2)), Math.min(VPoint.m2362getYimpl(j), VPoint.m2362getYimpl(j2)));
        }

        /* JADX INFO: renamed from: minus-HMssJmE, reason: not valid java name */
        public final long m2389minusHMssJmE(float f, long j) {
            return VPointF.m2400constructorimpl(f - VPoint.m2361getXimpl(j), f - VPoint.m2362getYimpl(j));
        }

        /* JADX INFO: renamed from: minus-WzEfZoI, reason: not valid java name */
        public final long m2390minusWzEfZoI(int i, long j) {
            return VPoint.m2353constructorimpl(i - VPoint.m2361getXimpl(j), i - VPoint.m2362getYimpl(j));
        }

        /* JADX INFO: renamed from: plus-HMssJmE, reason: not valid java name */
        public final long m2391plusHMssJmE(float f, long j) {
            return VPointF.m2400constructorimpl(VPoint.m2361getXimpl(j) + f, f + VPoint.m2362getYimpl(j));
        }

        /* JADX INFO: renamed from: plus-WzEfZoI, reason: not valid java name */
        public final long m2392plusWzEfZoI(int i, long j) {
            return VPoint.m2353constructorimpl(VPoint.m2361getXimpl(j) + i, VPoint.m2362getYimpl(j) + i);
        }

        /* JADX INFO: renamed from: times-HMssJmE, reason: not valid java name */
        public final long m2393timesHMssJmE(float f, long j) {
            return VPointF.m2400constructorimpl(VPoint.m2361getXimpl(j) * f, f * VPoint.m2362getYimpl(j));
        }

        /* JADX INFO: renamed from: times-WzEfZoI, reason: not valid java name */
        public final long m2394timesWzEfZoI(int i, long j) {
            return VPoint.m2353constructorimpl(VPoint.m2361getXimpl(j) * i, VPoint.m2362getYimpl(j) * i);
        }

        private Companion() {
        }
    }

    private /* synthetic */ VPoint(long j) {
        this.data = j;
    }

    /* JADX INFO: renamed from: abs-fngGk2o, reason: not valid java name */
    public static final long m2348absfngGk2o(long j) {
        return m2353constructorimpl(Math.abs(m2361getXimpl(j)), Math.abs(m2362getYimpl(j)));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VPoint m2349boximpl(long j) {
        return new VPoint(j);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final int m2350component1impl(long j) {
        return m2361getXimpl(j);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final int m2351component2impl(long j) {
        return m2362getYimpl(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2354constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: div-Hu75qyY, reason: not valid java name */
    public static final long m2355divHu75qyY(long j, int i) {
        return m2353constructorimpl(m2361getXimpl(j) / i, m2362getYimpl(j) / i);
    }

    /* JADX INFO: renamed from: div-P4Swj8A, reason: not valid java name */
    public static final long m2356divP4Swj8A(long j, float f) {
        return VPointF.m2400constructorimpl(m2361getXimpl(j) / f, m2362getYimpl(j) / f);
    }

    /* JADX INFO: renamed from: div-d2Ar6aY, reason: not valid java name */
    public static final long m2357divd2Ar6aY(long j, long j2) {
        return m2353constructorimpl(m2361getXimpl(j) / m2361getXimpl(j2), m2362getYimpl(j) / m2362getYimpl(j2));
    }

    /* JADX INFO: renamed from: div-ity_Jpo, reason: not valid java name */
    public static final long m2358divity_Jpo(long j, long j2) {
        return VPointF.m2400constructorimpl(m2361getXimpl(j) / VPointF.m2414getXimpl(j2), m2362getYimpl(j) / VPointF.m2415getYimpl(j2));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2359equalsimpl(long j, Object obj) {
        return (obj instanceof VPoint) && j == ((VPoint) obj).m2380unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2360equalsimpl0(long j, long j2) {
        return ULong.m2651equalsimpl0(j, j2);
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final int m2361getXimpl(long j) {
        return VPointKt.m2452unpackXVKZWuLQ(j);
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final int m2362getYimpl(long j) {
        return VPointKt.m2453unpackYVKZWuLQ(j);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2363hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: minus-Hu75qyY, reason: not valid java name */
    public static final long m2364minusHu75qyY(long j, int i) {
        return m2353constructorimpl(m2361getXimpl(j) - i, m2362getYimpl(j) - i);
    }

    /* JADX INFO: renamed from: minus-P4Swj8A, reason: not valid java name */
    public static final long m2365minusP4Swj8A(long j, float f) {
        return VPointF.m2400constructorimpl(m2361getXimpl(j) - f, m2362getYimpl(j) - f);
    }

    /* JADX INFO: renamed from: minus-d2Ar6aY, reason: not valid java name */
    public static final long m2366minusd2Ar6aY(long j, long j2) {
        return m2353constructorimpl(m2361getXimpl(j) - m2361getXimpl(j2), m2362getYimpl(j) - m2362getYimpl(j2));
    }

    /* JADX INFO: renamed from: minus-ity_Jpo, reason: not valid java name */
    public static final long m2367minusity_Jpo(long j, long j2) {
        return VPointF.m2400constructorimpl(m2361getXimpl(j) - VPointF.m2414getXimpl(j2), m2362getYimpl(j) - VPointF.m2415getYimpl(j2));
    }

    /* JADX INFO: renamed from: plus-Hu75qyY, reason: not valid java name */
    public static final long m2368plusHu75qyY(long j, int i) {
        return m2353constructorimpl(m2361getXimpl(j) + i, m2362getYimpl(j) + i);
    }

    /* JADX INFO: renamed from: plus-P4Swj8A, reason: not valid java name */
    public static final long m2369plusP4Swj8A(long j, float f) {
        return VPointF.m2400constructorimpl(m2361getXimpl(j) + f, m2362getYimpl(j) + f);
    }

    /* JADX INFO: renamed from: plus-d2Ar6aY, reason: not valid java name */
    public static final long m2370plusd2Ar6aY(long j, long j2) {
        return m2353constructorimpl(m2361getXimpl(j2) + m2361getXimpl(j), m2362getYimpl(j2) + m2362getYimpl(j));
    }

    /* JADX INFO: renamed from: plus-ity_Jpo, reason: not valid java name */
    public static final long m2371plusity_Jpo(long j, long j2) {
        return VPointF.m2400constructorimpl(VPointF.m2414getXimpl(j2) + m2361getXimpl(j), VPointF.m2415getYimpl(j2) + m2362getYimpl(j));
    }

    /* JADX INFO: renamed from: times-Hu75qyY, reason: not valid java name */
    public static final long m2372timesHu75qyY(long j, int i) {
        return m2353constructorimpl(m2361getXimpl(j) * i, m2362getYimpl(j) * i);
    }

    /* JADX INFO: renamed from: times-P4Swj8A, reason: not valid java name */
    public static final long m2373timesP4Swj8A(long j, float f) {
        return VPointF.m2400constructorimpl(m2361getXimpl(j) * f, m2362getYimpl(j) * f);
    }

    /* JADX INFO: renamed from: times-d2Ar6aY, reason: not valid java name */
    public static final long m2374timesd2Ar6aY(long j, long j2) {
        return m2353constructorimpl(m2361getXimpl(j2) * m2361getXimpl(j), m2362getYimpl(j2) * m2362getYimpl(j));
    }

    /* JADX INFO: renamed from: times-ity_Jpo, reason: not valid java name */
    public static final long m2375timesity_Jpo(long j, long j2) {
        return VPointF.m2400constructorimpl(VPointF.m2414getXimpl(j2) * m2361getXimpl(j), VPointF.m2415getYimpl(j2) * m2362getYimpl(j));
    }

    /* JADX INFO: renamed from: toPoint-impl, reason: not valid java name */
    public static final Point m2377toPointimpl(long j) {
        return new Point(m2361getXimpl(j), m2362getYimpl(j));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2378toStringimpl(long j) {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(m2361getXimpl(j), m2362getYimpl(j), "(", ", ", ")");
    }

    public boolean equals(Object obj) {
        return m2359equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m2379getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m2363hashCodeimpl(this.data);
    }

    public String toString() {
        return m2378toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2380unboximpl() {
        return this.data;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2352constructorimpl(int i) {
        return m2353constructorimpl(i, i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2353constructorimpl(int i, int i2) {
        return m2354constructorimpl(VPointKt.pack(i, i2));
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m2376toLongimpl(long j) {
        return j;
    }
}
