package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DecayApproachAnimation implements ApproachAnimation {
    public DecayAnimationSpecImpl decayAnimationSpec;

    @Override // androidx.compose.foundation.gestures.snapping.ApproachAnimation
    public final Object approachAnimation(ScrollScope scrollScope, Object obj, Object obj2, Function1 function1, Continuation continuation) {
        Object objAccess$animateDecay = SnapFlingBehaviorKt.access$animateDecay(scrollScope, ((Number) obj).floatValue(), AnimationStateKt.AnimationState$default(28, 0.0f, ((Number) obj2).floatValue()), this.decayAnimationSpec, function1, (ContinuationImpl) continuation);
        return objAccess$animateDecay == CoroutineSingletons.COROUTINE_SUSPENDED ? objAccess$animateDecay : (AnimationResult) objAccess$animateDecay;
    }
}
