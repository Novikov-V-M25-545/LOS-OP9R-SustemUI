package com.android.systemui.doze;

import android.view.Display;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeScreenState$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ DozeScreenState f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DozeScreenState dozeScreenState = this.f$0;
        UdfpsController udfpsController = dozeScreenState.mUdfpsController;
        if (udfpsController == null || !udfpsController.mOnFingerDown) {
            dozeScreenState.applyScreenState(dozeScreenState.mPendingScreenState);
            dozeScreenState.mPendingScreenState = 0;
            return;
        }
        DozeLog dozeLog = dozeScreenState.mDozeLog;
        int i = dozeScreenState.mPendingScreenState;
        LogBuffer logBuffer = dozeLog.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(13), null);
        ((LogMessageImpl) logMessageObtain).str1 = Display.stateToString(i);
        logBuffer.commit(logMessageObtain);
        dozeScreenState.mHandler.postDelayed(dozeScreenState.mApplyPendingScreenState, 1200L);
    }
}
