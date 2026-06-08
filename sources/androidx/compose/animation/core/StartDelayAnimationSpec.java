package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StartDelayAnimationSpec implements AnimationSpec {
    public FiniteAnimationSpec animationSpec;
    public long startDelayNanos;

    public final boolean equals(Object obj) {
        if (!(obj instanceof StartDelayAnimationSpec)) {
            return false;
        }
        StartDelayAnimationSpec startDelayAnimationSpec = (StartDelayAnimationSpec) obj;
        return startDelayAnimationSpec.startDelayNanos == this.startDelayNanos && Intrinsics.areEqual(startDelayAnimationSpec.animationSpec, this.animationSpec);
    }

    public final int hashCode() {
        return Long.hashCode(this.startDelayNanos) + (this.animationSpec.hashCode() * 31);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final VectorizedAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        VectorizedAnimationSpec vectorizedAnimationSpecVectorize = this.animationSpec.vectorize(twoWayConverterImpl);
        long j = this.startDelayNanos;
        StartDelayVectorizedAnimationSpec startDelayVectorizedAnimationSpec = new StartDelayVectorizedAnimationSpec();
        startDelayVectorizedAnimationSpec.vectorizedAnimationSpec = vectorizedAnimationSpecVectorize;
        startDelayVectorizedAnimationSpec.startDelayNanos = j;
        VarHandle.storeStoreFence();
        return startDelayVectorizedAnimationSpec;
    }
}
