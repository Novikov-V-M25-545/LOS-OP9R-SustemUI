package com.android.systemui.statusbar.phone;

import android.app.PendingIntent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5 implements StatusBarNotificationActivityStarter.OnKeyguardDismissedAction {
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;

    @Override // com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter.OnKeyguardDismissedAction
    public final boolean onDismiss(PendingIntent pendingIntent, boolean z, boolean z2, boolean z3) {
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = this.f$2;
        ShadeController shadeController = statusBarNotificationActivityStarter.mShadeController;
        LogBuffer logBuffer = statusBarNotificationActivityStarter.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifActivityStarter", LogLevel.DEBUG, new StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0(6), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda7 statusBarNotificationActivityStarter$$ExternalSyntheticLambda7 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda7();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$0 = statusBarNotificationActivityStarter;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$1 = notificationEntry;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$2 = expandableNotificationRow;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$3 = pendingIntent;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$4 = z;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$5 = z2;
        VarHandle.storeStoreFence();
        if (z3) {
            ((BaseShadeControllerImpl) shadeController).postCollapseActions.add(statusBarNotificationActivityStarter$$ExternalSyntheticLambda7);
            shadeController.collapseShade(true);
        } else {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) statusBarNotificationActivityStarter.mKeyguardStateController;
            if (keyguardStateControllerImpl.mShowing && keyguardStateControllerImpl.mOccluded) {
                statusBarNotificationActivityStarter.mStatusBarKeyguardViewManager.mAfterKeyguardGoneRunnables.add(statusBarNotificationActivityStarter$$ExternalSyntheticLambda7);
                shadeController.collapseShade();
            } else {
                statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.run();
            }
        }
        return z2 || !statusBarNotificationActivityStarter.mPanelExpansionInteractor.isFullyCollapsed();
    }
}
