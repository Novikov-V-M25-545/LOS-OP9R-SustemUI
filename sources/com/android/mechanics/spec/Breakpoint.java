package com.android.mechanics.spec;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.spring.SpringParameters;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Breakpoint implements Comparable {
    public static final Breakpoint maxLimit;
    public static final Breakpoint minLimit;
    public final BreakpointHaptics$None breakpointHaptics;
    public final Guarantee$None guarantee;
    public final BreakpointKey key;
    public final float position;
    public final long spring;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        /* JADX INFO: renamed from: create-vb50M2U$frameworks__libs__systemui__mechanics__android_common__mechanics, reason: not valid java name */
        public static Breakpoint m875xb11c5ed7(BreakpointKey breakpointKey, float f, long j, Guarantee$None guarantee$None, BreakpointHaptics$None breakpointHaptics$None) {
            return Intrinsics.areEqual(breakpointKey, BreakpointKey.MinLimit) ? Breakpoint.minLimit : Intrinsics.areEqual(breakpointKey, BreakpointKey.MaxLimit) ? Breakpoint.maxLimit : new Breakpoint(breakpointKey, f, j, guarantee$None, breakpointHaptics$None);
        }
    }

    static {
        BreakpointKey breakpointKey = BreakpointKey.MinLimit;
        long j = SpringParameters.Snap;
        Guarantee$None guarantee$None = Guarantee$None.INSTANCE;
        BreakpointHaptics$None breakpointHaptics$None = BreakpointHaptics$None.INSTANCE;
        minLimit = new Breakpoint(breakpointKey, Float.NEGATIVE_INFINITY, j, guarantee$None, breakpointHaptics$None);
        maxLimit = new Breakpoint(BreakpointKey.MaxLimit, Float.POSITIVE_INFINITY, j, guarantee$None, breakpointHaptics$None);
    }

    public Breakpoint(BreakpointKey breakpointKey, float f, long j, Guarantee$None guarantee$None, BreakpointHaptics$None breakpointHaptics$None) {
        this.key = breakpointKey;
        this.position = f;
        this.spring = j;
        this.guarantee = guarantee$None;
        this.breakpointHaptics = breakpointHaptics$None;
        if (Intrinsics.areEqual(breakpointKey, BreakpointKey.MinLimit)) {
            if (f != Float.NEGATIVE_INFINITY) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        } else if (Intrinsics.areEqual(breakpointKey, BreakpointKey.MaxLimit)) {
            if (f != Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        } else if ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) >= 2139095040) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.position, ((Breakpoint) obj).position);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Breakpoint)) {
            return false;
        }
        Breakpoint breakpoint = (Breakpoint) obj;
        return Intrinsics.areEqual(this.key, breakpoint.key) && Float.compare(this.position, breakpoint.position) == 0 && SpringParameters.m896equalsimpl0(this.spring, breakpoint.spring) && Intrinsics.areEqual(this.guarantee, breakpoint.guarantee) && Intrinsics.areEqual(this.breakpointHaptics, breakpoint.breakpointHaptics);
    }

    public final int hashCode() {
        int iM = FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(this.key.identity.hashCode() * 31, this.position, 31);
        long j = this.spring;
        int i = SpringParameters.$r8$clinit;
        int iM2 = Scale$$ExternalSyntheticOutline0.m(iM, 31, j);
        this.guarantee.getClass();
        return this.breakpointHaptics.hashCode() + ((iM2 - 1260500794) * 31);
    }

    public final String toString() {
        return "Breakpoint(key=" + this.key + ", position=" + this.position + ", spring=" + SpringParameters.m898toStringimpl(this.spring) + ", guarantee=" + this.guarantee + ", breakpointHaptics=" + this.breakpointHaptics + ")";
    }
}
