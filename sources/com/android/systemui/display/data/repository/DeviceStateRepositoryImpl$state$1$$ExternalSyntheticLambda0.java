package com.android.systemui.display.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceStateRepositoryImpl$state$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DeviceStateRepositoryImpl f$0;
    public /* synthetic */ DeviceStateRepositoryImpl$state$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DeviceStateRepositoryImpl deviceStateRepositoryImpl = this.f$0;
        deviceStateRepositoryImpl.deviceStateManager.unregisterCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
