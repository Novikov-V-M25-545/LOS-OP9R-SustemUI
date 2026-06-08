package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CustomInputGesturesRepository {
    public final StateFlowImpl _customInputGesture;
    public final CoroutineContext bgCoroutineContext;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 customInputGestures;
    public final UserTracker userTracker;

    public CustomInputGesturesRepository(UserTracker userTracker, CoroutineContext coroutineContext) {
        this.userTracker = userTracker;
        this.bgCoroutineContext = coroutineContext;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
        this._customInputGesture = stateFlowImplMutableStateFlow;
        this.customInputGestures = FlowKt.onStart(stateFlowImplMutableStateFlow, new CustomInputGesturesRepository$customInputGestures$1(this, null));
    }

    public final InputManager getInputManager() {
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) this.userTracker;
        return (InputManager) userTrackerImpl.createCurrentUserContext(userTrackerImpl.getUserContext()).getSystemService("input");
    }
}
