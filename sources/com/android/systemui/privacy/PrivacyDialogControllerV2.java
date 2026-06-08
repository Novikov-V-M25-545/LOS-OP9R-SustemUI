package com.android.systemui.privacy;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.permission.PermissionManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogControllerV2 {
    public final ActivityStarter activityStarter;
    public final AppOpsController appOpsController;
    public final Executor backgroundExecutor;
    public PrivacyDialogV2 dialog;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final KeyguardStateController keyguardStateController;
    public final LocationManager locationManager;
    public final PrivacyDialogControllerV2$onDialogDismissed$1 onDialogDismissed;
    public final PackageManager packageManager;
    public final PermissionManager permissionManager;
    public final PrivacyItemController privacyItemController;
    public final PrivacyLogger privacyLogger;
    public final UiEventLogger uiEventLogger;
    public final Executor uiExecutor;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.privacy.PrivacyDialogControllerV2$startActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ActivityStarter.Callback {
        public /* synthetic */ PrivacyDialogControllerV2 this$0;

        @Override // com.android.systemui.plugins.ActivityStarter.Callback
        public final void onActivityStarted(int i) {
            PrivacyDialogControllerV2 privacyDialogControllerV2 = this.this$0;
            if (ActivityManager.isStartResultSuccessful(i)) {
                PrivacyDialogV2 privacyDialogV2 = privacyDialogControllerV2.dialog;
                if (privacyDialogV2 != null) {
                    privacyDialogV2.dismiss();
                    return;
                }
                return;
            }
            PrivacyDialogV2 privacyDialogV22 = privacyDialogControllerV2.dialog;
            if (privacyDialogV22 != null) {
                privacyDialogV22.show();
            }
        }
    }

    public PrivacyDialogControllerV2(PermissionManager permissionManager, PackageManager packageManager, LocationManager locationManager, PrivacyItemController privacyItemController, UserTracker userTracker, ActivityStarter activityStarter, Executor executor, Executor executor2, PrivacyLogger privacyLogger, KeyguardStateController keyguardStateController, AppOpsController appOpsController, UiEventLogger uiEventLogger, DialogTransitionAnimator dialogTransitionAnimator) {
        this.permissionManager = permissionManager;
        this.packageManager = packageManager;
        this.locationManager = locationManager;
        this.privacyItemController = privacyItemController;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.backgroundExecutor = executor;
        this.uiExecutor = executor2;
        this.privacyLogger = privacyLogger;
        this.keyguardStateController = keyguardStateController;
        this.appOpsController = appOpsController;
        this.uiEventLogger = uiEventLogger;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        PrivacyDialogControllerV2$onDialogDismissed$1 privacyDialogControllerV2$onDialogDismissed$1 = new PrivacyDialogControllerV2$onDialogDismissed$1();
        privacyDialogControllerV2$onDialogDismissed$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onDialogDismissed = privacyDialogControllerV2$onDialogDismissed$1;
    }

    public final void startActivity(Intent intent) {
        PrivacyDialogV2 privacyDialogV2;
        if (!this.keyguardStateController.isUnlocked() && (privacyDialogV2 = this.dialog) != null) {
            privacyDialogV2.hide();
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.activityStarter.startActivity(intent, true, (ActivityStarter.Callback) anonymousClass1);
    }
}
