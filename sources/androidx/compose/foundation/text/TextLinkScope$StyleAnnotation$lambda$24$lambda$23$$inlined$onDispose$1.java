package androidx.compose.foundation.text;

import androidx.compose.runtime.DisposableEffectResult;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextLinkScope$StyleAnnotation$lambda$24$lambda$23$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Function1 $block$inlined;
    public /* synthetic */ TextLinkScope this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.this$0.annotators.remove(this.$block$inlined);
    }
}
