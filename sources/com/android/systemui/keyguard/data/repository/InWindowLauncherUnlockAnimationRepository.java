package com.android.systemui.keyguard.data.repository;

import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InWindowLauncherUnlockAnimationRepository {
    public final StateFlowImpl isLauncherUnderneath;
    public final StateFlowImpl launcherActivityClass;
    public final StateFlowImpl launcherSmartspaceState;
    public final StateFlowImpl startedUnlockAnimation;

    public InWindowLauncherUnlockAnimationRepository() {
        Boolean bool = Boolean.FALSE;
        this.startedUnlockAnimation = StateFlowKt.MutableStateFlow(bool);
        StateFlowKt.MutableStateFlow(null);
        this.launcherActivityClass = StateFlowKt.MutableStateFlow(null);
        this.launcherSmartspaceState = StateFlowKt.MutableStateFlow(null);
        this.isLauncherUnderneath = StateFlowKt.MutableStateFlow(bool);
    }
}
