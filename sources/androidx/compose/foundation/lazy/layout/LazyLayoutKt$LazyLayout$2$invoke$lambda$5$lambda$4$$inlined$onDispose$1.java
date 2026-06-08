package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutKt$LazyLayout$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ LazyLayoutPrefetchState $prefetchState$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        LazyLayoutPrefetchState lazyLayoutPrefetchState = this.$prefetchState$inlined;
        PrefetchHandleProvider prefetchHandleProvider = lazyLayoutPrefetchState.prefetchHandleProvider;
        if (prefetchHandleProvider != null) {
            prefetchHandleProvider.isStateActive = false;
        }
        lazyLayoutPrefetchState.prefetchHandleProvider = null;
    }
}
