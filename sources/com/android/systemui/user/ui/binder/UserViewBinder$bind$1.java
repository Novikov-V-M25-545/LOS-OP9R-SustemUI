package com.android.systemui.user.ui.binder;

import android.view.View;
import com.android.systemui.user.ui.viewmodel.UserViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserViewBinder$bind$1 implements View.OnClickListener {
    public /* synthetic */ UserViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$viewModel.onClicked.invoke();
    }
}
