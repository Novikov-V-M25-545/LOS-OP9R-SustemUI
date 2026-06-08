package com.android.compose.animation;

import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableKt$Expandable$lambda$3$lambda$2$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ExpandableControllerImpl $controller$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$controller$inlined.transitionControllerFactory.expandable.setValue(null);
    }
}
