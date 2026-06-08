package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryBypassRepositoryImpl {
    public final ReadonlyStateFlow isBypassEnabled;

    public DeviceEntryBypassRepositoryImpl(CoroutineScope coroutineScope, KeyguardBypassController keyguardBypassController) {
        this.isBypassEnabled = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryBypassRepositoryImpl$isBypassEnabled$1(keyguardBypassController, null)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.valueOf(keyguardBypassController.getBypassEnabled()));
    }
}
