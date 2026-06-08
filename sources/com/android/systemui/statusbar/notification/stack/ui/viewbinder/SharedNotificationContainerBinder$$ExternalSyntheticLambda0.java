package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SharedNotificationContainerBinder$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SharedNotificationContainerBinder f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = sharedNotificationContainerBinder.controller;
        NotificationShelf notificationShelf = notificationStackScrollLayoutController.mView.mShelf;
        float height = notificationShelf == null ? 0 : notificationShelf.getHeight();
        return Integer.valueOf(sharedNotificationContainerBinder.notificationStackSizeCalculator.computeMaxKeyguardNotifications(notificationStackScrollLayoutController.mView, fFloatValue, zBooleanValue ? height : 0.0f, height));
    }
}
