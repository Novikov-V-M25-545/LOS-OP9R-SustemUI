package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputRepositoryImpl {
    public final NotificationRemoteInputManager notificationRemoteInputManager;
    public final Flow isRemoteInputActive = FlowConflatedKt.conflatedCallbackFlow(new RemoteInputRepositoryImpl$_isRemoteInputActive$1(this, null));
    public final StateFlowImpl remoteInputRowBottomBound = StateFlowKt.MutableStateFlow(null);

    public RemoteInputRepositoryImpl(NotificationRemoteInputManager notificationRemoteInputManager) {
        this.notificationRemoteInputManager = notificationRemoteInputManager;
    }
}
