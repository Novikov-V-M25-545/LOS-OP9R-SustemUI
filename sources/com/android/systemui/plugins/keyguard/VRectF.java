package com.android.systemui.plugins.keyguard;

import android.graphics.RectF;
import android.util.Half;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Rect;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VRectF {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m2481constructorimpl(0.0f, 0.0f, 0.0f, 0.0f);
    private final long data;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float fromBits(short s) {
            return Half.toFloat(Half.intBitsToHalf(s));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final short toBits(float f) {
            return Half.halfToShortBits(Half.toHalf(f));
        }

        /* JADX INFO: renamed from: fromCenter-xhIAdCI, reason: not valid java name */
        public final long m2505fromCenterxhIAdCI(long j, long j2) {
            float f = 2;
            return VRectF.m2481constructorimpl(VPointF.m2414getXimpl(j) - (VPointF.m2414getXimpl(j2) / f), VPointF.m2415getYimpl(j) - (VPointF.m2415getYimpl(j2) / f), (VPointF.m2414getXimpl(j2) / f) + VPointF.m2414getXimpl(j), (VPointF.m2415getYimpl(j2) / f) + VPointF.m2415getYimpl(j));
        }

        /* JADX INFO: renamed from: fromLong-qMwHgNY, reason: not valid java name */
        public final long m2506fromLongqMwHgNY(long j) {
            return VRectF.m2482constructorimpl(j);
        }

        /* JADX INFO: renamed from: fromTopLeft-xhIAdCI, reason: not valid java name */
        public final long m2507fromTopLeftxhIAdCI(long j, long j2) {
            return VRectF.m2481constructorimpl(VPointF.m2414getXimpl(j), VPointF.m2415getYimpl(j), VPointF.m2414getXimpl(j2) + VPointF.m2414getXimpl(j), VPointF.m2415getYimpl(j2) + VPointF.m2415getYimpl(j));
        }

        /* JADX INFO: renamed from: getZERO-qtTiCRM, reason: not valid java name */
        public final long m2508getZEROqtTiCRM() {
            return VRectF.ZERO;
        }

        private Companion() {
        }
    }

    private /* synthetic */ VRectF(long j) {
        this.data = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VRectF m2480boximpl(long j) {
        return new VRectF(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2482constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: contains-PjKhEfY, reason: not valid java name */
    public static final boolean m2486containsPjKhEfY(long j, long j2) {
        return m2494getLeftimpl(j) < ((float) VPoint.m2361getXimpl(j2)) && ((float) VPoint.m2361getXimpl(j2)) < m2495getRightimpl(j) && m2497getTopimpl(j) < ((float) VPoint.m2362getYimpl(j2)) && ((float) VPoint.m2362getYimpl(j2)) < m2491getBottomimpl(j);
    }

    /* JADX INFO: renamed from: contains-aWL2NMY, reason: not valid java name */
    public static final boolean m2487containsaWL2NMY(long j, long j2) {
        return m2494getLeftimpl(j) < VPointF.m2414getXimpl(j2) && VPointF.m2414getXimpl(j2) < m2495getRightimpl(j) && m2497getTopimpl(j) < VPointF.m2415getYimpl(j2) && VPointF.m2415getYimpl(j2) < m2491getBottomimpl(j);
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public static final boolean m2488containsk4lQ0M(long j, long j2) {
        int i = (int) (j2 >> 32);
        if (m2494getLeftimpl(j) >= Float.intBitsToFloat(i) || Float.intBitsToFloat(i) >= m2495getRightimpl(j)) {
            return false;
        }
        int i2 = (int) (j2 & 4294967295L);
        return m2497getTopimpl(j) < Float.intBitsToFloat(i2) && Float.intBitsToFloat(i2) < m2491getBottomimpl(j);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2489equalsimpl(long j, Object obj) {
        return (obj instanceof VRectF) && j == ((VRectF) obj).m2504unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2490equalsimpl0(long j, long j2) {
        return ULong.m2651equalsimpl0(j, j2);
    }

    /* JADX INFO: renamed from: getBottom-impl, reason: not valid java name */
    public static final float m2491getBottomimpl(long j) {
        return Companion.fromBits(VRectKt.m2513unpackBottomVKZWuLQ(j));
    }

    /* JADX INFO: renamed from: getCenter-ksJYWW8, reason: not valid java name */
    public static final long m2492getCenterksJYWW8(long j) {
        return VPointF.m2427plusity_Jpo(VPointF.m2400constructorimpl(m2494getLeftimpl(j), m2497getTopimpl(j)), VPointF.m2407divP4Swj8A(m2496getSizeksJYWW8(j), 2.0f));
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final float m2493getHeightimpl(long j) {
        return m2491getBottomimpl(j) - m2497getTopimpl(j);
    }

    /* JADX INFO: renamed from: getLeft-impl, reason: not valid java name */
    public static final float m2494getLeftimpl(long j) {
        return Companion.fromBits(VRectKt.m2514unpackLeftVKZWuLQ(j));
    }

    /* JADX INFO: renamed from: getRight-impl, reason: not valid java name */
    public static final float m2495getRightimpl(long j) {
        return Companion.fromBits(VRectKt.m2515unpackRightVKZWuLQ(j));
    }

    /* JADX INFO: renamed from: getSize-ksJYWW8, reason: not valid java name */
    public static final long m2496getSizeksJYWW8(long j) {
        return VPointF.m2400constructorimpl(m2498getWidthimpl(j), m2493getHeightimpl(j));
    }

    /* JADX INFO: renamed from: getTop-impl, reason: not valid java name */
    public static final float m2497getTopimpl(long j) {
        return Companion.fromBits(VRectKt.m2516unpackTopVKZWuLQ(j));
    }

    /* JADX INFO: renamed from: getWidth-impl, reason: not valid java name */
    public static final float m2498getWidthimpl(long j) {
        return m2495getRightimpl(j) - m2494getLeftimpl(j);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2499hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: toRectF-impl, reason: not valid java name */
    public static final RectF m2501toRectFimpl(long j) {
        return new RectF(m2494getLeftimpl(j), m2497getTopimpl(j), m2495getRightimpl(j), m2491getBottomimpl(j));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2502toStringimpl(long j) {
        float fM2494getLeftimpl = m2494getLeftimpl(j);
        float fM2497getTopimpl = m2497getTopimpl(j);
        float fM2495getRightimpl = m2495getRightimpl(j);
        float fM2491getBottomimpl = m2491getBottomimpl(j);
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("(", fM2494getLeftimpl, ", ", fM2497getTopimpl, ") -> (");
        sbM.append(fM2495getRightimpl);
        sbM.append(", ");
        sbM.append(fM2491getBottomimpl);
        sbM.append(")");
        return sbM.toString();
    }

    public boolean equals(Object obj) {
        return m2489equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m2503getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m2499hashCodeimpl(this.data);
    }

    public String toString() {
        return m2502toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2504unboximpl() {
        return this.data;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2485constructorimpl(Rect rect) {
        return m2481constructorimpl(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2484constructorimpl(RectF rectF) {
        return m2481constructorimpl(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2483constructorimpl(android.graphics.Rect rect) {
        return m2481constructorimpl(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2481constructorimpl(float f, float f2, float f3, float f4) {
        Companion companion = Companion;
        return m2482constructorimpl(VRectKt.pack(companion.toBits(f), companion.toBits(f2), companion.toBits(f3), companion.toBits(f4)));
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m2500toLongimpl(long j) {
        return j;
    }
}
