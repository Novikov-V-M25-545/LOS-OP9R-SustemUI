package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextContextMenuProviderKt$basicTextContextMenuProvider$lambda$8$lambda$7$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ BasicTextContextMenuProvider $provider$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        BasicTextContextMenuProvider.SessionImpl sessionImpl = (BasicTextContextMenuProvider.SessionImpl) this.$provider$inlined.session$delegate.getValue();
        if (sessionImpl != null) {
            sessionImpl.close();
        }
    }
}
