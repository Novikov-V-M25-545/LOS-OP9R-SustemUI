package com.android.systemui.camera;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.IApplicationThread;
import android.app.ProfilerInfo;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraGestureHelper {
    public final ActivityIntentHelper activityIntentHelper;
    public final ActivityManager activityManager;
    public final ActivityStarter activityStarter;
    public final IActivityTaskManager activityTaskManager;
    public final CameraIntentsWrapper cameraIntents;
    public final ContentResolver contentResolver;
    public final Context context;
    public final DevicePolicyManager devicePolicyManager;
    public final KeyguardStateController keyguardStateController;
    public final NotificationLockscreenUserManager lockscreenUserManager;
    public final PackageManager packageManager;
    public final SelectedUserInteractor selectedUserInteractor;
    public final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public final Executor uiExecutor;

    /* JADX INFO: renamed from: com.android.systemui.camera.CameraGestureHelper$launchCamera$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Intent $intent;
        public /* synthetic */ CameraGestureHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setDisallowEnterPictureInPictureWhileLaunching(true);
            activityOptionsMakeBasic.setRotationAnimationHint(3);
            this.$intent.collectExtraIntentKeys();
            try {
                CameraGestureHelper cameraGestureHelper = this.this$0;
                IActivityTaskManager iActivityTaskManager = cameraGestureHelper.activityTaskManager;
                String basePackageName = cameraGestureHelper.context.getBasePackageName();
                String attributionTag = this.this$0.context.getAttributionTag();
                Intent intent = this.$intent;
                iActivityTaskManager.startActivityAsUser((IApplicationThread) null, basePackageName, attributionTag, intent, intent.resolveTypeIfNeeded(this.this$0.contentResolver), (IBinder) null, (String) null, 0, 268435456, (ProfilerInfo) null, activityOptionsMakeBasic.toBundle(), this.this$0.selectedUserInteractor.getSelectedUserId());
            } catch (RemoteException e) {
                Log.w("CameraGestureHelper", "Unable to start camera activity", e);
            }
        }
    }

    public CameraGestureHelper(Context context, KeyguardStateController keyguardStateController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, PackageManager packageManager, ActivityManager activityManager, ActivityStarter activityStarter, ActivityIntentHelper activityIntentHelper, IActivityTaskManager iActivityTaskManager, CameraIntentsWrapper cameraIntentsWrapper, ContentResolver contentResolver, Executor executor, SelectedUserInteractor selectedUserInteractor, DevicePolicyManager devicePolicyManager, NotificationLockscreenUserManager notificationLockscreenUserManager) {
        this.context = context;
        this.keyguardStateController = keyguardStateController;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.packageManager = packageManager;
        this.activityManager = activityManager;
        this.activityStarter = activityStarter;
        this.activityIntentHelper = activityIntentHelper;
        this.activityTaskManager = iActivityTaskManager;
        this.cameraIntents = cameraIntentsWrapper;
        this.contentResolver = contentResolver;
        this.uiExecutor = executor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.devicePolicyManager = devicePolicyManager;
        this.lockscreenUserManager = notificationLockscreenUserManager;
    }

    public final boolean canCameraGestureBeLaunched(int i) {
        ActivityInfo activityInfo;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.statusBarKeyguardViewManager;
        DevicePolicyManager devicePolicyManager = this.devicePolicyManager;
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) this.lockscreenUserManager;
        if (!devicePolicyManager.getCameraDisabled(null, notificationLockscreenUserManagerImpl.mCurrentUserId) && (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || statusBarKeyguardViewManager.mKeyguardSecurityModel.getSecurityMode(statusBarKeyguardViewManager.mSelectedUserInteractor.getSelectedUserId()) == KeyguardSecurityModel.SecurityMode.None || (this.devicePolicyManager.getKeyguardDisabledFeatures(null, notificationLockscreenUserManagerImpl.mCurrentUserId) & 2) == 0)) {
            if (statusBarKeyguardViewManager.needsFullscreenBouncer()) {
                Log.i("CameraGestureHelper", "Cannot launch camera when SIM bouncer is needed");
                return false;
            }
            ResolveInfo resolveInfoResolveActivityAsUser = this.packageManager.resolveActivityAsUser(getStartCameraIntent(), 65536, this.selectedUserInteractor.getSelectedUserId());
            String str = (resolveInfoResolveActivityAsUser == null || (activityInfo = resolveInfoResolveActivityAsUser.activityInfo) == null) ? null : activityInfo.packageName;
            if (str != null) {
                if (i == 0) {
                    List<ActivityManager.RunningTaskInfo> runningTasks = this.activityManager.getRunningTasks(1);
                    if (!runningTasks.isEmpty()) {
                        ComponentName componentName = runningTasks.get(0).topActivity;
                        if (str.equals(componentName != null ? componentName.getPackageName() : null)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.Intent getStartCameraIntent() {
        /*
            r4 = this;
            com.android.systemui.user.domain.interactor.SelectedUserInteractor r0 = r4.selectedUserInteractor
            int r0 = r0.getSelectedUserId()
            com.android.systemui.statusbar.policy.KeyguardStateController r1 = r4.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r1 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r1
            boolean r2 = r1.mCanDismissLockScreen
            boolean r3 = r1.mShowing
            boolean r1 = r1.mSecure
            com.android.systemui.camera.CameraIntentsWrapper r4 = r4.cameraIntents
            if (r3 == 0) goto L31
            if (r1 == 0) goto L31
            if (r2 != 0) goto L31
            android.content.Context r4 = r4.context
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.media.action.STILL_IMAGE_CAMERA_SECURE"
            r1.<init>(r2)
            java.lang.String r4 = com.android.systemui.camera.CameraIntents$Companion.getOverrideCameraPackage(r0, r4)
            if (r4 == 0) goto L2a
            r1.setPackage(r4)
        L2a:
            r4 = 8388608(0x800000, float:1.1754944E-38)
            android.content.Intent r4 = r1.addFlags(r4)
            return r4
        L31:
            android.content.Context r4 = r4.context
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.media.action.STILL_IMAGE_CAMERA"
            r1.<init>(r2)
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2131952438(0x7f130336, float:1.9541319E38)
            java.lang.String r2 = r2.getString(r3)
            r2.getClass()
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            if (r3 != 0) goto L68
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            r3 = 0
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfoAsUser(r2, r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            boolean r4 = r4.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            if (r4 == 0) goto L68
            goto L69
        L5c:
            r4 = move-exception
            java.lang.String r0 = "Missing cameraGesturePackage "
            java.lang.String r0 = r0.concat(r2)
            java.lang.String r2 = "CameraIntents"
            android.util.Log.w(r2, r0, r4)
        L68:
            r2 = 0
        L69:
            if (r2 == 0) goto L6e
            r1.setPackage(r2)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.camera.CameraGestureHelper.getStartCameraIntent():android.content.Intent");
    }

    public final void launchCamera(int i) {
        Intent startCameraIntent = getStartCameraIntent();
        startCameraIntent.putExtra("com.android.systemui.camera_launch_source", i);
        boolean z = this.activityIntentHelper.getTargetActivityInfo(startCameraIntent, this.selectedUserInteractor.getSelectedUserId(), false) == null;
        String action = startCameraIntent.getAction();
        if (!(action != null ? action.equals("android.media.action.STILL_IMAGE_CAMERA_SECURE") : false) || z) {
            this.activityStarter.startActivity(startCameraIntent, false);
        } else {
            Executor executor = this.uiExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$intent = startCameraIntent;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }
        KeyguardViewMediator.AnonymousClass5 anonymousClass5 = this.statusBarKeyguardViewManager.mViewMediatorCallback;
        anonymousClass5.getClass();
        Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#readyForKeyguardDone");
        KeyguardViewMediator keyguardViewMediator = anonymousClass5.this$0;
        int i2 = keyguardViewMediator.mKeyguardDonePendingForUser;
        if (i2 != -10000) {
            keyguardViewMediator.mKeyguardDonePendingForUser = -10000;
            KeyguardViewMediator.m2317$$Nest$mtryKeyguardDone(keyguardViewMediator, i2);
        }
        Trace.endSection();
    }
}
