package com.android.systemui.statusbar.phone;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.os.RemoteException;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.ActionClickLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.NotificationRemoteInputManager$1$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ StatusBarRemoteInputCallback f$0;
    public /* synthetic */ PendingIntent f$1;
    public /* synthetic */ Integer f$2;
    public /* synthetic */ NotificationRemoteInputManager$1$$ExternalSyntheticLambda0 f$3;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.f$0;
        PendingIntent pendingIntent = this.f$1;
        Integer num = this.f$2;
        NotificationRemoteInputManager$1$$ExternalSyntheticLambda0 notificationRemoteInputManager$1$$ExternalSyntheticLambda0 = this.f$3;
        LogBuffer logBuffer = statusBarRemoteInputCallback.mActionClickLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("ActionClickLogger", LogLevel.DEBUG, new ActionClickLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = pendingIntent.toString();
        logMessageImpl.int1 = num != null ? num.intValue() : ConstraintSet.Layout.UNSET_GONE_MARGIN;
        logBuffer.commit(logMessageObtain);
        try {
            ActivityManager.getService().resumeAppSwitches();
        } catch (RemoteException unused) {
        }
        if (!notificationRemoteInputManager$1$$ExternalSyntheticLambda0.handleClick()) {
            return false;
        }
        statusBarRemoteInputCallback.mShadeController.closeShadeIfOpen();
        return false;
    }
}
