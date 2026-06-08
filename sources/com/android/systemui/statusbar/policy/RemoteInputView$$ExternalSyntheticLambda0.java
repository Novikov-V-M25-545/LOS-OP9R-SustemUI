package com.android.systemui.statusbar.policy;

import android.text.SpannedString;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RemoteInputView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RemoteInputView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RemoteInputView remoteInputView = this.f$0;
        remoteInputView.mRemoteInputEntryAdapter.entry.remoteInputTextWhenReset = SpannedString.valueOf(remoteInputView.mEditText.getText());
        remoteInputView.mEditText.getText().clear();
        remoteInputView.mEditText.setEnabled(remoteInputView.isAggregatedVisible());
        remoteInputView.mSendButton.setVisibility(0);
        remoteInputView.updateSendButton();
        remoteInputView.setAttachment(null);
        remoteInputView.mResetting = false;
    }
}
