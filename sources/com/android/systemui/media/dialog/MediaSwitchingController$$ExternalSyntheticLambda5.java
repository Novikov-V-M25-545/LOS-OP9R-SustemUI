package com.android.systemui.media.dialog;

import android.media.RoutingChangeInfo;
import com.android.settingslib.media.MediaDevice;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaSwitchingController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ MediaSwitchingController f$0;
    public /* synthetic */ MediaDevice f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MediaSwitchingController mediaSwitchingController = this.f$0;
        MediaDevice mediaDevice = this.f$1;
        mediaSwitchingController.mLocalMediaManager.connectDevice(mediaDevice, new RoutingChangeInfo(1, mediaDevice.isSuggestedDevice()));
    }
}
