package com.android.systemui.statusbar.notification.row;

import android.content.Intent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PartialConversationInfo$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ PartialConversationInfo f$0;
    public /* synthetic */ Intent f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PartialConversationInfo partialConversationInfo = this.f$0;
        partialConversationInfo.mFeedbackClickListener.onClick(this.f$1);
    }
}
