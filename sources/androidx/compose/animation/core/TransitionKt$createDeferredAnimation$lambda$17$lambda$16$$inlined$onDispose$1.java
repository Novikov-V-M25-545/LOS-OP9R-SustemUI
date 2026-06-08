package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionKt$createDeferredAnimation$lambda$17$lambda$16$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $lazyAnim$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition $this_createDeferredAnimation$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                Transition transition = this.$this_createDeferredAnimation$inlined;
                Transition.DeferredAnimation deferredAnimation = (Transition.DeferredAnimation) this.$lazyAnim$inlined;
                transition.getClass();
                Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData = (Transition.DeferredAnimation.DeferredAnimationData) deferredAnimation.data$delegate.getValue();
                if (deferredAnimationData != null) {
                    transition._animations.remove(deferredAnimationData.animation);
                }
                break;
            case 1:
                Transition transition2 = this.$this_createDeferredAnimation$inlined;
                transition2._transitions.remove((Transition) this.$lazyAnim$inlined);
                break;
            default:
                Transition transition3 = this.$this_createDeferredAnimation$inlined;
                transition3._animations.remove((Transition.TransitionAnimationState) this.$lazyAnim$inlined);
                break;
        }
    }
}
