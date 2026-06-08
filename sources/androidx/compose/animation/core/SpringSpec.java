package androidx.compose.animation.core;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SpringSpec implements FiniteAnimationSpec {
    public final float dampingRatio;
    public final float stiffness;
    public final Object visibilityThreshold;

    public SpringSpec(float f, float f2, Object obj) {
        this.dampingRatio = f;
        this.stiffness = f2;
        this.visibilityThreshold = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SpringSpec) {
            SpringSpec springSpec = (SpringSpec) obj;
            if (springSpec.dampingRatio == this.dampingRatio && springSpec.stiffness == this.stiffness && Intrinsics.areEqual(springSpec.visibilityThreshold, this.visibilityThreshold)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.visibilityThreshold;
        return Float.hashCode(this.stiffness) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m((obj != null ? obj.hashCode() : 0) * 31, this.dampingRatio, 31);
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public final VectorizedSpringSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        VectorizedAnimationSpecKt$createSpringAnimations$1 vectorizedAnimationSpecKt$createSpringAnimations$1;
        Object obj = this.visibilityThreshold;
        AnimationVector animationVector = obj == null ? null : (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
        int[] iArr = VectorizedAnimationSpecKt.EmptyIntArray;
        float f = this.dampingRatio;
        float f2 = this.stiffness;
        if (animationVector != null) {
            int i = 0;
            vectorizedAnimationSpecKt$createSpringAnimations$1 = new VectorizedAnimationSpecKt$createSpringAnimations$1(i);
            int size$animation_core_release = animationVector.getSize$animation_core_release();
            FloatSpringSpec[] floatSpringSpecArr = new FloatSpringSpec[size$animation_core_release];
            while (i < size$animation_core_release) {
                floatSpringSpecArr[i] = new FloatSpringSpec(f, f2, animationVector.get$animation_core_release(i));
                i++;
            }
            vectorizedAnimationSpecKt$createSpringAnimations$1.anims = floatSpringSpecArr;
            VarHandle.storeStoreFence();
        } else {
            vectorizedAnimationSpecKt$createSpringAnimations$1 = new VectorizedAnimationSpecKt$createSpringAnimations$1(1);
            vectorizedAnimationSpecKt$createSpringAnimations$1.anims = new FloatSpringSpec(f, f2, 0.01f);
            VarHandle.storeStoreFence();
        }
        VectorizedSpringSpec vectorizedSpringSpec = new VectorizedSpringSpec();
        vectorizedSpringSpec.$$delegate_0 = new VectorizedFloatAnimationSpec(vectorizedAnimationSpecKt$createSpringAnimations$1);
        VarHandle.storeStoreFence();
        return vectorizedSpringSpec;
    }

    public /* synthetic */ SpringSpec(int i, Object obj) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }
}
