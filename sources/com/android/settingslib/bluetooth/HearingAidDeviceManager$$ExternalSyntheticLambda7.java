package com.android.settingslib.bluetooth;

import com.android.systemui.accessibility.floatingmenu.MenuInfoRepository$$ExternalSyntheticLambda1;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ MenuInfoRepository$$ExternalSyntheticLambda1 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MenuInfoRepository$$ExternalSyntheticLambda1 menuInfoRepository$$ExternalSyntheticLambda1 = this.f$0;
        int i = this.f$1;
        Map map = HearingAidDeviceManager.mConnectionStatusListeners;
        menuInfoRepository$$ExternalSyntheticLambda1.f$0.mSettingsContentsCallback.mHearingDeviceStatusData.postValue(Integer.valueOf(i));
    }
}
