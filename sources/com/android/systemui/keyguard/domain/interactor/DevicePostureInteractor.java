package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.DevicePostureRepositoryImpl;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DevicePostureInteractor {
    public final Flow posture;

    public DevicePostureInteractor(DevicePostureRepositoryImpl devicePostureRepositoryImpl) {
        this.posture = devicePostureRepositoryImpl.getCurrentDevicePosture();
    }
}
