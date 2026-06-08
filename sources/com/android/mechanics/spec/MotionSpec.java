package com.android.mechanics.spec;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spring.SpringParameters;
import com.android.mechanics.spring.SpringParametersKt;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MotionSpec {
    public static final long DefaultResetSpring = SpringParametersKt.SpringParameters(1400.0f, 1.0f);
    public static final MotionSpec InitiallyUndefined;
    public final DirectionalMotionSpec maxDirection;
    public final DirectionalMotionSpec minDirection;
    public final long resetSpring;
    public final Map segmentHandlers;
    public final List semantics;

    static {
        new MotionSpec(DirectionalMotionSpec.Identity, null, 0L, null, null, 30);
        InitiallyUndefined = new MotionSpec(DirectionalMotionSpec.InitiallyUndefined, null, 0L, null, null, 30);
    }

    public MotionSpec(DirectionalMotionSpec directionalMotionSpec, DirectionalMotionSpec directionalMotionSpec2, long j, Map map, List list) {
        this.maxDirection = directionalMotionSpec;
        this.minDirection = directionalMotionSpec2;
        this.resetSpring = j;
        this.segmentHandlers = map;
        this.semantics = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionSpec)) {
            return false;
        }
        MotionSpec motionSpec = (MotionSpec) obj;
        return Intrinsics.areEqual(this.maxDirection, motionSpec.maxDirection) && Intrinsics.areEqual(this.minDirection, motionSpec.minDirection) && SpringParameters.m896equalsimpl0(this.resetSpring, motionSpec.resetSpring) && Intrinsics.areEqual(this.segmentHandlers, motionSpec.segmentHandlers) && Intrinsics.areEqual(this.semantics, motionSpec.semantics);
    }

    public final DirectionalMotionSpec get(InputDirection inputDirection) {
        int iOrdinal = inputDirection.ordinal();
        if (iOrdinal == 0) {
            return this.minDirection;
        }
        if (iOrdinal == 1) {
            return this.maxDirection;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int hashCode() {
        int iHashCode = (this.minDirection.hashCode() + (this.maxDirection.hashCode() * 31)) * 31;
        int i = SpringParameters.$r8$clinit;
        return this.semantics.hashCode() + ((this.segmentHandlers.hashCode() + Scale$$ExternalSyntheticOutline0.m(iHashCode, 31, this.resetSpring)) * 31);
    }

    public final SegmentData segmentAtInput(float f, InputDirection inputDirection) {
        int i;
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        DirectionalMotionSpec directionalMotionSpec = get(inputDirection);
        directionalMotionSpec.getClass();
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List list = directionalMotionSpec.breakpoints;
        Float fValueOf = Float.valueOf(f);
        int size = list.size();
        CollectionsKt__CollectionsKt.rangeCheck$CollectionsKt__CollectionsKt(list.size(), size);
        int i2 = size - 1;
        int i3 = 0;
        while (true) {
            if (i3 > i2) {
                i = -(i3 + 1);
                break;
            }
            i = (i3 + i2) >>> 1;
            int iCompareValues = ComparisonsKt___ComparisonsJvmKt.compareValues(Float.valueOf(((Breakpoint) list.get(i)).position), fValueOf);
            if (iCompareValues >= 0) {
                if (iCompareValues <= 0) {
                    break;
                }
                i2 = i - 1;
            } else {
                i3 = i + 1;
            }
        }
        if (i < 0) {
            i = (-i) - 2;
        }
        if (i < 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i >= directionalMotionSpec.breakpoints.size() - 1) {
            throw new IllegalStateException("Check failed.");
        }
        if (inputDirection == InputDirection.Min && ((Breakpoint) directionalMotionSpec.breakpoints.get(i)).position == f) {
            i--;
        }
        return new SegmentData(this, (Breakpoint) directionalMotionSpec.breakpoints.get(i), (Breakpoint) directionalMotionSpec.breakpoints.get(i + 1), inputDirection, (Mapping) directionalMotionSpec.mappings.get(i), (SegmentHaptics$None) directionalMotionSpec.haptics.get(i));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        DirectionalMotionSpec directionalMotionSpec = this.minDirection;
        DirectionalMotionSpec directionalMotionSpec2 = this.maxDirection;
        if (Intrinsics.areEqual(directionalMotionSpec, directionalMotionSpec2)) {
            sb.append("unidirectional:\n");
            sb.append(StringsKt__IndentKt.prependIndent(MotionSpecDebugFormatterKt.toDebugString(directionalMotionSpec), "  "));
            sb.append('\n');
        } else {
            sb.append("maxDirection:\n");
            sb.append(StringsKt__IndentKt.prependIndent(MotionSpecDebugFormatterKt.toDebugString(directionalMotionSpec2), "  "));
            sb.append("\nminDirection:\n");
            sb.append(StringsKt__IndentKt.prependIndent(MotionSpecDebugFormatterKt.toDebugString(directionalMotionSpec), "  "));
            sb.append('\n');
        }
        if (!this.segmentHandlers.isEmpty()) {
            sb.append("segmentHandlers:\n");
            for (SegmentKey segmentKey : this.segmentHandlers.keySet()) {
                MotionSpecDebugFormatterKt.appendIndent(sb, 2);
                MotionSpecDebugFormatterKt.appendBreakpointKey(sb, segmentKey.minBreakpoint);
                sb.append(segmentKey.direction == InputDirection.Min ? " << " : " >> ");
                MotionSpecDebugFormatterKt.appendBreakpointKey(sb, segmentKey.maxBreakpoint);
                sb.append('\n');
            }
        }
        return StringsKt.trim(sb.toString()).toString();
    }

    public MotionSpec(DirectionalMotionSpec directionalMotionSpec, DirectionalMotionSpec directionalMotionSpec2, long j, Map map, List list, int i) {
        this(directionalMotionSpec, (i & 2) != 0 ? directionalMotionSpec : directionalMotionSpec2, (i & 4) != 0 ? DefaultResetSpring : j, (i & 8) != 0 ? MapsKt.emptyMap() : map, (i & 16) != 0 ? EmptyList.INSTANCE : list);
    }
}
