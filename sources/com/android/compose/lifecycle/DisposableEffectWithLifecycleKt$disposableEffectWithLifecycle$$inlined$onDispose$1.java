package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Ref$ObjectRef $effectResult$inlined;
    public /* synthetic */ Lifecycle $lifecycle$inlined;
    public /* synthetic */ DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 $observer$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$lifecycle$inlined.removeObserver(this.$observer$inlined);
        Ref$ObjectRef ref$ObjectRef = this.$effectResult$inlined;
        DisposableEffectResult disposableEffectResult = (DisposableEffectResult) ref$ObjectRef.element;
        if (disposableEffectResult != null) {
            disposableEffectResult.dispose();
        }
        ref$ObjectRef.element = null;
    }
}
