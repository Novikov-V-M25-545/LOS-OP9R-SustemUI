package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchpadTutorialViewModel extends ViewModel {
    public StateFlowImpl _screen;
    public TouchpadGesturesInteractor gesturesInteractor;
    public InputDeviceTutorialLogger logger;
    public StateFlowImpl screen;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements ViewModelProvider.Factory {
        public TouchpadGesturesInteractor gesturesInteractor;
        public InputDeviceTutorialLogger logger;

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel create(Class cls) {
            TouchpadGesturesInteractor touchpadGesturesInteractor = this.gesturesInteractor;
            InputDeviceTutorialLogger inputDeviceTutorialLogger = this.logger;
            TouchpadTutorialViewModel touchpadTutorialViewModel = new TouchpadTutorialViewModel();
            touchpadTutorialViewModel.gesturesInteractor = touchpadGesturesInteractor;
            touchpadTutorialViewModel.logger = inputDeviceTutorialLogger;
            StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Screen.TUTORIAL_SELECTION);
            touchpadTutorialViewModel._screen = stateFlowImplMutableStateFlow;
            touchpadTutorialViewModel.screen = stateFlowImplMutableStateFlow;
            VarHandle.storeStoreFence();
            return touchpadTutorialViewModel;
        }
    }

    public final void goTo(Screen screen) {
        InputDeviceTutorialLogger inputDeviceTutorialLogger = this.logger;
        InputDeviceTutorialLogger.TutorialContext tutorialContext = InputDeviceTutorialLogger.TutorialContext.TOUCHPAD_TUTORIAL;
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(5);
        LogBuffer logBuffer = inputDeviceTutorialLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", LogLevel.INFO, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = screen.toString();
        logMessageImpl.str2 = tutorialContext.getString();
        logBuffer.commit(logMessageObtain);
        StateFlowImpl stateFlowImpl = this._screen;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, screen);
    }
}
