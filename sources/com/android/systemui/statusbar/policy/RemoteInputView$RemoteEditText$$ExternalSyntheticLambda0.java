package com.android.systemui.statusbar.policy;

import android.util.Pair;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import com.android.systemui.statusbar.policy.RemoteInputView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RemoteInputView$RemoteEditText$$ExternalSyntheticLambda0 implements OnReceiveContentListener {
    public /* synthetic */ RemoteInputView.RemoteEditText f$0;

    @Override // android.view.OnReceiveContentListener
    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        RemoteInputView.RemoteEditText remoteEditText = this.f$0;
        int i = RemoteInputView.RemoteEditText.$r8$clinit;
        remoteEditText.getClass();
        Pair pairPartition = contentInfo.partition(new RemoteInputView$RemoteEditText$$ExternalSyntheticLambda2());
        ContentInfo contentInfo2 = (ContentInfo) pairPartition.first;
        ContentInfo contentInfo3 = (ContentInfo) pairPartition.second;
        if (contentInfo2 != null) {
            remoteEditText.mRemoteInputView.setAttachment(contentInfo2);
        }
        return contentInfo3;
    }
}
