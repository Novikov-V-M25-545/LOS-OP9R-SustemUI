package com.android.systemui.display.data.repository;

import android.app.ActivityManager;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KioskModeRepositoryImpl {
    public final ActivityManager activityManager;
    public final ReadonlyStateFlow isInKioskMode;
    public final TaskStackChangeListeners taskStackChangeListeners;

    public KioskModeRepositoryImpl(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ActivityManager activityManager, TaskStackChangeListeners taskStackChangeListeners) {
        this.activityManager = activityManager;
        this.taskStackChangeListeners = taskStackChangeListeners;
        this.isInKioskMode = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new KioskModeRepositoryImpl$isInKioskMode$1(this, null)), new KioskModeRepositoryImpl$isInKioskMode$2(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
    }
}
