package com.android.systemui.media.dialog;

import android.media.MediaRoute2Info;
import android.util.Log;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.MediaDevice;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaSwitchingController$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ MediaSwitchingController f$0;
    public /* synthetic */ MediaDevice f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        MediaSwitchingController mediaSwitchingController = this.f$0;
        MediaDevice mediaDevice = this.f$1;
        int i = this.f$2;
        InfoMediaManager infoMediaManager = mediaSwitchingController.mLocalMediaManager.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.i("InfoMediaManager", "adjustDeviceVolume(), device = " + mediaDevice.getName() + "/" + mediaDevice.getId() + " volume = " + i);
        MediaRoute2Info mediaRoute2Info = mediaDevice.mRouteInfo;
        if (mediaRoute2Info == null) {
            Log.w("InfoMediaManager", "Unable to set volume. RouteInfo is empty");
        } else {
            infoMediaManager.setRouteVolume(mediaRoute2Info, i);
        }
    }
}
