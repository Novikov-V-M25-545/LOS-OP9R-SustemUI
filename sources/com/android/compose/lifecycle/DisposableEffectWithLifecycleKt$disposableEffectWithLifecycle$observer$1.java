package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 implements LifecycleEventObserver {
    public /* synthetic */ Function1 $effect;
    public /* synthetic */ Ref$ObjectRef $effectResult;
    public /* synthetic */ Lifecycle $lifecycle;
    public /* synthetic */ Lifecycle.State $minActiveState;
    public /* synthetic */ DisposableEffectScope $this_disposableEffectWithLifecycle;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Lifecycle lifecycle = this.$lifecycle;
        Lifecycle.State state = this.$minActiveState;
        Ref$ObjectRef ref$ObjectRef = this.$effectResult;
        Function1 function1 = this.$effect;
        DisposableEffectScope disposableEffectScope = this.$this_disposableEffectWithLifecycle;
        if (((LifecycleRegistry) lifecycle).state.isAtLeast(state)) {
            if (ref$ObjectRef.element != null) {
                return;
            }
            ref$ObjectRef.element = function1.invoke(disposableEffectScope);
        } else {
            DisposableEffectResult disposableEffectResult = (DisposableEffectResult) ref$ObjectRef.element;
            if (disposableEffectResult != null) {
                disposableEffectResult.dispose();
            }
            ref$ObjectRef.element = null;
        }
    }
}
