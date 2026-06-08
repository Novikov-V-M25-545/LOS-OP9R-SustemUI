package com.android.systemui.dreams.callbacks;

import android.util.Log;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.DreamLogger$$ExternalSyntheticLambda0;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shared.condition.Monitor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AssistantAttentionCallback implements Monitor.Callback {
    public DreamOverlayStateController mStateController;

    @Override // com.android.systemui.shared.condition.Monitor.Callback
    public final void onConditionsChanged(boolean z) {
        if (Log.isLoggable("AssistAttentionCallback", 3)) {
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("onConditionChanged:", "AssistAttentionCallback", z);
        }
        DreamOverlayStateController dreamOverlayStateController = this.mStateController;
        DreamLogger dreamLogger = dreamOverlayStateController.logger;
        dreamLogger.getClass();
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(6), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        dreamOverlayStateController.modifyState(z ? 2 : 1, 16);
    }
}
