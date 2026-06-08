package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InfiniteTransition$run$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ InfiniteTransition f$1;
    public /* synthetic */ Ref$FloatRef f$2;
    public /* synthetic */ CoroutineScope f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        InfiniteTransition infiniteTransition = this.f$1;
        Ref$FloatRef ref$FloatRef = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        long jLongValue = ((Long) obj).longValue();
        State state = (State) mutableState.getValue();
        long jLongValue2 = state != null ? ((Number) state.getValue()).longValue() : jLongValue;
        long j = infiniteTransition.startTimeNanos;
        MutableVector mutableVector = infiniteTransition._animations;
        if (j == Long.MIN_VALUE || ref$FloatRef.element != SuspendAnimationKt.getDurationScale(coroutineScope.getCoroutineContext())) {
            infiniteTransition.startTimeNanos = jLongValue;
            Object[] objArr = mutableVector.content;
            int i = mutableVector.size;
            for (int i2 = 0; i2 < i; i2++) {
                ((InfiniteTransition.TransitionAnimationState) objArr[i2]).startOnTheNextFrame = true;
            }
            ref$FloatRef.element = SuspendAnimationKt.getDurationScale(coroutineScope.getCoroutineContext());
        }
        float f = ref$FloatRef.element;
        if (f == 0.0f) {
            Object[] objArr2 = mutableVector.content;
            int i3 = mutableVector.size;
            for (int i4 = 0; i4 < i3; i4++) {
                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) objArr2[i4];
                transitionAnimationState.value$delegate.setValue(transitionAnimationState.animation.mutableTargetValue);
                transitionAnimationState.startOnTheNextFrame = true;
            }
        } else {
            long j2 = (long) ((jLongValue2 - infiniteTransition.startTimeNanos) / f);
            Object[] objArr3 = mutableVector.content;
            int i5 = mutableVector.size;
            boolean z = true;
            for (int i6 = 0; i6 < i5; i6++) {
                InfiniteTransition.TransitionAnimationState transitionAnimationState2 = (InfiniteTransition.TransitionAnimationState) objArr3[i6];
                if (!transitionAnimationState2.isFinished) {
                    transitionAnimationState2.this$0.refreshChildNeeded$delegate.setValue(Boolean.FALSE);
                    if (transitionAnimationState2.startOnTheNextFrame) {
                        transitionAnimationState2.startOnTheNextFrame = false;
                        transitionAnimationState2.playTimeNanosOffset = j2;
                    }
                    long j3 = j2 - transitionAnimationState2.playTimeNanosOffset;
                    transitionAnimationState2.value$delegate.setValue(transitionAnimationState2.animation.getValueFromNanos(j3));
                    transitionAnimationState2.isFinished = transitionAnimationState2.animation.isFinishedFromNanos(j3);
                }
                if (!transitionAnimationState2.isFinished) {
                    z = false;
                }
            }
            infiniteTransition.isRunning$delegate.setValue(Boolean.valueOf(!z));
        }
        return Unit.INSTANCE;
    }
}
