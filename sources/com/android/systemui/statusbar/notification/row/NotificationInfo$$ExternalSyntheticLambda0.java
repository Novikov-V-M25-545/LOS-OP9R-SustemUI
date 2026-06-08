package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationInfo f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        NotificationInfo notificationInfo = this.f$0;
        switch (i) {
            case 0:
                notificationInfo.mIsAutomaticChosen = true;
                notificationInfo.applyAlertingBehavior(2, true);
                break;
            case 1:
                notificationInfo.mChosenImportance = 3;
                notificationInfo.mIsAutomaticChosen = false;
                notificationInfo.applyAlertingBehavior(0, true);
                break;
            case 2:
                notificationInfo.mChosenImportance = 2;
                notificationInfo.mIsAutomaticChosen = false;
                notificationInfo.applyAlertingBehavior(1, true);
                break;
            default:
                notificationInfo.mPressedApply = true;
                notificationInfo.mGutsContainer.closeControls(view, true);
                break;
        }
    }
}
