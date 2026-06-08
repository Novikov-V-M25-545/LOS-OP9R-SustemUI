package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InfiniteRepeatableSpec implements AnimationSpec {
    public DurationBasedAnimationSpec animation;
    public long initialStartOffset;
    public RepeatMode repeatMode;

    public final boolean equals(Object obj) {
        if (obj instanceof InfiniteRepeatableSpec) {
            InfiniteRepeatableSpec infiniteRepeatableSpec = (InfiniteRepeatableSpec) obj;
            if (infiniteRepeatableSpec.animation.equals(this.animation) && infiniteRepeatableSpec.repeatMode == this.repeatMode && infiniteRepeatableSpec.initialStartOffset == this.initialStartOffset) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.initialStartOffset) + ((this.repeatMode.hashCode() + (this.animation.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final VectorizedAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        VectorizedDurationBasedAnimationSpec vectorizedDurationBasedAnimationSpecVectorize = this.animation.vectorize(twoWayConverterImpl);
        RepeatMode repeatMode = this.repeatMode;
        long j = this.initialStartOffset;
        VectorizedInfiniteRepeatableSpec vectorizedInfiniteRepeatableSpec = new VectorizedInfiniteRepeatableSpec();
        vectorizedInfiniteRepeatableSpec.animation = vectorizedDurationBasedAnimationSpecVectorize;
        vectorizedInfiniteRepeatableSpec.repeatMode = repeatMode;
        vectorizedInfiniteRepeatableSpec.durationNanos = ((long) (vectorizedDurationBasedAnimationSpecVectorize.getDurationMillis() + vectorizedDurationBasedAnimationSpecVectorize.getDelayMillis())) * 1000000;
        vectorizedInfiniteRepeatableSpec.initialOffsetNanos = j * 1000000;
        VarHandle.storeStoreFence();
        return vectorizedInfiniteRepeatableSpec;
    }
}
