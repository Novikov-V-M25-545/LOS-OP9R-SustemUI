package com.android.systemui.statusbar.notification.shelf.ui.viewmodel;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.ActivatableNotificationViewModel;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.ActivatableNotificationViewModelImpl;
import com.android.systemui.statusbar.notification.shelf.domain.interactor.NotificationShelfInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShelfViewModel implements ActivatableNotificationViewModel {
    public final /* synthetic */ ActivatableNotificationViewModelImpl $$delegate_0;
    public final NotificationShelfInteractor interactor;
    public final Lazy isAlignedToEnd$delegate;
    public final StateFlow isBlurSupported;

    public NotificationShelfViewModel(NotificationShelfInteractor notificationShelfInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, ActivatableNotificationViewModelImpl activatableNotificationViewModelImpl) {
        this.$$delegate_0 = activatableNotificationViewModelImpl;
        this.interactor = notificationShelfInteractor;
        NotificationShelfViewModel$$ExternalSyntheticLambda0 notificationShelfViewModel$$ExternalSyntheticLambda0 = new NotificationShelfViewModel$$ExternalSyntheticLambda0();
        VarHandle.storeStoreFence();
        this.isAlignedToEnd$delegate = LazyKt__LazyJVMKt.lazy(notificationShelfViewModel$$ExternalSyntheticLambda0);
        this.isBlurSupported = windowRootViewBlurInteractor.isBlurCurrentlySupported;
    }

    @Override // com.android.systemui.statusbar.notification.row.ui.viewmodel.ActivatableNotificationViewModel
    public final Flow isTouchable() {
        return this.$$delegate_0.isTouchable;
    }
}
