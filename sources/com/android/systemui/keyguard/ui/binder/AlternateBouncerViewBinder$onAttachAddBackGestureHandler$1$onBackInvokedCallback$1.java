package com.android.systemui.keyguard.ui.binder;

import android.window.OnBackInvokedCallback;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ AlternateBouncerViewBinder this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        AlternateBouncerViewModel alternateBouncerViewModel = ((AlternateBouncerDependencies) this.this$0.alternateBouncerDependencies.get()).viewModel;
        alternateBouncerViewModel.statusBarKeyguardViewManager.hideAlternateBouncer(false);
        alternateBouncerViewModel.dismissCallbackRegistry.notifyDismissCancelled();
        alternateBouncerViewModel.primaryBouncerInteractor.setDismissAction(null, null);
    }
}
