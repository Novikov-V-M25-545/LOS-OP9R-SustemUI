package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditModeKt$EditMode$lambda$6$lambda$5$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ EditModeViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$viewModel$inlined.stopEditing();
    }
}
