package com.android.systemui.plugins.keyguard;

import android.graphics.Rect;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VRect {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m2455constructorimpl(0, 0, 0, 0);
    private final long data;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: fromCenter-XIQ9OyY, reason: not valid java name */
        public final long m2476fromCenterXIQ9OyY(long j, long j2) {
            return VRect.m2458constructorimpl((short) (VPoint.m2361getXimpl(j) - (VPoint.m2361getXimpl(j2) / 2)), (short) (VPoint.m2362getYimpl(j) - (VPoint.m2362getYimpl(j2) / 2)), (short) ((VPoint.m2361getXimpl(j2) / 2) + VPoint.m2361getXimpl(j)), (short) ((VPoint.m2362getYimpl(j2) / 2) + VPoint.m2362getYimpl(j)));
        }

        /* JADX INFO: renamed from: fromLong-O3xew5g, reason: not valid java name */
        public final long m2477fromLongO3xew5g(long j) {
            return VRect.m2456constructorimpl(j);
        }

        /* JADX INFO: renamed from: fromTopLeft-XIQ9OyY, reason: not valid java name */
        public final long m2478fromTopLeftXIQ9OyY(long j, long j2) {
            return VRect.m2458constructorimpl((short) VPoint.m2361getXimpl(j), (short) VPoint.m2362getYimpl(j), (short) (VPoint.m2361getXimpl(j2) + VPoint.m2361getXimpl(j)), (short) (VPoint.m2362getYimpl(j2) + VPoint.m2362getYimpl(j)));
        }

        /* JADX INFO: renamed from: getZERO-sYc-EPQ, reason: not valid java name */
        public final long m2479getZEROsYcEPQ() {
            return VRect.ZERO;
        }

        private Companion() {
        }
    }

    private /* synthetic */ VRect(long j) {
        this.data = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VRect m2454boximpl(long j) {
        return new VRect(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2456constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: contains-PjKhEfY, reason: not valid java name */
    public static final boolean m2459containsPjKhEfY(long j, long j2) {
        return m2465getLeftimpl(j) < VPoint.m2361getXimpl(j2) && VPoint.m2361getXimpl(j2) < m2466getRightimpl(j) && m2468getTopimpl(j) < VPoint.m2362getYimpl(j2) && VPoint.m2362getYimpl(j2) < m2462getBottomimpl(j);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2460equalsimpl(long j, Object obj) {
        return (obj instanceof VRect) && j == ((VRect) obj).m2475unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2461equalsimpl0(long j, long j2) {
        return ULong.m2651equalsimpl0(j, j2);
    }

    /* JADX INFO: renamed from: getBottom-impl, reason: not valid java name */
    public static final int m2462getBottomimpl(long j) {
        return VRectKt.m2513unpackBottomVKZWuLQ(j);
    }

    /* JADX INFO: renamed from: getCenter-fngGk2o, reason: not valid java name */
    public static final long m2463getCenterfngGk2o(long j) {
        return VPoint.m2370plusd2Ar6aY(VPoint.m2353constructorimpl(m2465getLeftimpl(j), m2468getTopimpl(j)), VPoint.m2355divHu75qyY(m2467getSizefngGk2o(j), 2));
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final int m2464getHeightimpl(long j) {
        return m2462getBottomimpl(j) - m2468getTopimpl(j);
    }

    /* JADX INFO: renamed from: getLeft-impl, reason: not valid java name */
    public static final int m2465getLeftimpl(long j) {
        return VRectKt.m2514unpackLeftVKZWuLQ(j);
    }

    /* JADX INFO: renamed from: getRight-impl, reason: not valid java name */
    public static final int m2466getRightimpl(long j) {
        return VRectKt.m2515unpackRightVKZWuLQ(j);
    }

    /* JADX INFO: renamed from: getSize-fngGk2o, reason: not valid java name */
    public static final long m2467getSizefngGk2o(long j) {
        return VPoint.m2353constructorimpl(m2469getWidthimpl(j), m2464getHeightimpl(j));
    }

    /* JADX INFO: renamed from: getTop-impl, reason: not valid java name */
    public static final int m2468getTopimpl(long j) {
        return VRectKt.m2516unpackTopVKZWuLQ(j);
    }

    /* JADX INFO: renamed from: getWidth-impl, reason: not valid java name */
    public static final int m2469getWidthimpl(long j) {
        return m2466getRightimpl(j) - m2465getLeftimpl(j);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2470hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: toRect-impl, reason: not valid java name */
    public static final Rect m2472toRectimpl(long j) {
        return new Rect(m2465getLeftimpl(j), m2468getTopimpl(j), m2466getRightimpl(j), m2462getBottomimpl(j));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2473toStringimpl(long j) {
        int iM2465getLeftimpl = m2465getLeftimpl(j);
        int iM2468getTopimpl = m2468getTopimpl(j);
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(iM2465getLeftimpl, iM2468getTopimpl, "(", ", ", ") -> ("), m2466getRightimpl(j), ", ", m2462getBottomimpl(j), ")");
    }

    public boolean equals(Object obj) {
        return m2460equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m2474getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m2470hashCodeimpl(this.data);
    }

    public String toString() {
        return m2473toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2475unboximpl() {
        return this.data;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2457constructorimpl(Rect rect) {
        return m2458constructorimpl((short) rect.left, (short) rect.top, (short) rect.right, (short) rect.bottom);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2455constructorimpl(int i, int i2, int i3, int i4) {
        return m2458constructorimpl((short) i, (short) i2, (short) i3, (short) i4);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2458constructorimpl(short s, short s2, short s3, short s4) {
        return m2456constructorimpl(VRectKt.pack(s, s2, s3, s4));
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m2471toLongimpl(long j) {
        return j;
    }
}
