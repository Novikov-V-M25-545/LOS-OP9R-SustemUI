package com.android.systemui.statusbar.notification.row;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PartialConversationInfo$$ExternalSyntheticLambda4 implements OnChannelEditorDialogFinishedListener {
    public /* synthetic */ PartialConversationInfo f$0;

    @Override // com.android.systemui.statusbar.notification.row.OnChannelEditorDialogFinishedListener
    public final void onChannelEditorDialogFinished() {
        PartialConversationInfo partialConversationInfo = this.f$0;
        partialConversationInfo.mPresentingChannelEditorDialog = false;
        partialConversationInfo.mGutsContainer.closeControls(partialConversationInfo, false);
    }
}
