package com.android.systemui;

import android.app.AlertDialog;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.UserInfo;
import android.os.Bundle;
import android.os.UserHandle;
import com.android.systemui.GuestResetOrExitSessionReceiver;
import com.android.systemui.qs.QSUserSwitcherEvent;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GuestResumeSessionReceiver {
    public static final String SETTING_GUEST_HAS_LOGGED_IN = "systemui.guest_has_logged_in";
    public final GuestSessionNotification mGuestSessionNotification;
    public final Executor mMainExecutor;
    public AlertDialog mNewSessionDialog;
    public final GuestResetOrExitSessionReceiver.ResetSessionDialogFactory mResetSessionDialogFactory;
    public final SecureSettings mSecureSettings;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.GuestResumeSessionReceiver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ GuestResumeSessionReceiver this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            GuestResumeSessionReceiver guestResumeSessionReceiver = this.this$0;
            SecureSettings secureSettings = guestResumeSessionReceiver.mSecureSettings;
            AlertDialog alertDialog = guestResumeSessionReceiver.mNewSessionDialog;
            if (alertDialog != null && alertDialog.isShowing()) {
                guestResumeSessionReceiver.mNewSessionDialog.cancel();
                guestResumeSessionReceiver.mNewSessionDialog = null;
            }
            UserInfo userInfo = ((UserTrackerImpl) guestResumeSessionReceiver.mUserTracker).getUserInfo();
            if (userInfo.isGuest()) {
                int intForUser = secureSettings.getIntForUser(0, GuestResumeSessionReceiver.SETTING_GUEST_HAS_LOGGED_IN, i);
                if (intForUser == 0) {
                    secureSettings.putIntForUser(1, GuestResumeSessionReceiver.SETTING_GUEST_HAS_LOGGED_IN, i);
                    intForUser = 1;
                } else if (intForUser == 1) {
                    intForUser = 2;
                    secureSettings.putIntForUser(2, GuestResumeSessionReceiver.SETTING_GUEST_HAS_LOGGED_IN, i);
                }
                GuestSessionNotification guestSessionNotification = guestResumeSessionReceiver.mGuestSessionNotification;
                boolean z = intForUser <= 1;
                if (userInfo.isGuest()) {
                    String string = userInfo.isEphemeral() ? guestSessionNotification.mContext.getString(R.string.guest_notification_ephemeral) : z ? guestSessionNotification.mContext.getString(R.string.guest_notification_non_ephemeral) : guestSessionNotification.mContext.getString(R.string.guest_notification_non_ephemeral_non_first_login);
                    Intent intent = new Intent("android.intent.action.GUEST_EXIT");
                    Intent intent2 = new Intent("android.settings.USER_SETTINGS");
                    Context context2 = guestSessionNotification.mContext;
                    UserHandle userHandle = UserHandle.SYSTEM;
                    PendingIntent broadcastAsUser = PendingIntent.getBroadcastAsUser(context2, 0, intent, 67108864, userHandle);
                    Notification.Builder contentIntent = new Notification.Builder(guestSessionNotification.mContext, "ALR").setSmallIcon(R.drawable.ic_account_circle).setContentTitle(guestSessionNotification.mContext.getString(R.string.guest_notification_session_active)).setContentText(string).setPriority(0).setOngoing(true).setContentIntent(PendingIntent.getActivityAsUser(guestSessionNotification.mContext, 0, intent2, 335544320, null, UserHandle.of(userInfo.id)));
                    if (!z) {
                        contentIntent.addAction(R.drawable.ic_sysbar_home, guestSessionNotification.mContext.getString(R.string.guest_reset_guest_confirm_button), PendingIntent.getBroadcastAsUser(guestSessionNotification.mContext, 0, new Intent("android.intent.action.GUEST_RESET"), 67108864, userHandle));
                    }
                    contentIntent.addAction(R.drawable.ic_sysbar_home, guestSessionNotification.mContext.getString(R.string.guest_exit_button), broadcastAsUser);
                    Bundle bundle = new Bundle();
                    bundle.putString("android.substName", guestSessionNotification.mContext.getString(R.string.guest_notification_app_name));
                    contentIntent.addExtras(bundle);
                    guestSessionNotification.mNotificationManager.notifyAsUser(null, 70, contentIntent.build(), UserHandle.of(userInfo.id));
                }
                if (intForUser > 1) {
                    SystemUIDialog systemUIDialogCreate = guestResumeSessionReceiver.mResetSessionDialogFactory.create(i);
                    guestResumeSessionReceiver.mNewSessionDialog = systemUIDialogCreate;
                    systemUIDialogCreate.show();
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class ResetSessionDialog extends SystemUIDialog implements DialogInterface.OnClickListener {
        public static final int BUTTON_DONTWIPE = -1;
        public static final int BUTTON_WIPE = -2;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (i == -2) {
                QSUserSwitcherEvent qSUserSwitcherEvent = QSUserSwitcherEvent.QS_USER_SWITCH;
                throw null;
            }
            if (i != -1) {
                return;
            }
            QSUserSwitcherEvent qSUserSwitcherEvent2 = QSUserSwitcherEvent.QS_USER_SWITCH;
            throw null;
        }
    }

    public GuestResumeSessionReceiver(Executor executor, UserTracker userTracker, SecureSettings secureSettings, GuestSessionNotification guestSessionNotification, GuestResetOrExitSessionReceiver.ResetSessionDialogFactory resetSessionDialogFactory) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mMainExecutor = executor;
        this.mUserTracker = userTracker;
        this.mSecureSettings = secureSettings;
        this.mGuestSessionNotification = guestSessionNotification;
        this.mResetSessionDialogFactory = resetSessionDialogFactory;
    }
}
