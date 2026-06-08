package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.data.repository.DeviceEntryBypassRepositoryImpl;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryBypassInteractor {
    public final ReadonlyStateFlow isBypassEnabled;

    public DeviceEntryBypassInteractor(DeviceEntryBypassRepositoryImpl deviceEntryBypassRepositoryImpl) {
        this.isBypassEnabled = deviceEntryBypassRepositoryImpl.isBypassEnabled;
    }
}
