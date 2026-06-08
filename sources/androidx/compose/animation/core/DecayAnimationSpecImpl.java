package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DecayAnimationSpecImpl {
    public FloatDecayAnimationSpec floatDecaySpec;

    public final VectorizedFloatDecaySpec vectorize() {
        FloatDecayAnimationSpec floatDecayAnimationSpec = this.floatDecaySpec;
        VectorizedFloatDecaySpec vectorizedFloatDecaySpec = new VectorizedFloatDecaySpec();
        vectorizedFloatDecaySpec.floatDecaySpec = floatDecayAnimationSpec;
        vectorizedFloatDecaySpec.absVelocityThreshold = floatDecayAnimationSpec.getAbsVelocityThreshold();
        VarHandle.storeStoreFence();
        return vectorizedFloatDecaySpec;
    }
}
