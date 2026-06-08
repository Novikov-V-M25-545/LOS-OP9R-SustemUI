package androidx.compose.animation.core;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimationVectorsKt {
    public static final AnimationVector copy(AnimationVector animationVector) {
        AnimationVector animationVectorNewVector$animation_core_release = animationVector.newVector$animation_core_release();
        int size$animation_core_release = animationVectorNewVector$animation_core_release.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            animationVectorNewVector$animation_core_release.set$animation_core_release(animationVector.get$animation_core_release(i), i);
        }
        return animationVectorNewVector$animation_core_release;
    }
}
