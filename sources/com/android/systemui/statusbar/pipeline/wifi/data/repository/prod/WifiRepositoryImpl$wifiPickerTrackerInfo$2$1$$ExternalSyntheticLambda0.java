package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiRepositoryImpl$wifiPickerTrackerInfo$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ WifiRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WifiRepositoryImpl wifiRepositoryImpl = this.f$0;
        Executor executor = wifiRepositoryImpl.mainExecutor;
        WifiRepositoryImpl$lifecycle$1$2 wifiRepositoryImpl$lifecycle$1$2 = new WifiRepositoryImpl$lifecycle$1$2(2);
        wifiRepositoryImpl$lifecycle$1$2.$it = wifiRepositoryImpl;
        VarHandle.storeStoreFence();
        executor.execute(wifiRepositoryImpl$lifecycle$1$2);
        return Unit.INSTANCE;
    }
}
