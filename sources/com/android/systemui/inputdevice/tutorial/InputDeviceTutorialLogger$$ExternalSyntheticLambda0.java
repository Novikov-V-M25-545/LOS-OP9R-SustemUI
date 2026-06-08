package com.android.systemui.inputdevice.tutorial;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InputDeviceTutorialLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ InputDeviceTutorialLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Received connection state: touchpad connected: " + logMessage.getBool1() + " keyboard connected: " + logMessage.getBool2();
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Opening ", logMessage.getStr1());
            case 2:
                return MotionLayout$$ExternalSyntheticOutline0.m("Moving from ", logMessage.getStr1(), " screen to ", logMessage.getStr2(), " screen");
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Closing ", logMessage.getStr1());
            case 4:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Launching ", logMessage.getStr1(), " tutorial");
            case 5:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Emitting new screen ", logMessage.getStr1(), " in ", logMessage.getStr2());
            case 6:
                return TextUndoManager$$ExternalSyntheticOutline0.m(logMessage.getStr1(), " has connected for the first time");
            case 7:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Going back to ", logMessage.getStr1(), " screen");
            case 8:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("next screen should be ", logMessage.getStr1(), " but required hardware is missing");
            default:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("going to ", logMessage.getStr1(), " screen");
        }
    }
}
