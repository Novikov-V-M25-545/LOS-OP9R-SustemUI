package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TweenSpec implements DurationBasedAnimationSpec {
    public final int delay;
    public final int durationMillis;
    public final Easing easing;

    public TweenSpec(int i, int i2, Easing easing) {
        this.durationMillis = i;
        this.delay = i2;
        this.easing = easing;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TweenSpec) {
            TweenSpec tweenSpec = (TweenSpec) obj;
            if (tweenSpec.durationMillis == this.durationMillis && tweenSpec.delay == this.delay && Intrinsics.areEqual(tweenSpec.easing, this.easing)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.easing.hashCode() + (this.durationMillis * 31)) * 31) + this.delay;
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final /* bridge */ /* synthetic */ VectorizedAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        return vectorize();
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public final /* bridge */ /* synthetic */ VectorizedDurationBasedAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        return vectorize();
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public final /* bridge */ /* synthetic */ VectorizedFiniteAnimationSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        return vectorize();
    }

    public final VectorizedTweenSpec vectorize() {
        VectorizedTweenSpec vectorizedTweenSpec = new VectorizedTweenSpec();
        int i = this.durationMillis;
        vectorizedTweenSpec.durationMillis = i;
        int i2 = this.delay;
        vectorizedTweenSpec.delayMillis = i2;
        FloatTweenSpec floatTweenSpec = new FloatTweenSpec();
        floatTweenSpec.duration = i;
        floatTweenSpec.easing = this.easing;
        floatTweenSpec.durationNanos = ((long) i) * 1000000;
        floatTweenSpec.delayNanos = ((long) i2) * 1000000;
        VarHandle.storeStoreFence();
        vectorizedTweenSpec.anim = new VectorizedFloatAnimationSpec(floatTweenSpec);
        VarHandle.storeStoreFence();
        return vectorizedTweenSpec;
    }
}
