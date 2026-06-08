package androidx.compose.ui.node;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DistanceAndFlags {
    /* JADX INFO: renamed from: compareTo-9YPOF3E, reason: not valid java name */
    public static final int m577compareTo9YPOF3E(long j, long j2) {
        boolean zM580isInLayerimpl = m580isInLayerimpl(j);
        if (zM580isInLayerimpl != m580isInLayerimpl(j2)) {
            return zM580isInLayerimpl ? -1 : 1;
        }
        return (Math.min(m578getDistanceimpl(j), m578getDistanceimpl(j2)) >= 0.0f && m579isInExpandedBoundsimpl(j) != m579isInExpandedBoundsimpl(j2)) ? m579isInExpandedBoundsimpl(j) ? -1 : 1 : (int) Math.signum(m578getDistanceimpl(j) - m578getDistanceimpl(j2));
    }

    /* JADX INFO: renamed from: getDistance-impl, reason: not valid java name */
    public static final float m578getDistanceimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: isInExpandedBounds-impl, reason: not valid java name */
    public static final boolean m579isInExpandedBoundsimpl(long j) {
        return (j & 2) != 0;
    }

    /* JADX INFO: renamed from: isInLayer-impl, reason: not valid java name */
    public static final boolean m580isInLayerimpl(long j) {
        return (j & 1) != 0;
    }
}
