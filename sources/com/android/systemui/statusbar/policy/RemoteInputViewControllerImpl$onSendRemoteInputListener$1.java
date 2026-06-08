package com.android.systemui.statusbar.policy;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.NotificationRemoteInputManager$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.wm.shell.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputViewControllerImpl$onSendRemoteInputListener$1 implements Runnable {
    public /* synthetic */ RemoteInputViewControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Intent intentAddFlags;
        RemoteInputViewControllerImpl remoteInputViewControllerImpl = this.this$0;
        NotificationEntry notificationEntry = remoteInputViewControllerImpl.entry;
        RemoteInput remoteInput = remoteInputViewControllerImpl.remoteInput;
        if (remoteInput == null) {
            Log.e("RemoteInput", "cannot send remote input, RemoteInput data is null");
            return;
        }
        PendingIntent pendingIntent = remoteInputViewControllerImpl.pendingIntent;
        if (pendingIntent == null) {
            Log.e("RemoteInput", "cannot send remote input, PendingIntent is null");
            return;
        }
        RemoteInputView remoteInputView = remoteInputViewControllerImpl.view;
        if (notificationEntry.remoteInputAttachment == null) {
            Bundle bundle = new Bundle();
            bundle.putString(remoteInput.getResultKey(), remoteInputView.mEditText.getText().toString());
            intentAddFlags = new Intent().addFlags(268435456);
            RemoteInput.addResultsToIntent(remoteInputViewControllerImpl.remoteInputs, intentAddFlags, bundle);
            notificationEntry.remoteInputText = remoteInputView.mEditText.getText();
            remoteInputView.setAttachment(null);
            notificationEntry.remoteInputUri = null;
            notificationEntry.remoteInputMimeType = null;
            RemoteInput.setResultsSource(intentAddFlags, notificationEntry.editedSuggestionInfo != null ? 1 : 0);
        } else {
            String str = notificationEntry.remoteInputMimeType;
            Uri uri = notificationEntry.remoteInputUri;
            HashMap map = new HashMap();
            map.put(str, uri);
            RemoteInputController remoteInputController = remoteInputViewControllerImpl.remoteInputController;
            StatusBarNotification statusBarNotification = notificationEntry.mSbn;
            RemoteInputUriController remoteInputUriController = remoteInputController.mRemoteInputUriController;
            remoteInputUriController.getClass();
            try {
                remoteInputUriController.mStatusBarManagerService.grantInlineReplyUriPermission(statusBarNotification.getKey(), uri, statusBarNotification.getUser(), statusBarNotification.getPackageName());
            } catch (Exception e) {
                Log.e("RemoteInputUriController", "Failed to grant URI permissions:" + e.getMessage(), e);
            }
            Intent intentAddFlags2 = new Intent().addFlags(268435456);
            RemoteInput.addDataResultToIntent(remoteInput, intentAddFlags2, map);
            Bundle bundle2 = new Bundle();
            bundle2.putString(remoteInput.getResultKey(), remoteInputView.mEditText.getText().toString());
            RemoteInput.addResultsToIntent(remoteInputViewControllerImpl.remoteInputs, intentAddFlags2, bundle2);
            CharSequence label = notificationEntry.remoteInputAttachment.getClip().getDescription().getLabel();
            if (TextUtils.isEmpty(label)) {
                label = remoteInputView.getResources().getString(R.string.remote_input_image_insertion_text);
            }
            if (!TextUtils.isEmpty(remoteInputView.mEditText.getText())) {
                label = "\"" + ((Object) label) + "\" " + ((Object) remoteInputView.mEditText.getText());
            }
            notificationEntry.remoteInputText = label;
            RemoteInput.setResultsSource(intentAddFlags2, notificationEntry.editedSuggestionInfo != null ? 1 : 0);
            intentAddFlags = intentAddFlags2;
        }
        RemoteInputViewControllerImpl remoteInputViewControllerImpl2 = this.this$0;
        RemoteInputController remoteInputController2 = remoteInputViewControllerImpl2.remoteInputController;
        RemoteInputView remoteInputView2 = remoteInputViewControllerImpl2.view;
        NotificationEntry notificationEntry2 = remoteInputViewControllerImpl2.entry;
        NotificationRemoteInputManager$$ExternalSyntheticLambda2 notificationRemoteInputManager$$ExternalSyntheticLambda2 = remoteInputViewControllerImpl2.bouncerChecker;
        remoteInputView2.mEditText.setEnabled(false);
        remoteInputView2.mSending = true;
        remoteInputView2.mSendButton.setVisibility(4);
        remoteInputView2.mProgressBar.setVisibility(0);
        remoteInputView2.mEditText.mShowImeOnInputConnection = false;
        notificationEntry2.lastRemoteInputSent = SystemClock.elapsedRealtime();
        notificationEntry2.mRemoteEditImeAnimatingAway = true;
        String str2 = notificationEntry2.key;
        Object obj = remoteInputView2.mToken;
        remoteInputController2.getClass();
        Objects.requireNonNull(str2);
        Objects.requireNonNull(obj);
        remoteInputController2.mSpinning.put(str2, obj);
        remoteInputController2.removeRemoteInput(notificationEntry2, remoteInputView2.mToken, "RemoteInputViewController#sendRemoteInput");
        int size = remoteInputController2.mCallbacks.size();
        for (int i = 0; i < size; i++) {
            ((RemoteInputController.Callback) remoteInputController2.mCallbacks.get(i)).onRemoteInputSent(notificationEntry2);
        }
        notificationEntry2.hasSentReply = true;
        Iterator it = CollectionsKt.toList(remoteInputViewControllerImpl2.onSendListeners).iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        remoteInputViewControllerImpl2.shortcutManager.onApplicationActive(notificationEntry2.mSbn.getPackageName(), notificationEntry2.mSbn.getUser().getIdentifier());
        remoteInputViewControllerImpl2.uiEventLogger.logWithInstanceId(RemoteInputView.NotificationRemoteInputEvent.NOTIFICATION_REMOTE_INPUT_SEND, notificationEntry2.mSbn.getUid(), notificationEntry2.mSbn.getPackageName(), notificationEntry2.mSbn.getInstanceId());
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            pendingIntent.send(remoteInputView2.getContext(), 0, intentAddFlags, null, null, null, activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e2) {
            Log.i("RemoteInput", "Unable to send remote input result", e2);
            remoteInputViewControllerImpl2.uiEventLogger.logWithInstanceId(RemoteInputView.NotificationRemoteInputEvent.NOTIFICATION_REMOTE_INPUT_FAILURE, notificationEntry2.mSbn.getUid(), notificationEntry2.mSbn.getPackageName(), notificationEntry2.mSbn.getInstanceId());
        }
        remoteInputView2.setAttachment(null);
    }
}
