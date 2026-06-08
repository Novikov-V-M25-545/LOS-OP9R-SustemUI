package com.android.systemui.statusbar;

import android.app.PendingIntent;
import android.util.Pair;
import android.view.View;
import android.widget.RemoteViews;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinatorKt;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRemoteInputManager$1$$ExternalSyntheticLambda0 {
    public /* synthetic */ NotificationRemoteInputManager.AnonymousClass1 f$0;
    public /* synthetic */ RemoteViews.RemoteResponse f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ ExpandableNotificationRow f$3;
    public /* synthetic */ PendingIntent f$4;
    public /* synthetic */ Integer f$5;

    public final boolean handleClick() {
        NotificationRemoteInputManager.AnonymousClass1 anonymousClass1 = this.f$0;
        RemoteViews.RemoteResponse remoteResponse = this.f$1;
        View view = this.f$2;
        ExpandableNotificationRow expandableNotificationRow = this.f$3;
        PendingIntent pendingIntent = this.f$4;
        Integer num = this.f$5;
        Pair launchOptions = remoteResponse.getLaunchOptions(view);
        ActionClickLogger actionClickLogger = anonymousClass1.this$0.mLogger;
        String str = expandableNotificationRow.mLoggingKey;
        LogBuffer logBuffer = actionClickLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("ActionClickLogger", LogLevel.DEBUG, new ActionClickLogger$$ExternalSyntheticLambda0(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = pendingIntent.toString();
        logMessageImpl.int1 = num != null ? num.intValue() : ConstraintSet.Layout.UNSET_GONE_MARGIN;
        logBuffer.commit(logMessageObtain);
        boolean zStartPendingIntent = RemoteViews.startPendingIntent(view, pendingIntent, launchOptions);
        if (zStartPendingIntent) {
            NotificationRemoteInputManager notificationRemoteInputManager = anonymousClass1.this$0;
            EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
            if (entryAdapter != null) {
                RemoteInputCoordinator remoteInputCoordinator = notificationRemoteInputManager.mRemoteInputListener;
                if (remoteInputCoordinator != null) {
                    String key = entryAdapter.getKey();
                    if (((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue()) {
                        BluetoothUtils$$ExternalSyntheticOutline0.m("releaseNotificationIfKeptForRemoteInputHistory(entry=", key, ")", "RemoteInputCoordinator");
                    }
                    remoteInputCoordinator.mRemoteInputActiveExtender.endLifetimeExtensionAfterDelay(key, 200L);
                }
                entryAdapter.onNotificationActionClicked();
            }
        }
        return zStartPendingIntent;
    }
}
