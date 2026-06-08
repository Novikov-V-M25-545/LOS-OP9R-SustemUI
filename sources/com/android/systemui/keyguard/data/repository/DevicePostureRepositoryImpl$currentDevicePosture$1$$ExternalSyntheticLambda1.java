package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DevicePostureRepositoryImpl f$0;
    public /* synthetic */ DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DevicePostureRepositoryImpl devicePostureRepositoryImpl = this.f$0;
        ((DevicePostureControllerImpl) devicePostureRepositoryImpl.postureController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
