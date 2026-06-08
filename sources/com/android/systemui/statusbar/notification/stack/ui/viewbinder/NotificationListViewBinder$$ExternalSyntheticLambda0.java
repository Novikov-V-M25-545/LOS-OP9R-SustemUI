package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListViewBinder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationListViewBinder f$0;

    public /* synthetic */ NotificationListViewBinder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        NotificationListViewBinder notificationListViewBinder = this.f$0;
        switch (i) {
            case 0:
                return notificationListViewBinder.viewModel.footerViewModelFactory.create();
            default:
                return notificationListViewBinder.viewModel.emptyShadeViewModelFactory.create();
        }
    }
}
