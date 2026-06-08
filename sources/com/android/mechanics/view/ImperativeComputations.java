package com.android.mechanics.view;

import android.animation.ValueAnimator;
import com.android.mechanics.impl.Computations;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ImperativeComputations extends Computations {
    public ValueAnimator animationFrameDriver;
    public long currentAnimationTimeNanos;
    public float currentInput;
    public float directMappedVelocity;
    public DistanceGestureContext gestureContext;
    public boolean isActive;
    public boolean isAnimatingUninterrupted;
    public String label;
    public DiscontinuityAnimation lastAnimation;
    public InputDirection lastDirection;
    public long lastFrameTimeNanos;
    public float lastGestureDragOffset;
    public long lastGuaranteeState;
    public float lastInput;
    public SegmentData lastSegment;
    public long lastSpringState;
    public List listeners;
    public ViewMotionValue motionValue;
    public MotionSpec spec;
    public float stableThreshold;

    @Override // com.android.mechanics.impl.Computations
    public final long getCurrentAnimationTimeNanos() {
        return this.currentAnimationTimeNanos;
    }

    @Override // com.android.mechanics.impl.Computations
    public final InputDirection getCurrentDirection() {
        return this.gestureContext.direction;
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getCurrentInput() {
        return this.currentInput;
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getDirectMappedVelocity() {
        return this.directMappedVelocity;
    }

    @Override // com.android.mechanics.impl.Computations
    public final String getLabel() {
        return this.label;
    }

    @Override // com.android.mechanics.impl.Computations
    public final DiscontinuityAnimation getLastAnimation() {
        return this.lastAnimation;
    }

    @Override // com.android.mechanics.impl.Computations
    public final long getLastFrameTimeNanos() {
        return this.lastFrameTimeNanos;
    }

    @Override // com.android.mechanics.impl.Computations
    /* JADX INFO: renamed from: getLastGuaranteeState-uOrO5Yk */
    public final long mo870getLastGuaranteeStateuOrO5Yk() {
        return this.lastGuaranteeState;
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getLastInput() {
        return this.lastInput;
    }

    @Override // com.android.mechanics.impl.Computations
    public final SegmentData getLastSegment() {
        return this.lastSegment;
    }

    @Override // com.android.mechanics.impl.Computations
    /* JADX INFO: renamed from: getLastSpringState-cKNkDq8 */
    public final long mo871getLastSpringStatecKNkDq8() {
        return this.lastSpringState;
    }

    @Override // com.android.mechanics.impl.Computations
    public final MotionSpec getSpec() {
        return this.spec;
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getStableThreshold() {
        return this.stableThreshold;
    }
}
