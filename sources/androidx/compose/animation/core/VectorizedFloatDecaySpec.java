package androidx.compose.animation.core;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VectorizedFloatDecaySpec {
    public float absVelocityThreshold;
    public FloatDecayAnimationSpec floatDecaySpec;
    public AnimationVector targetVector;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    public final AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        if (this.valueVector == null) {
            this.valueVector = animationVector.newVector$animation_core_release();
        }
        AnimationVector animationVector3 = this.valueVector;
        if (animationVector3 == null) {
            animationVector3 = null;
        }
        int size$animation_core_release = animationVector3.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector4 = this.valueVector;
            if (animationVector4 == null) {
                animationVector4 = null;
            }
            animationVector4.set$animation_core_release(this.floatDecaySpec.getValueFromNanos(animationVector.get$animation_core_release(i), animationVector2.get$animation_core_release(i), j), i);
        }
        AnimationVector animationVector5 = this.valueVector;
        if (animationVector5 == null) {
            return null;
        }
        return animationVector5;
    }

    public final AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        if (this.velocityVector == null) {
            this.velocityVector = animationVector.newVector$animation_core_release();
        }
        AnimationVector animationVector3 = this.velocityVector;
        if (animationVector3 == null) {
            animationVector3 = null;
        }
        int size$animation_core_release = animationVector3.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector4 = this.velocityVector;
            if (animationVector4 == null) {
                animationVector4 = null;
            }
            FloatDecayAnimationSpec floatDecayAnimationSpec = this.floatDecaySpec;
            animationVector.getClass();
            animationVector4.set$animation_core_release(floatDecayAnimationSpec.getVelocityFromNanos(animationVector2.get$animation_core_release(i), j), i);
        }
        AnimationVector animationVector5 = this.velocityVector;
        if (animationVector5 == null) {
            return null;
        }
        return animationVector5;
    }
}
