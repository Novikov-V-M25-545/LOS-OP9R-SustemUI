package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$viewModel$inlined.interactor.repository.state$delegate.setValue(null);
                break;
            default:
                this.$viewModel$inlined.interactor.composeScope = null;
                break;
        }
    }
}
