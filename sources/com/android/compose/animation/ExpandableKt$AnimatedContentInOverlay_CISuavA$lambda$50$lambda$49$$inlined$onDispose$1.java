package com.android.compose.animation;

import android.view.ViewGroupOverlay;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ComposeView $composeViewInOverlay$inlined;
    public /* synthetic */ Function1 $onOverlayComposeViewChanged$inlined;
    public /* synthetic */ ViewGroupOverlay $overlay$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ComposeView composeView = this.$composeViewInOverlay$inlined;
        composeView.disposeComposition();
        this.$overlay$inlined.remove(composeView);
        this.$onOverlayComposeViewChanged$inlined.invoke(null);
    }
}
