package com.android.systemui.statusbar.window.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarWindowStatePerDisplayRepositoryImpl implements StatusBarWindowStatePerDisplayRepository {
    public final CommandQueue commandQueue;
    public final int thisDisplayId;
    public final ReadonlyStateFlow windowState;

    public StatusBarWindowStatePerDisplayRepositoryImpl(int i, CommandQueue commandQueue, CoroutineScope coroutineScope) {
        this.thisDisplayId = i;
        this.commandQueue = commandQueue;
        this.windowState = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new StatusBarWindowStatePerDisplayRepositoryImpl$windowState$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, StatusBarWindowState.Hidden);
    }
}
