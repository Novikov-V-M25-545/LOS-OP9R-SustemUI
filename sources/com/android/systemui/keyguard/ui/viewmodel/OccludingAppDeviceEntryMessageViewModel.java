package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OccludingAppDeviceEntryMessageViewModel {
    public final ChannelFlowTransformLatest message;

    public OccludingAppDeviceEntryMessageViewModel(OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor) {
        this.message = occludingAppDeviceEntryInteractor.message;
    }
}
