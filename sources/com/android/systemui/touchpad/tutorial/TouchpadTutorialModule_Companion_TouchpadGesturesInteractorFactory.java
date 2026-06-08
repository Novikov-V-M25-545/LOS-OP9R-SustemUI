package com.android.systemui.touchpad.tutorial;

import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.model.SysUiState;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TouchpadTutorialModule_Companion_TouchpadGesturesInteractorFactory implements Provider {
    public static TouchpadGesturesInteractor touchpadGesturesInteractor(SysUiState sysUiState, DisplayTracker displayTracker, CoroutineScope coroutineScope, InputDeviceTutorialLogger inputDeviceTutorialLogger) {
        TouchpadGesturesInteractor touchpadGesturesInteractor = new TouchpadGesturesInteractor();
        touchpadGesturesInteractor.sysUiState = sysUiState;
        touchpadGesturesInteractor.displayTracker = displayTracker;
        touchpadGesturesInteractor.backgroundScope = coroutineScope;
        touchpadGesturesInteractor.logger = inputDeviceTutorialLogger;
        VarHandle.storeStoreFence();
        return touchpadGesturesInteractor;
    }
}
