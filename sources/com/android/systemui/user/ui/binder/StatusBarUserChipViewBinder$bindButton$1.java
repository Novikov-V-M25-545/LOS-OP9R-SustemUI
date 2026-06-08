package com.android.systemui.user.ui.binder;

import android.view.View;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.statusbar.phone.userswitcher.StatusBarUserSwitcherContainer;
import com.android.systemui.user.ui.viewmodel.StatusBarUserChipViewModel;
import com.android.systemui.user.ui.viewmodel.StatusBarUserChipViewModel$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarUserChipViewBinder$bindButton$1 implements View.OnClickListener {
    public /* synthetic */ StatusBarUserSwitcherContainer $view;
    public /* synthetic */ StatusBarUserChipViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StatusBarUserChipViewModel$$ExternalSyntheticLambda0 statusBarUserChipViewModel$$ExternalSyntheticLambda0 = this.$viewModel.onClick;
        StatusBarUserSwitcherContainer statusBarUserSwitcherContainer = this.$view;
        Expandable$Companion$fromView$1 expandable$Companion$fromView$1 = new Expandable$Companion$fromView$1();
        expandable$Companion$fromView$1.$view = statusBarUserSwitcherContainer;
        VarHandle.storeStoreFence();
        statusBarUserChipViewModel$$ExternalSyntheticLambda0.invoke(expandable$Companion$fromView$1, statusBarUserSwitcherContainer.getContext());
    }
}
