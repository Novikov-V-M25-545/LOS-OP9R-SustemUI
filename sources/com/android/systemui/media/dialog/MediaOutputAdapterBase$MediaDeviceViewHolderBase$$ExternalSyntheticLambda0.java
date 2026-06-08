package com.android.systemui.media.dialog;

import com.android.settingslib.media.MediaDevice;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapterBase$MediaDeviceViewHolderBase$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MediaOutputAdapterBase$MediaDeviceViewHolderBase f$0;
    public /* synthetic */ MediaDevice f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.transferOutput(this.f$1);
    }
}
