package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SharedNotificationContainerBinder$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SharedNotificationContainerBinder$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((SharedNotificationContainerViewModel) obj2).notificationStackChanged();
                return Unit.INSTANCE;
            default:
                SharedNotificationContainerBinder sharedNotificationContainerBinder = (SharedNotificationContainerBinder) obj2;
                int iIntValue = ((Integer) obj).intValue();
                NotificationStackSizeCalculator notificationStackSizeCalculator = sharedNotificationContainerBinder.notificationStackSizeCalculator;
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = sharedNotificationContainerBinder.controller;
                return Float.valueOf(notificationStackSizeCalculator.computeHeight(notificationStackScrollLayoutController.mView, iIntValue, notificationStackScrollLayoutController.mView.mShelf == null ? 0 : r1.getHeight(), "getStackAbsoluteBottomOnLockscreen"));
        }
    }
}
