package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectResult;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ StandaloneCoroutine $job$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$job$inlined.cancel(null);
    }
}
