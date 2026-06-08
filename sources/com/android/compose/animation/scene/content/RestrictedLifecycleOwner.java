package com.android.compose.animation.scene.content;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RestrictedLifecycleOwner implements LifecycleOwner {
    public LifecycleRegistry lifecycle;
    public Lifecycle.State maxLifecycleState;
    public RestrictedLifecycleOwner$observer$1 observer;
    public Lifecycle parentLifecycle;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final void updateState$1() {
        LifecycleRegistry lifecycleRegistry = this.lifecycle;
        Lifecycle.State state = this.maxLifecycleState;
        Lifecycle.State state2 = ((LifecycleRegistry) this.parentLifecycle).state;
        if (state.compareTo(state2) > 0) {
            state = state2;
        }
        lifecycleRegistry.setCurrentState(state);
    }
}
