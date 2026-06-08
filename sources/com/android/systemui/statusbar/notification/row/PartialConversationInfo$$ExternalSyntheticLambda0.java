package com.android.systemui.statusbar.notification.row;

import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PartialConversationInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PartialConversationInfo f$0;

    public /* synthetic */ PartialConversationInfo$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChannelEditorDialogController channelEditorDialogController;
        int i = this.$r8$classId;
        PartialConversationInfo partialConversationInfo = this.f$0;
        switch (i) {
            case 0:
                partialConversationInfo.mGutsContainer.closeControls(view, false);
                return;
            default:
                if (partialConversationInfo.mPresentingChannelEditorDialog || (channelEditorDialogController = partialConversationInfo.mChannelEditorDialogController) == null) {
                    return;
                }
                partialConversationInfo.mPresentingChannelEditorDialog = true;
                channelEditorDialogController.prepareDialogForApp(partialConversationInfo.mAppName, partialConversationInfo.mPackageName, partialConversationInfo.mAppUid, partialConversationInfo.mNotificationChannel, partialConversationInfo.mPkgIcon, partialConversationInfo.mOnSettingsClickListener);
                ChannelEditorDialogController channelEditorDialogController2 = partialConversationInfo.mChannelEditorDialogController;
                PartialConversationInfo$$ExternalSyntheticLambda4 partialConversationInfo$$ExternalSyntheticLambda4 = new PartialConversationInfo$$ExternalSyntheticLambda4();
                partialConversationInfo$$ExternalSyntheticLambda4.f$0 = partialConversationInfo;
                VarHandle.storeStoreFence();
                channelEditorDialogController2.onFinishListener = partialConversationInfo$$ExternalSyntheticLambda4;
                if (!channelEditorDialogController2.prepared) {
                    throw new IllegalStateException("Must call prepareDialogForApp() before calling show()");
                }
                ChannelEditorDialog channelEditorDialog = channelEditorDialogController2.dialog;
                if (channelEditorDialog == null) {
                    channelEditorDialog = null;
                }
                channelEditorDialog.show();
                return;
        }
    }
}
