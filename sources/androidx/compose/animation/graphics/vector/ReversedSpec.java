package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ReversedSpec implements FiniteAnimationSpec {
    public int durationMillis;
    public FiniteAnimationSpec spec;

    @Override // androidx.compose.animation.core.AnimationSpec
    public final VectorizedFiniteAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        VectorizedFiniteAnimationSpec vectorizedFiniteAnimationSpecVectorize = this.spec.vectorize(twoWayConverterImpl);
        long j = ((long) this.durationMillis) * 1000000;
        VectorizedReversedSpec vectorizedReversedSpec = new VectorizedReversedSpec();
        vectorizedReversedSpec.animation = vectorizedFiniteAnimationSpecVectorize;
        vectorizedReversedSpec.durationNanos = j;
        VarHandle.storeStoreFence();
        return vectorizedReversedSpec;
    }
}
