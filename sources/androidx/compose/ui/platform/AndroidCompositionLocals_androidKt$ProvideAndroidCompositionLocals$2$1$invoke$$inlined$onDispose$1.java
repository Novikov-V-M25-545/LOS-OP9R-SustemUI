package androidx.compose.ui.platform;

import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ DisposableSaveableStateRegistry $saveableStateRegistry$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$saveableStateRegistry$inlined.onDispose.invoke();
    }
}
