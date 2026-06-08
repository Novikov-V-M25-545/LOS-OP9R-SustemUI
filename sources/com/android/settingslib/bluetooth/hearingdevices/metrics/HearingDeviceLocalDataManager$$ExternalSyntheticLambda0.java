package com.android.settingslib.bluetooth.hearingdevices.metrics;

import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDeviceLocalDataManager$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ HearingDeviceLocalDataManager f$0;
    public /* synthetic */ Map f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        HearingDeviceLocalDataManager hearingDeviceLocalDataManager = this.f$0;
        Map map = this.f$1;
        String str = (String) obj;
        HearingDeviceLocalDataManager.Data data = (HearingDeviceLocalDataManager.Data) obj2;
        hearingDeviceLocalDataManager.getClass();
        HearingDeviceLocalDataManager.Data data2 = (HearingDeviceLocalDataManager.Data) map.get(str);
        if ((data2 == null || !data2.equals(data)) && hearingDeviceLocalDataManager.mListener != null) {
            MoreExecutors.ListeningDecorator listeningDecorator = hearingDeviceLocalDataManager.mListenerExecutor;
            HearingDeviceLocalDataManager$$ExternalSyntheticLambda3 hearingDeviceLocalDataManager$$ExternalSyntheticLambda3 = new HearingDeviceLocalDataManager$$ExternalSyntheticLambda3(0);
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda3.f$0 = hearingDeviceLocalDataManager;
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda3.f$1 = str;
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda3.f$2 = data;
            VarHandle.storeStoreFence();
            listeningDecorator.execute(hearingDeviceLocalDataManager$$ExternalSyntheticLambda3);
        }
    }
}
