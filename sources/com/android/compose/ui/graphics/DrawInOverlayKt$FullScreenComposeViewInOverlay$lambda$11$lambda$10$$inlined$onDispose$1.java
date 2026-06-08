package com.android.compose.ui.graphics;

import android.view.ViewGroupOverlay;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DrawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ViewGroupOverlay $overlay$inlined;
    public /* synthetic */ ComposeView $view$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$overlay$inlined.remove(this.$view$inlined);
    }
}
