package com.android.systemui.touchpad.tutorial.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.model.SysUiState;
import com.android.systemui.settings.DisplayTracker;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchpadGesturesInteractor {
    public CoroutineScope backgroundScope;
    public DisplayTracker displayTracker;
    public InputDeviceTutorialLogger logger;
    public SysUiState sysUiState;

    public final void disableGestures() {
        ConstantStringsLoggerImpl constantStringsLoggerImpl = this.logger.$$delegate_0;
        constantStringsLoggerImpl.buffer.log(constantStringsLoggerImpl.tag, LogLevel.DEBUG, "Disabling touchpad gestures across the system", null);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new TouchpadGesturesInteractor$setGesturesState$1(this, true, null), 7);
    }

    public final void enableGestures() {
        ConstantStringsLoggerImpl constantStringsLoggerImpl = this.logger.$$delegate_0;
        constantStringsLoggerImpl.buffer.log(constantStringsLoggerImpl.tag, LogLevel.DEBUG, "Enabling touchpad gestures across the system", null);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new TouchpadGesturesInteractor$setGesturesState$1(this, false, null), 7);
    }
}
