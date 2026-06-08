package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InfiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ InfiniteTransition $this_animateValue$inlined;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState $transitionAnimation$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        InfiniteTransition infiniteTransition = this.$this_animateValue$inlined;
        infiniteTransition._animations.remove(this.$transitionAnimation$inlined);
    }
}
