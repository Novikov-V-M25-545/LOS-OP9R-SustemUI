package com.android.systemui.media.dialog;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaSessionReleaseDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ MediaSessionReleaseDialog f$0;
    public /* synthetic */ MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0 f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaSessionReleaseDialog mediaSessionReleaseDialog = this.f$0;
        this.f$1.run();
        mediaSessionReleaseDialog.dismiss();
    }
}
