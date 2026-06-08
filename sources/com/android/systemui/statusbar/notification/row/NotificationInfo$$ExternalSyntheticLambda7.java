package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.content.Intent;
import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationInfo f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ NotificationInfo$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChannelEditorDialogController channelEditorDialogController;
        switch (this.$r8$classId) {
            case 0:
                NotificationInfo notificationInfo = this.f$0;
                NotificationChannel notificationChannel = (NotificationChannel) this.f$1;
                if (notificationInfo.mPresentingChannelEditorDialog || (channelEditorDialogController = notificationInfo.mChannelEditorDialogController) == null) {
                    return;
                }
                notificationInfo.mPresentingChannelEditorDialog = true;
                channelEditorDialogController.prepareDialogForApp(notificationInfo.mAppName, notificationInfo.mPackageName, notificationInfo.mAppUid, notificationChannel, notificationInfo.mPkgIcon, notificationInfo.mOnSettingsClickListener);
                ChannelEditorDialogController channelEditorDialogController2 = notificationInfo.mChannelEditorDialogController;
                NotificationInfo$$ExternalSyntheticLambda9 notificationInfo$$ExternalSyntheticLambda9 = new NotificationInfo$$ExternalSyntheticLambda9();
                notificationInfo$$ExternalSyntheticLambda9.f$0 = notificationInfo;
                VarHandle.storeStoreFence();
                channelEditorDialogController2.onFinishListener = notificationInfo$$ExternalSyntheticLambda9;
                if (!channelEditorDialogController2.prepared) {
                    throw new IllegalStateException("Must call prepareDialogForApp() before calling show()");
                }
                ChannelEditorDialog channelEditorDialog = channelEditorDialogController2.dialog;
                if (channelEditorDialog == null) {
                    channelEditorDialog = null;
                }
                channelEditorDialog.show();
                return;
            default:
                NotificationInfo notificationInfo2 = this.f$0;
                Intent intent = (Intent) this.f$1;
                NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2 = notificationInfo2.mFeedbackClickListener;
                if (notificationGutsManager$$ExternalSyntheticLambda2 != null) {
                    notificationGutsManager$$ExternalSyntheticLambda2.onClick(intent);
                    return;
                }
                return;
        }
    }
}
