package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.view.MotionEvent;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GestureRecognizerAdapter implements Consumer {
    public GestureRecognizer gestureRecognizer;
    public ChannelFlowTransformLatest gestureState;
    public InputDeviceTutorialLogger logger;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        GestureRecognizer gestureRecognizer = this.gestureRecognizer;
        if (gestureRecognizer != null) {
            gestureRecognizer.accept(motionEvent);
        } else {
            ConstantStringsLoggerImpl constantStringsLoggerImpl = this.logger.$$delegate_0;
            constantStringsLoggerImpl.buffer.log(constantStringsLoggerImpl.tag, LogLevel.WARNING, "sending MotionEvent before gesture recognizer is initialized", null);
        }
    }
}
