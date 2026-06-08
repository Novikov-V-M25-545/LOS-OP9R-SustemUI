package com.android.systemui.unfold.data.repository;

import android.os.PowerManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenTimeoutPolicyRepository {
    public final Executor executor;
    public final PowerManager powerManager;
    public final ReadonlyStateFlow screenTimeoutActive;

    public ScreenTimeoutPolicyRepository(PowerManager powerManager, Executor executor, CoroutineScope coroutineScope) {
        this.powerManager = powerManager;
        this.executor = executor;
        this.screenTimeoutActive = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new ScreenTimeoutPolicyRepository$screenTimeoutActive$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.TRUE);
    }
}
