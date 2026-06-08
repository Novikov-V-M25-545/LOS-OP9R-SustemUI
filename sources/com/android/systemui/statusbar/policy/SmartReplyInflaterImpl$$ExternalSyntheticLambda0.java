package com.android.systemui.statusbar.policy;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.util.ArraySet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinatorKt;
import com.android.systemui.statusbar.notification.stack.shared.NotificationLocationHelperKt;
import com.android.systemui.statusbar.policy.SmartReplyView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmartReplyInflaterImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SmartReplyInflaterImpl f$0;
    public /* synthetic */ SmartReplyView.SmartReplies f$1;
    public /* synthetic */ Button f$2;
    public /* synthetic */ CharSequence f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ NotificationEntry f$5;
    public /* synthetic */ SmartReplyView f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SmartReplyInflaterImpl smartReplyInflaterImpl = this.f$0;
        SmartReplyView.SmartReplies smartReplies = this.f$1;
        Button button = this.f$2;
        CharSequence charSequence = this.f$3;
        int i = this.f$4;
        NotificationEntry notificationEntry = this.f$5;
        SmartReplyView smartReplyView = this.f$6;
        SmartReplyConstants smartReplyConstants = smartReplyInflaterImpl.constants;
        int editChoicesBeforeSending = smartReplies.remoteInput.getEditChoicesBeforeSending();
        smartReplyConstants.getClass();
        if (editChoicesBeforeSending != 1 ? editChoicesBeforeSending != 2 ? smartReplyConstants.mEditChoicesBeforeSending : true : false) {
            NotificationRemoteInputManager notificationRemoteInputManager = smartReplyInflaterImpl.remoteInputManager;
            RemoteInput remoteInput = smartReplies.remoteInput;
            PendingIntent pendingIntent = smartReplies.pendingIntent;
            NotificationEntry.EditedSuggestionInfo editedSuggestionInfo = new NotificationEntry.EditedSuggestionInfo();
            editedSuggestionInfo.originalText = charSequence;
            editedSuggestionInfo.index = i;
            VarHandle.storeStoreFence();
            notificationRemoteInputManager.activateRemoteInputOnExpanded(button, new RemoteInput[]{remoteInput}, remoteInput, pendingIntent, editedSuggestionInfo);
        } else {
            SmartReplyController smartReplyController = smartReplyInflaterImpl.smartReplyController;
            int metricsEventEnum = NotificationLocationHelperKt.getNotificationLocation(notificationEntry).toMetricsEventEnum();
            RemoteInputCoordinator remoteInputCoordinator = smartReplyController.mCallback.$tmp0;
            if (((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue()) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("onSmartReplySent(entry=", notificationEntry.key, ")", "RemoteInputCoordinator");
            }
            StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted = remoteInputCoordinator.mRebuilder.rebuildWithRemoteInputInserted(notificationEntry, charSequence, true, null, null);
            NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = remoteInputCoordinator.mNotifUpdater;
            if (notifCollection$$ExternalSyntheticLambda12 == null) {
                notifCollection$$ExternalSyntheticLambda12 = null;
            }
            notifCollection$$ExternalSyntheticLambda12.onInternalNotificationUpdate(statusBarNotificationRebuildWithRemoteInputInserted, "Adding smart reply spinner for sent");
            remoteInputCoordinator.mRemoteInputActiveExtender.endLifetimeExtensionAfterDelay(notificationEntry.key, 500L);
            ((ArraySet) smartReplyController.mSendingKeys).add(notificationEntry.key);
            try {
                try {
                    smartReplyController.mBarService.onNotificationSmartReplySent(notificationEntry.mSbn.getKey(), i, charSequence, metricsEventEnum, false);
                    charSequence = charSequence;
                } catch (RemoteException unused) {
                    charSequence = charSequence;
                }
            } catch (RemoteException unused2) {
            }
            notificationEntry.hasSentReply = true;
            try {
                Bundle bundle = new Bundle();
                bundle.putString(smartReplies.remoteInput.getResultKey(), charSequence.toString());
                Intent intentAddFlags = new Intent().addFlags(268435456);
                RemoteInput.addResultsToIntent(new RemoteInput[]{smartReplies.remoteInput}, intentAddFlags, bundle);
                RemoteInput.setResultsSource(intentAddFlags, 1);
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                smartReplies.pendingIntent.send(smartReplyInflaterImpl.context, 0, intentAddFlags, null, null, null, activityOptionsMakeBasic.toBundle());
            } catch (PendingIntent.CanceledException e) {
                Log.w("SmartReplyViewInflater", "Unable to send smart reply", e);
            }
            View view = smartReplyView.mSmartReplyContainer;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        return Boolean.FALSE;
    }
}
