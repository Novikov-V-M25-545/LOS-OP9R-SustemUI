package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.f$0;
        KeyguardMediaController keyguardMediaController = notificationStackScrollLayoutController.mKeyguardMediaController;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        if (((Boolean) obj).booleanValue()) {
            notificationStackScrollLayout.generateAddAnimation(keyguardMediaController.singlePaneContainer);
        } else {
            notificationStackScrollLayout.generateRemoveAnimation(keyguardMediaController.singlePaneContainer);
        }
        notificationStackScrollLayout.requestChildrenUpdate();
        return Unit.INSTANCE;
    }
}
