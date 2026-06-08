package com.android.systemui.screencapture.common.data.repository;

import com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureRecentTaskRepositoryImpl {
    public final ReadonlyStateFlow recentTasks;

    public ScreenCaptureRecentTaskRepositoryImpl(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ShellRecentTaskListProvider shellRecentTaskListProvider, TaskStackChangeListeners taskStackChangeListeners) {
        this.recentTasks = FlowKt.stateIn(FlowKt.flowOn(LatestConflatedKt.mapLatestConflated(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1(taskStackChangeListeners, null)), new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$2(2, null)), new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3(shellRecentTaskListProvider, null)), coroutineContext), coroutineScope, SharingStarted.Companion.Eagerly, null);
    }
}
