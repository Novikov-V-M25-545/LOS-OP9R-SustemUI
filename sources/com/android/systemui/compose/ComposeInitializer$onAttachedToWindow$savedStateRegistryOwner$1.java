package com.android.systemui.compose;

import androidx.lifecycle.Lifecycle;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.android.systemui.lifecycle.ViewLifecycleOwner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposeInitializer$onAttachedToWindow$savedStateRegistryOwner$1 implements SavedStateRegistryOwner {
    public /* synthetic */ ViewLifecycleOwner $lifecycleOwner;
    public SavedStateRegistry savedStateRegistry;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.$lifecycleOwner.registry;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistry;
    }
}
