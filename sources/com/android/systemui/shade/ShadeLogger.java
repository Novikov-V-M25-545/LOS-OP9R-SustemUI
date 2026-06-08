package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeLogger {
    public LogBuffer buffer;

    public final void d(String str) {
        this.buffer.log("systemui.shade", LogLevel.DEBUG, str, null);
    }

    public final void logEndMotionEvent(boolean z, String str, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(9), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logBuffer.commit(logMessageObtain);
    }

    public final void logExpansionChanged(String str, float f, boolean z, boolean z2, float f2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        ShadeLogger$$ExternalSyntheticLambda15 shadeLogger$$ExternalSyntheticLambda15 = new ShadeLogger$$ExternalSyntheticLambda15();
        shadeLogger$$ExternalSyntheticLambda15.f$0 = f2;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", logLevel, shadeLogger$$ExternalSyntheticLambda15, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.double1 = f;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logMessageImpl.long1 = (long) f2;
        logBuffer.commit(logMessageObtain);
    }

    public final void logMotionEvent(MotionEvent motionEvent, String str) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(18), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.long1 = motionEvent.getEventTime();
        logMessageImpl.long2 = motionEvent.getDownTime();
        logMessageImpl.int1 = motionEvent.getAction();
        logMessageImpl.int2 = motionEvent.getClassification();
        logBuffer.commit(logMessageObtain);
    }

    public final void logMotionEventStatusBarState(MotionEvent motionEvent, int i, String str) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(19), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.long1 = motionEvent.getEventTime();
        logMessageImpl.long2 = motionEvent.getDownTime();
        logMessageImpl.int1 = motionEvent.getAction();
        logMessageImpl.int2 = i;
        logMessageImpl.double1 = motionEvent.getY();
        logBuffer.commit(logMessageObtain);
    }

    public final void logPanelClosedOnDown(String str, boolean z, float f) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logMessageImpl.double1 = f;
        logBuffer.commit(logMessageObtain);
    }

    public final void v(String str) {
        this.buffer.log("systemui.shade", LogLevel.VERBOSE, str, null);
    }
}
