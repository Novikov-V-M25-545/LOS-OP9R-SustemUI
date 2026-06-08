package com.android.mechanics.spec;

import com.android.mechanics.haptics.SegmentHaptics$None;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentData {
    public final InputDirection direction;
    public final SegmentHaptics$None haptics;
    public final SegmentKey key;
    public final Mapping mapping;
    public final Breakpoint maxBreakpoint;
    public final Breakpoint minBreakpoint;
    public final MotionSpec spec;

    public SegmentData(MotionSpec motionSpec, Breakpoint breakpoint, Breakpoint breakpoint2, InputDirection inputDirection, Mapping mapping, SegmentHaptics$None segmentHaptics$None) {
        this.spec = motionSpec;
        this.minBreakpoint = breakpoint;
        this.maxBreakpoint = breakpoint2;
        this.direction = inputDirection;
        this.mapping = mapping;
        this.haptics = segmentHaptics$None;
        this.key = new SegmentKey(breakpoint.key, breakpoint2.key, inputDirection);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentData)) {
            return false;
        }
        SegmentData segmentData = (SegmentData) obj;
        return Intrinsics.areEqual(this.spec, segmentData.spec) && Intrinsics.areEqual(this.minBreakpoint, segmentData.minBreakpoint) && Intrinsics.areEqual(this.maxBreakpoint, segmentData.maxBreakpoint) && this.direction == segmentData.direction && Intrinsics.areEqual(this.mapping, segmentData.mapping) && Intrinsics.areEqual(this.haptics, segmentData.haptics);
    }

    public final Breakpoint getEntryBreakpoint() {
        int iOrdinal = this.direction.ordinal();
        if (iOrdinal == 0) {
            return this.maxBreakpoint;
        }
        if (iOrdinal == 1) {
            return this.minBreakpoint;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int hashCode() {
        return this.haptics.hashCode() + ((this.mapping.hashCode() + ((this.direction.hashCode() + ((this.maxBreakpoint.hashCode() + ((this.minBreakpoint.hashCode() + (this.spec.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean isValidForInput(float f, InputDirection inputDirection) {
        if (inputDirection != this.direction) {
            return false;
        }
        int iOrdinal = inputDirection.ordinal();
        if (iOrdinal == 0) {
            return f > this.minBreakpoint.position;
        }
        if (iOrdinal == 1) {
            return f < this.maxBreakpoint.position;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String toString() {
        return "SegmentData(key=" + this.key + ", range=" + RangesKt.rangeTo(this.minBreakpoint.position, this.maxBreakpoint.position) + ", mapping=" + this.mapping + ", segmentHaptics: " + this.haptics + ")";
    }
}
