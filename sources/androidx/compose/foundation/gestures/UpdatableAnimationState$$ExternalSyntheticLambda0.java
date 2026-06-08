package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationVector1D;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UpdatableAnimationState$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ UpdatableAnimationState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UpdatableAnimationState updatableAnimationState = this.f$0;
        float f = this.f$1;
        Function1 function1 = this.f$2;
        long jLongValue = ((Long) obj).longValue();
        if (updatableAnimationState.lastFrameTime == Long.MIN_VALUE) {
            updatableAnimationState.lastFrameTime = jLongValue;
        }
        float f2 = updatableAnimationState.value;
        AnimationVector1D animationVector1D = new AnimationVector1D(f2);
        AnimationVector1D animationVector1D2 = UpdatableAnimationState.ZeroVector;
        long durationNanos = f == 0.0f ? updatableAnimationState.vectorizedSpec.getDurationNanos(new AnimationVector1D(f2), animationVector1D2, updatableAnimationState.lastVelocity) : MathKt.roundToLong((jLongValue - updatableAnimationState.lastFrameTime) / f);
        float f3 = ((AnimationVector1D) updatableAnimationState.vectorizedSpec.getValueFromNanos(durationNanos, animationVector1D, animationVector1D2, updatableAnimationState.lastVelocity)).value;
        updatableAnimationState.lastVelocity = (AnimationVector1D) updatableAnimationState.vectorizedSpec.getVelocityFromNanos(durationNanos, animationVector1D, animationVector1D2, updatableAnimationState.lastVelocity);
        updatableAnimationState.lastFrameTime = jLongValue;
        float f4 = updatableAnimationState.value - f3;
        updatableAnimationState.value = f3;
        function1.invoke(Float.valueOf(f4));
        return Unit.INSTANCE;
    }
}
