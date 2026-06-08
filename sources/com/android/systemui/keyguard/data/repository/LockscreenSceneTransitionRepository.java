package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenSceneTransitionRepository {
    public static final KeyguardState DEFAULT_STATE = KeyguardState.LOCKSCREEN;
    public StateFlowImpl nextLockscreenTargetState;
}
