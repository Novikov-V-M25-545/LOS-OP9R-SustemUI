package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.core.view.ViewCompat;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsHolder$Companion$current$lambda$2$lambda$1$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ WindowInsetsHolder $insets$inlined;
    public /* synthetic */ View $view$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        WindowInsetsHolder windowInsetsHolder = this.$insets$inlined;
        View view = this.$view$inlined;
        int i = windowInsetsHolder.accessCount - 1;
        windowInsetsHolder.accessCount = i;
        if (i == 0) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, null);
            view.setWindowInsetsAnimationCallback(null);
            view.removeOnAttachStateChangeListener(windowInsetsHolder.insetsListener);
        }
    }
}
