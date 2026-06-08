package com.android.systemui.statusbar.disableflags.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisableFlagsRepositoryImpl {
    public final ReadonlyStateFlow disableFlags;
    public final DisableFlagsLogger disableFlagsLogger;
    public final LogBuffer logBuffer;
    public final int thisDisplayId;

    public DisableFlagsRepositoryImpl(CommandQueue commandQueue, int i, CoroutineScope coroutineScope, RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, LogBuffer logBuffer, DisableFlagsLogger disableFlagsLogger) {
        this.thisDisplayId = i;
        this.logBuffer = logBuffer;
        this.disableFlagsLogger = disableFlagsLogger;
        this.disableFlags = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new DisableFlagsRepositoryImpl$disableFlags$1(commandQueue, this, remoteInputQuickSettingsDisabler, null))), new DisableFlagsRepositoryImpl$disableFlags$2(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, new DisableFlagsModel(0, 0, false));
    }
}
