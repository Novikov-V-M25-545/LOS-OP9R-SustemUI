package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InfiniteTransitionKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ InfiniteTransition f$0;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InfiniteTransition infiniteTransition = this.f$0;
        InfiniteTransition.TransitionAnimationState transitionAnimationState = this.f$1;
        infiniteTransition._animations.add(transitionAnimationState);
        infiniteTransition.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
        InfiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1 infiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1 = new InfiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1();
        infiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1.$this_animateValue$inlined = infiniteTransition;
        infiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1.$transitionAnimation$inlined = transitionAnimationState;
        VarHandle.storeStoreFence();
        return infiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1;
    }
}
