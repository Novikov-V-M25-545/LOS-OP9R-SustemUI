package androidx.compose.animation.core;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DecayAnimationSpecKt {
    public static final float calculateTargetValue(DecayAnimationSpecImpl decayAnimationSpecImpl, float f, float f2) {
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        VectorizedFloatDecaySpec vectorizedFloatDecaySpecVectorize = decayAnimationSpecImpl.vectorize();
        if (vectorizedFloatDecaySpecVectorize.targetVector == null) {
            vectorizedFloatDecaySpecVectorize.targetVector = new AnimationVector1D(0.0f);
        }
        AnimationVector animationVector = vectorizedFloatDecaySpecVectorize.targetVector;
        if (animationVector == null) {
            animationVector = null;
        }
        int size$animation_core_release = animationVector.getSize$animation_core_release();
        int i = 0;
        while (i < size$animation_core_release) {
            AnimationVector animationVector2 = vectorizedFloatDecaySpecVectorize.targetVector;
            if (animationVector2 == null) {
                animationVector2 = null;
            }
            animationVector2.set$animation_core_release(vectorizedFloatDecaySpecVectorize.floatDecaySpec.getTargetValue(i == 0 ? f : 0.0f, i == 0 ? f2 : 0.0f), i);
            i++;
        }
        AnimationVector animationVector3 = vectorizedFloatDecaySpecVectorize.targetVector;
        return ((AnimationVector1D) (animationVector3 != null ? animationVector3 : null)).value;
    }
}
