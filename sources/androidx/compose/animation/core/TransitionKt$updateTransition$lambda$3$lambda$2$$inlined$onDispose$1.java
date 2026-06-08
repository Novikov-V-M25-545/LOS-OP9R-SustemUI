package androidx.compose.animation.core;

import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionKt$updateTransition$lambda$3$lambda$2$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition $transition$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                Transition transition = this.$transition$inlined;
                transition.onTransitionEnd$animation_core_release();
                transition.transitionState.getClass();
                break;
            default:
                Transition transition2 = this.$transition$inlined;
                transition2.onTransitionEnd$animation_core_release();
                transition2.transitionState.getClass();
                break;
        }
    }
}
