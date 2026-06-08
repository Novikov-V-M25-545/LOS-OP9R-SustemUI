package com.android.settingslib.bluetooth;

import com.android.systemui.accessibility.floatingmenu.MenuInfoRepository$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda5 implements BiConsumer {
    public /* synthetic */ int f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.f$0;
        Map map = HearingAidDeviceManager.mConnectionStatusListeners;
        HearingAidDeviceManager$$ExternalSyntheticLambda7 hearingAidDeviceManager$$ExternalSyntheticLambda7 = new HearingAidDeviceManager$$ExternalSyntheticLambda7();
        hearingAidDeviceManager$$ExternalSyntheticLambda7.f$0 = (MenuInfoRepository$$ExternalSyntheticLambda1) obj;
        hearingAidDeviceManager$$ExternalSyntheticLambda7.f$1 = i;
        VarHandle.storeStoreFence();
        ((Executor) obj2).execute(hearingAidDeviceManager$$ExternalSyntheticLambda7);
    }
}
