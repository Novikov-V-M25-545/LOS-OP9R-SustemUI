package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.Roundable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MagneticRoundableTarget {
    public static final MagneticRoundableTarget Empty = new MagneticRoundableTarget(null, null);
    public final MagneticRowListener magneticRowListener;
    public final Roundable roundable;

    public MagneticRoundableTarget(Roundable roundable, MagneticRowListener magneticRowListener) {
        this.roundable = roundable;
        this.magneticRowListener = magneticRowListener;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagneticRoundableTarget)) {
            return false;
        }
        MagneticRoundableTarget magneticRoundableTarget = (MagneticRoundableTarget) obj;
        return Intrinsics.areEqual(this.roundable, magneticRoundableTarget.roundable) && Intrinsics.areEqual(this.magneticRowListener, magneticRoundableTarget.magneticRowListener);
    }

    public final int hashCode() {
        Roundable roundable = this.roundable;
        int iHashCode = (roundable == null ? 0 : roundable.hashCode()) * 31;
        MagneticRowListener magneticRowListener = this.magneticRowListener;
        return iHashCode + (magneticRowListener != null ? magneticRowListener.hashCode() : 0);
    }

    public final String toString() {
        return "MagneticRoundableTarget(roundable=" + this.roundable + ", magneticRowListener=" + this.magneticRowListener + ")";
    }
}
