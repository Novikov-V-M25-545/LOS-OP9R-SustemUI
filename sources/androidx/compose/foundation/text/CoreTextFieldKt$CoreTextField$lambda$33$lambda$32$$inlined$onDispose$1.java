package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldKt$CoreTextField$lambda$33$lambda$32$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ TextFieldSelectionManager $manager$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$manager$inlined.hideSelectionToolbar$foundation();
    }
}
