package com.android.systemui.statusbar.notification;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.AppGlobals;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.ArraySet;
import android.util.Pair;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.CoreStartable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InstantAppNotifier implements CoreStartable, CommandQueue.Callbacks, KeyguardStateController.Callback {
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final KeyguardStateController mKeyguardStateController;
    public final Executor mMainExecutor;
    public final Executor mUiBgExecutor;
    public final UserTracker.Callback mUserSwitchListener;
    public final UserTracker mUserTracker;
    public final Handler mHandler = new Handler();
    public final ArraySet mCurrentNotifs = new ArraySet();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.InstantAppNotifier$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ InstantAppNotifier this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            Handler handler = this.this$0.mHandler;
            InstantAppNotifier$1$$ExternalSyntheticLambda0 instantAppNotifier$1$$ExternalSyntheticLambda0 = new InstantAppNotifier$1$$ExternalSyntheticLambda0();
            instantAppNotifier$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(instantAppNotifier$1$$ExternalSyntheticLambda0);
        }
    }

    public InstantAppNotifier(Context context, CommandQueue commandQueue, UserTracker userTracker, Executor executor, Executor executor2, KeyguardStateController keyguardStateController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSwitchListener = anonymousClass1;
        this.mContext = context;
        this.mCommandQueue = commandQueue;
        this.mUserTracker = userTracker;
        this.mMainExecutor = executor;
        this.mUiBgExecutor = executor2;
        this.mKeyguardStateController = keyguardStateController;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionStarting(int i, long j, long j2, boolean z) {
        if (this.mContext.getDisplayId() == i) {
            updateForegroundInstantApps();
        }
    }

    public final void checkAndPostForStack(ActivityTaskManager.RootTaskInfo rootTaskInfo, ArraySet arraySet, NotificationManager notificationManager, IPackageManager iPackageManager) {
        ApplicationInfo applicationInfo;
        try {
            ComponentName componentName = rootTaskInfo.topActivity;
            if (componentName == null) {
                return;
            }
            String packageName = componentName.getPackageName();
            if (arraySet.remove(new Pair(packageName, Integer.valueOf(rootTaskInfo.userId))) || (applicationInfo = iPackageManager.getApplicationInfo(packageName, 8192L, rootTaskInfo.userId)) == null || !applicationInfo.isInstantApp()) {
                return;
            }
            postInstantAppNotif(packageName, rootTaskInfo.userId, applicationInfo, notificationManager, rootTaskInfo.childTaskIds[r8.length - 1]);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        updateForegroundInstantApps();
    }

    public final void postInstantAppNotif(String str, int i, ApplicationInfo applicationInfo, NotificationManager notificationManager, int i2) {
        String str2;
        PendingIntent activityAsUser;
        Intent intent;
        PendingIntent pendingIntent;
        Notification.Builder builder;
        ComponentName instantAppInstallerComponent;
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.mContext.getString(R.string.instant_apps));
        this.mCurrentNotifs.add(new Pair(str, Integer.valueOf(i)));
        String string = this.mContext.getString(R.string.instant_apps_help_url);
        boolean zIsEmpty = string.isEmpty();
        String string2 = this.mContext.getString(!zIsEmpty ? R.string.instant_apps_message_with_help : R.string.instant_apps_message);
        UserHandle userHandleOf = UserHandle.of(i);
        Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, this.mContext.getString(R.string.app_info), PendingIntent.getActivityAsUser(this.mContext, 0, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", str, null)), 67108864, null, userHandleOf)).build();
        if (zIsEmpty) {
            str2 = "android.intent.action.VIEW";
            activityAsUser = null;
        } else {
            str2 = "android.intent.action.VIEW";
            activityAsUser = PendingIntent.getActivityAsUser(this.mContext, 0, new Intent("android.intent.action.VIEW").setData(Uri.parse(string)), 67108864, null, userHandleOf);
        }
        int i3 = 0;
        List recentTasks = ActivityTaskManager.getInstance().getRecentTasks(5, 0, i);
        while (true) {
            if (i3 >= recentTasks.size()) {
                intent = null;
                break;
            } else {
                if (((ActivityManager.RecentTaskInfo) recentTasks.get(i3)).id == i2) {
                    intent = ((ActivityManager.RecentTaskInfo) recentTasks.get(i3)).baseIntent;
                    break;
                }
                i3++;
            }
        }
        Notification.Builder builder2 = new Notification.Builder(this.mContext, "INS");
        if (intent == null || !intent.isWebIntent()) {
            pendingIntent = activityAsUser;
            builder = builder2;
        } else {
            intent.setComponent(null).setPackage(null).addFlags(ConstraintSet.Layout.UNSET_GONE_MARGIN).addFlags(268435456);
            pendingIntent = activityAsUser;
            PendingIntent activityAsUser2 = PendingIntent.getActivityAsUser(this.mContext, 0, intent, 67108864, ActivityOptions.makeBasic().setPendingIntentCreatorBackgroundActivityStartMode(1).toBundle(), userHandleOf);
            try {
                instantAppInstallerComponent = AppGlobals.getPackageManager().getInstantAppInstallerComponent();
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
                instantAppInstallerComponent = null;
            }
            Notification.Action actionBuild2 = new Notification.Action.Builder((Icon) null, this.mContext.getString(R.string.go_to_web), PendingIntent.getActivityAsUser(this.mContext, 0, new Intent().setComponent(instantAppInstallerComponent).setAction(str2).addCategory("android.intent.category.BROWSABLE").setIdentifier("unique:" + System.currentTimeMillis()).putExtra("android.intent.extra.PACKAGE_NAME", applicationInfo.packageName).putExtra("android.intent.extra.VERSION_CODE", applicationInfo.versionCode & Integer.MAX_VALUE).putExtra("android.intent.extra.LONG_VERSION_CODE", applicationInfo.longVersionCode).putExtra("android.intent.extra.INSTANT_APP_FAILURE", activityAsUser2), 67108864, null, userHandleOf)).build();
            builder = builder2;
            builder.addAction(actionBuild2);
        }
        Notification.Builder color = builder.addExtras(bundle).addAction(actionBuild).setContentIntent(pendingIntent).setColor(this.mContext.getColor(R.color.instant_apps_color));
        Context context = this.mContext;
        notificationManager.notifyAsUser(str, 7, color.setContentTitle(context.getString(R.string.instant_apps_title, applicationInfo.loadLabel(context.getPackageManager()))).setLargeIcon(Icon.createWithResource(str, applicationInfo.icon)).setSmallIcon(Icon.createWithResource(this.mContext.getPackageName(), R.drawable.instant_icon)).setContentText(string2).setStyle(new Notification.BigTextStyle().bigText(string2)).setOngoing(true).build(), new UserHandle(i));
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void preloadRecentApps() {
        updateForegroundInstantApps();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ((UserTrackerImpl) this.mUserTracker).addCallback(this.mUserSwitchListener, this.mMainExecutor);
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).addCallback(this);
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(NotificationManager.class);
        for (StatusBarNotification statusBarNotification : notificationManager.getActiveNotifications()) {
            if (statusBarNotification.getId() == 7) {
                notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
            }
        }
    }

    public final void updateForegroundInstantApps() {
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(NotificationManager.class);
        IPackageManager packageManager = AppGlobals.getPackageManager();
        Executor executor = this.mUiBgExecutor;
        InstantAppNotifier$$ExternalSyntheticLambda0 instantAppNotifier$$ExternalSyntheticLambda0 = new InstantAppNotifier$$ExternalSyntheticLambda0();
        instantAppNotifier$$ExternalSyntheticLambda0.f$0 = this;
        instantAppNotifier$$ExternalSyntheticLambda0.f$1 = notificationManager;
        instantAppNotifier$$ExternalSyntheticLambda0.f$2 = packageManager;
        VarHandle.storeStoreFence();
        executor.execute(instantAppNotifier$$ExternalSyntheticLambda0);
    }
}
