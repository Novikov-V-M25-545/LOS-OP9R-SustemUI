package com.android.compose.animation.scene.content;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Content$AlwaysComposedContent$lambda$8$lambda$7$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ RestrictedLifecycleOwner $lifecycleOwner$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        RestrictedLifecycleOwner restrictedLifecycleOwner = this.$lifecycleOwner$inlined;
        restrictedLifecycleOwner.parentLifecycle.removeObserver(restrictedLifecycleOwner.observer);
        restrictedLifecycleOwner.lifecycle.setCurrentState(Lifecycle.State.DESTROYED);
    }
}
