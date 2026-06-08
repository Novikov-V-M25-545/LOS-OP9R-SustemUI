package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InfiniteTransitionKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ InfiniteRepeatableSpec f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj = this.f$0;
        InfiniteTransition.TransitionAnimationState transitionAnimationState = this.f$1;
        Object obj2 = this.f$2;
        InfiniteRepeatableSpec infiniteRepeatableSpec = this.f$3;
        if (!obj.equals(transitionAnimationState.initialValue) || !obj2.equals(transitionAnimationState.targetValue)) {
            transitionAnimationState.initialValue = obj;
            transitionAnimationState.targetValue = obj2;
            transitionAnimationState.animation = new TargetBasedAnimation(infiniteRepeatableSpec, transitionAnimationState.typeConverter, obj, obj2, null);
            transitionAnimationState.this$0.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
            transitionAnimationState.isFinished = false;
            transitionAnimationState.startOnTheNextFrame = true;
        }
        return Unit.INSTANCE;
    }
}
