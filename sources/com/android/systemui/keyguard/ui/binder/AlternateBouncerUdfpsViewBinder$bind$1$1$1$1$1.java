package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerUdfpsIconViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerUdfpsViewBinder$bind$1$1$1$1$1 implements View.OnClickListener {
    public /* synthetic */ AlternateBouncerUdfpsIconViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$viewModel.statusBarKeyguardViewManager.showPrimaryBouncer("AlternateBouncerUdfpsIconViewModel#onTapped", true);
    }
}
