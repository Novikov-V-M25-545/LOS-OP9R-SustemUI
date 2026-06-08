package com.android.mechanics.impl;

import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.spec.DirectionalMotionSpec;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SegmentSemanticValues;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValue;
import com.android.mechanics.spring.SpringParameters;
import com.android.mechanics.spring.SpringState;
import com.android.mechanics.spring.SpringStateKt;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Computations {
    public DiscontinuityAnimation memoizedAnimation;
    public long memoizedAnimationTimeNanos;
    public ComputedValues memoizedComputedValues;
    public InputDirection memoizedDirection;
    public float memoizedInput;
    public MotionSpec memoizedSpec;
    public long memoizedSpringState;
    public long memoizedTimeNanos;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ComputedValues {
        public final DiscontinuityAnimation animation;
        public final BreakpointHaptics$None breakpointHaptics;
        public final long guarantee;
        public final SegmentData segment;

        public ComputedValues(SegmentData segmentData, long j, DiscontinuityAnimation discontinuityAnimation, BreakpointHaptics$None breakpointHaptics$None) {
            this.segment = segmentData;
            this.guarantee = j;
            this.animation = discontinuityAnimation;
            this.breakpointHaptics = breakpointHaptics$None;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SegmentChangeType.values().length];
            try {
                SegmentChangeType segmentChangeType = SegmentChangeType.Same;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                SegmentChangeType segmentChangeType2 = SegmentChangeType.Same;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                SegmentChangeType segmentChangeType3 = SegmentChangeType.Same;
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                SegmentChangeType segmentChangeType4 = SegmentChangeType.Same;
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                SegmentChangeType segmentChangeType5 = SegmentChangeType.Same;
                iArr[3] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Computations() {
        MotionSpec motionSpec = MotionSpec.InitiallyUndefined;
        this.memoizedSpec = motionSpec;
        this.memoizedInput = Float.MIN_VALUE;
        this.memoizedAnimationTimeNanos = Long.MIN_VALUE;
        InputDirection inputDirection = InputDirection.Min;
        this.memoizedDirection = inputDirection;
        this.memoizedComputedValues = new ComputedValues(motionSpec.segmentAtInput(Float.MIN_VALUE, inputDirection), GuaranteeState.Inactive, DiscontinuityAnimation.None, BreakpointHaptics$None.INSTANCE);
        this.memoizedTimeNanos = Long.MIN_VALUE;
        this.memoizedSpringState = SpringState.AtRest;
    }

    public final float computeDirectMappedVelocity(long j) {
        return (float) (((double) ((Intrinsics.areEqual(getLastSegment().spec, getSpec()) && getLastSegment().isValidForInput(getCurrentInput(), getCurrentDirection())) ? getLastSegment().mapping.map(getCurrentInput()) - getLastSegment().mapping.map(getLastInput()) : (SpringState.m900getDisplacementimpl(m873getCurrentSpringStatecKNkDq8()) - SpringState.m900getDisplacementimpl(mo871getLastSpringStatecKNkDq8())) + (getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().segment.mapping.map(getCurrentInput()) - getLastSegment().mapping.map(getLastInput())))) / (j / 1.0E9d));
    }

    public final Object computedSemanticState(SemanticKey semanticKey) {
        Object obj;
        Object obj2;
        SegmentData lastSegment = isSameSegmentAndAtRest() ? getLastSegment() : getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().segment;
        MotionSpec motionSpec = lastSegment.spec;
        SegmentKey segmentKey = lastSegment.key;
        motionSpec.getClass();
        DirectionalMotionSpec directionalMotionSpec = motionSpec.get(segmentKey.direction);
        List list = directionalMotionSpec.semantics;
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (Intrinsics.areEqual(((SegmentSemanticValues) obj).key, semanticKey)) {
                break;
            }
            i2++;
        }
        SegmentSemanticValues segmentSemanticValues = (SegmentSemanticValues) obj;
        if (segmentSemanticValues != null) {
            int iFindSegmentIndex = directionalMotionSpec.findSegmentIndex(segmentKey);
            if (iFindSegmentIndex >= 0) {
                return segmentSemanticValues.values.get(iFindSegmentIndex);
            }
            throw new NoSuchElementException();
        }
        List list2 = motionSpec.semantics;
        int size2 = list2.size();
        while (true) {
            if (i >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i);
            if (Intrinsics.areEqual(((SemanticValue) obj2).key, semanticKey)) {
                break;
            }
            i++;
        }
        SemanticValue semanticValue = (SemanticValue) obj2;
        if (semanticValue != null) {
            return semanticValue.value;
        }
        return null;
    }

    public final boolean getComputedIsStable() {
        if (isSameSegmentAndAtRest()) {
            return true;
        }
        return SpringState.m899equalsimpl0(m873getCurrentSpringStatecKNkDq8(), SpringState.AtRest);
    }

    public final float getComputedOutput() {
        if (isSameSegmentAndAtRest()) {
            return getLastSegment().mapping.map(getCurrentInput());
        }
        return SpringState.m900getDisplacementimpl(m873getCurrentSpringStatecKNkDq8()) + (isSameSegmentAndAtRest() ? getLastSegment().mapping.map(getCurrentInput()) : getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().segment.mapping.map(getCurrentInput()));
    }

    public abstract long getCurrentAnimationTimeNanos();

    /* JADX WARN: Removed duplicated region for block: B:131:0x0327 A[LOOP:0: B:100:0x0206->B:131:0x0327, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0338 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.mechanics.impl.Computations.ComputedValues getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        /*
            Method dump skipped, instruction units count: 1181
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.impl.Computations.getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics():com.android.mechanics.impl.Computations$ComputedValues");
    }

    public abstract InputDirection getCurrentDirection();

    public abstract float getCurrentInput();

    /* JADX INFO: renamed from: getCurrentSpringState-cKNkDq8, reason: not valid java name */
    public final long m873getCurrentSpringStatecKNkDq8() {
        DiscontinuityAnimation discontinuityAnimation = getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().animation;
        long currentAnimationTimeNanos = getCurrentAnimationTimeNanos();
        if (Intrinsics.areEqual(this.memoizedAnimation, discontinuityAnimation) && this.memoizedTimeNanos == currentAnimationTimeNanos) {
            return this.memoizedSpringState;
        }
        this.memoizedAnimation = discontinuityAnimation;
        this.memoizedTimeNanos = currentAnimationTimeNanos;
        long j = discontinuityAnimation.springStartState;
        long j2 = SpringState.AtRest;
        if (!SpringState.m899equalsimpl0(j, j2)) {
            long jM902calculateUpdatedStateHmwrNDQ = SpringStateKt.m902calculateUpdatedStateHmwrNDQ(discontinuityAnimation.springStartState, currentAnimationTimeNanos - discontinuityAnimation.springStartTimeNanos, discontinuityAnimation.springParameters);
            long j3 = discontinuityAnimation.springParameters;
            float stableThreshold = getStableThreshold();
            if (!SpringState.m899equalsimpl0(jM902calculateUpdatedStateHmwrNDQ, j2)) {
                if ((SpringState.m901getVelocityimpl(jM902calculateUpdatedStateHmwrNDQ) * SpringState.m901getVelocityimpl(jM902calculateUpdatedStateHmwrNDQ)) + (SpringState.m900getDisplacementimpl(jM902calculateUpdatedStateHmwrNDQ) * SpringState.m900getDisplacementimpl(jM902calculateUpdatedStateHmwrNDQ) * SpringParameters.m897getStiffnessimpl(j3)) > SpringParameters.m897getStiffnessimpl(j3) * stableThreshold * stableThreshold) {
                    j2 = jM902calculateUpdatedStateHmwrNDQ;
                }
            }
        }
        this.memoizedSpringState = j2;
        return j2;
    }

    public abstract float getDirectMappedVelocity();

    public abstract String getLabel();

    public abstract DiscontinuityAnimation getLastAnimation();

    public abstract long getLastFrameTimeNanos();

    /* JADX INFO: renamed from: getLastGuaranteeState-uOrO5Yk */
    public abstract long mo870getLastGuaranteeStateuOrO5Yk();

    public abstract float getLastInput();

    public abstract SegmentData getLastSegment();

    /* JADX INFO: renamed from: getLastSpringState-cKNkDq8 */
    public abstract long mo871getLastSpringStatecKNkDq8();

    public abstract MotionSpec getSpec();

    public abstract float getStableThreshold();

    public final boolean isSameSegmentAndAtRest() {
        long jMo871getLastSpringStatecKNkDq8 = mo871getLastSpringStatecKNkDq8();
        int i = SpringState.$r8$clinit;
        return SpringState.m899equalsimpl0(jMo871getLastSpringStatecKNkDq8, SpringState.AtRest) && Intrinsics.areEqual(getLastSegment().spec, getSpec()) && getLastSegment().isValidForInput(getCurrentInput(), getCurrentDirection());
    }
}
