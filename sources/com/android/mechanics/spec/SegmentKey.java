package com.android.mechanics.spec;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentKey {
    public final InputDirection direction;
    public final BreakpointKey maxBreakpoint;
    public final BreakpointKey minBreakpoint;

    public SegmentKey(BreakpointKey breakpointKey, BreakpointKey breakpointKey2, InputDirection inputDirection) {
        this.minBreakpoint = breakpointKey;
        this.maxBreakpoint = breakpointKey2;
        this.direction = inputDirection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentKey)) {
            return false;
        }
        SegmentKey segmentKey = (SegmentKey) obj;
        return Intrinsics.areEqual(this.minBreakpoint, segmentKey.minBreakpoint) && Intrinsics.areEqual(this.maxBreakpoint, segmentKey.maxBreakpoint) && this.direction == segmentKey.direction;
    }

    public final int hashCode() {
        return this.direction.hashCode() + ((this.maxBreakpoint.identity.hashCode() + (this.minBreakpoint.identity.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SegmentKey(min=" + this.minBreakpoint + ", max=" + this.maxBreakpoint + ", direction=" + this.direction + ")";
    }
}
