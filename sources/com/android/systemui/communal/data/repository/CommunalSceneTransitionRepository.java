package com.android.systemui.communal.data.repository;

import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSceneTransitionRepository {
    public final StateFlowImpl nextLockscreenTargetState = StateFlowKt.MutableStateFlow(null);
}
