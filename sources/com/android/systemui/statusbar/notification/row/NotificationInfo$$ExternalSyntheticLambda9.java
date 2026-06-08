package com.android.systemui.statusbar.notification.row;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda9 implements OnChannelEditorDialogFinishedListener {
    public /* synthetic */ NotificationInfo f$0;

    @Override // com.android.systemui.statusbar.notification.row.OnChannelEditorDialogFinishedListener
    public final void onChannelEditorDialogFinished() {
        NotificationInfo notificationInfo = this.f$0;
        notificationInfo.mPresentingChannelEditorDialog = false;
        notificationInfo.mGutsContainer.closeControls(notificationInfo, false);
    }
}
