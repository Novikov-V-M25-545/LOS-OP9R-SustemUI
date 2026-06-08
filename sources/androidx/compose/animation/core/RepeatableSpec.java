package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RepeatableSpec implements FiniteAnimationSpec {
    public DurationBasedAnimationSpec animation;
    public long initialStartOffset;
    public int iterations;
    public RepeatMode repeatMode;

    public final boolean equals(Object obj) {
        if (obj instanceof RepeatableSpec) {
            RepeatableSpec repeatableSpec = (RepeatableSpec) obj;
            if (repeatableSpec.iterations == this.iterations && repeatableSpec.animation.equals(this.animation) && repeatableSpec.repeatMode == this.repeatMode && repeatableSpec.initialStartOffset == this.initialStartOffset) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.initialStartOffset) + ((this.repeatMode.hashCode() + ((this.animation.hashCode() + (this.iterations * 31)) * 31)) * 31);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final VectorizedFiniteAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        int i = this.iterations;
        VectorizedDurationBasedAnimationSpec vectorizedDurationBasedAnimationSpecVectorize = this.animation.vectorize(twoWayConverterImpl);
        RepeatMode repeatMode = this.repeatMode;
        long j = this.initialStartOffset;
        VectorizedRepeatableSpec vectorizedRepeatableSpec = new VectorizedRepeatableSpec();
        vectorizedRepeatableSpec.iterations = i;
        vectorizedRepeatableSpec.animation = vectorizedDurationBasedAnimationSpecVectorize;
        vectorizedRepeatableSpec.repeatMode = repeatMode;
        if (i < 1) {
            throw new IllegalArgumentException("Iterations count can't be less than 1");
        }
        vectorizedRepeatableSpec.durationNanos = ((long) (vectorizedDurationBasedAnimationSpecVectorize.getDurationMillis() + vectorizedDurationBasedAnimationSpecVectorize.getDelayMillis())) * 1000000;
        vectorizedRepeatableSpec.initialOffsetNanos = j * 1000000;
        VarHandle.storeStoreFence();
        return vectorizedRepeatableSpec;
    }
}
