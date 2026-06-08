package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$invoke$lambda$2$lambda$1$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ LazyLayoutItemContentFactory.CachedItemContent this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.this$0._content = null;
    }
}
