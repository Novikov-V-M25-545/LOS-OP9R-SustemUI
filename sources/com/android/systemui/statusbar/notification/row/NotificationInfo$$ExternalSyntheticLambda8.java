package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public /* synthetic */ NotificationInfo f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationInfo notificationInfo = this.f$0;
        notificationInfo.mOnSettingsClickListener.onClick(notificationInfo.mSingleNotificationChannel, this.f$1);
    }
}
