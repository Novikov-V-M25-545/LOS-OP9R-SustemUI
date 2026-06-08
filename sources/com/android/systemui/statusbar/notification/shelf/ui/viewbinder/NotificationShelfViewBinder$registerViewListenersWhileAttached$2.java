package com.android.systemui.statusbar.notification.shelf.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.shelf.domain.interactor.NotificationShelfInteractor;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShelfViewBinder$registerViewListenersWhileAttached$2 implements View.OnClickListener {
    public /* synthetic */ NotificationShelfViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationShelfInteractor notificationShelfInteractor = this.$viewModel.interactor;
        notificationShelfInteractor.powerInteractor.wakeUpIfDozing(4, "SHADE_CLICK");
        notificationShelfInteractor.keyguardTransitionController.goToLockedShade(null, true);
    }
}
