package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceProvisioningInteractor {
    public final Flow isDeviceProvisioned;
    public final DeviceProvisioningRepositoryImpl repository;

    public DeviceProvisioningInteractor(DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl) {
        this.repository = deviceProvisioningRepositoryImpl;
        this.isDeviceProvisioned = deviceProvisioningRepositoryImpl.isDeviceProvisioned;
    }
}
