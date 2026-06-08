package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DecayAnimation implements Animation {
    public final VectorizedFloatDecaySpec animationSpec;
    public final long durationNanos;
    public final AnimationVector endVelocity;
    public final Object initialValue;
    public final AnimationVector initialValueVector;
    public final AnimationVector initialVelocityVector;
    public final Object targetValue;
    public final TwoWayConverterImpl typeConverter;

    public DecayAnimation(DecayAnimationSpecImpl decayAnimationSpecImpl, TwoWayConverterImpl twoWayConverterImpl, Object obj, AnimationVector animationVector) {
        VectorizedFloatDecaySpec vectorizedFloatDecaySpecVectorize = decayAnimationSpecImpl.vectorize();
        FloatDecayAnimationSpec floatDecayAnimationSpec = vectorizedFloatDecaySpecVectorize.floatDecaySpec;
        this.animationSpec = vectorizedFloatDecaySpecVectorize;
        this.typeConverter = twoWayConverterImpl;
        this.initialValue = obj;
        AnimationVector animationVector2 = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
        this.initialValueVector = animationVector2;
        this.initialVelocityVector = AnimationVectorsKt.copy(animationVector);
        Function1 function1 = twoWayConverterImpl.convertFromVector;
        if (vectorizedFloatDecaySpecVectorize.targetVector == null) {
            vectorizedFloatDecaySpecVectorize.targetVector = animationVector2.newVector$animation_core_release();
        }
        AnimationVector animationVector3 = vectorizedFloatDecaySpecVectorize.targetVector;
        int size$animation_core_release = (animationVector3 == null ? null : animationVector3).getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector4 = vectorizedFloatDecaySpecVectorize.targetVector;
            if (animationVector4 == null) {
                animationVector4 = null;
            }
            animationVector4.set$animation_core_release(floatDecayAnimationSpec.getTargetValue(animationVector2.get$animation_core_release(i), animationVector.get$animation_core_release(i)), i);
        }
        AnimationVector animationVector5 = vectorizedFloatDecaySpecVectorize.targetVector;
        this.targetValue = function1.invoke(animationVector5 == null ? null : animationVector5);
        if (vectorizedFloatDecaySpecVectorize.velocityVector == null) {
            vectorizedFloatDecaySpecVectorize.velocityVector = animationVector2.newVector$animation_core_release();
        }
        AnimationVector animationVector6 = vectorizedFloatDecaySpecVectorize.velocityVector;
        int size$animation_core_release2 = (animationVector6 != null ? animationVector6 : null).getSize$animation_core_release();
        long jMax = 0;
        for (int i2 = 0; i2 < size$animation_core_release2; i2++) {
            animationVector2.getClass();
            jMax = Math.max(jMax, floatDecayAnimationSpec.getDurationNanos(animationVector.get$animation_core_release(i2)));
        }
        this.durationNanos = jMax;
        AnimationVector animationVectorCopy = AnimationVectorsKt.copy(this.animationSpec.getVelocityFromNanos(jMax, this.initialValueVector, animationVector));
        this.endVelocity = animationVectorCopy;
        int size$animation_core_release3 = animationVectorCopy.getSize$animation_core_release();
        for (int i3 = 0; i3 < size$animation_core_release3; i3++) {
            AnimationVector animationVector7 = this.endVelocity;
            float f = animationVector7.get$animation_core_release(i3);
            float f2 = this.animationSpec.absVelocityThreshold;
            animationVector7.set$animation_core_release(RangesKt.coerceIn(f, -f2, f2), i3);
        }
    }

    @Override // androidx.compose.animation.core.Animation
    public final long getDurationNanos() {
        return this.durationNanos;
    }

    @Override // androidx.compose.animation.core.Animation
    public final Object getTargetValue() {
        return this.targetValue;
    }

    @Override // androidx.compose.animation.core.Animation
    public final TwoWayConverterImpl getTypeConverter() {
        return this.typeConverter;
    }

    @Override // androidx.compose.animation.core.Animation
    public final Object getValueFromNanos(long j) {
        if (isFinishedFromNanos(j)) {
            return this.targetValue;
        }
        return this.typeConverter.convertFromVector.invoke(this.animationSpec.getValueFromNanos(j, this.initialValueVector, this.initialVelocityVector));
    }

    @Override // androidx.compose.animation.core.Animation
    public final AnimationVector getVelocityVectorFromNanos(long j) {
        if (isFinishedFromNanos(j)) {
            return this.endVelocity;
        }
        return this.animationSpec.getVelocityFromNanos(j, this.initialValueVector, this.initialVelocityVector);
    }

    @Override // androidx.compose.animation.core.Animation
    public final boolean isInfinite() {
        return false;
    }
}
