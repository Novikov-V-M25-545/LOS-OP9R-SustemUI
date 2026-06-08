package com.android.systemui.sensorprivacy;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.SensorPrivacyManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReference;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SensorUseStartedActivity extends Activity implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Handler bgHandler;
    public final KeyguardDismissUtil keyguardDismissUtil;
    public final KeyguardStateController keyguardStateController;
    public SensorUseDialog mDialog;
    public final IndividualSensorPrivacyController sensorPrivacyController;
    public IndividualSensorPrivacyController.Callback sensorPrivacyListener;
    public String sensorUsePackageName;
    public boolean unsuppressImmediately;
    public int sensor = -1;
    public final FunctionReference mBackCallback = new SensorUseStartedActivity$mBackCallback$1(0, this, SensorUseStartedActivity.class, "onBackInvoked", "onBackInvoked()V", 0);

    /* JADX INFO: renamed from: com.android.systemui.sensorprivacy.SensorUseStartedActivity$onClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ SensorUseStartedActivity this$0;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            SensorUseStartedActivity sensorUseStartedActivity = this.this$0;
            Handler handler = sensorUseStartedActivity.bgHandler;
            RunnableC07631 runnableC07631 = new RunnableC07631(1);
            runnableC07631.this$0 = sensorUseStartedActivity;
            VarHandle.storeStoreFence();
            handler.postDelayed(runnableC07631, 200L);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.sensorprivacy.SensorUseStartedActivity$onStop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07631 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SensorUseStartedActivity this$0;

        public /* synthetic */ RunnableC07631(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    SensorUseStartedActivity sensorUseStartedActivity = this.this$0;
                    int i = SensorUseStartedActivity.$r8$clinit;
                    sensorUseStartedActivity.setSuppressed(false);
                    break;
                default:
                    SensorUseStartedActivity sensorUseStartedActivity2 = this.this$0;
                    int i2 = SensorUseStartedActivity.$r8$clinit;
                    sensorUseStartedActivity2.disableSensorPrivacy();
                    String str = this.this$0.sensorUsePackageName;
                    if (str == null) {
                        str = null;
                    }
                    FrameworkStatsLog.write(382, 1, str);
                    break;
            }
        }
    }

    public SensorUseStartedActivity(IndividualSensorPrivacyController individualSensorPrivacyController, KeyguardStateController keyguardStateController, KeyguardDismissUtil keyguardDismissUtil, Handler handler) {
        this.sensorPrivacyController = individualSensorPrivacyController;
        this.keyguardStateController = keyguardStateController;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.bgHandler = handler;
    }

    public final void disableSensorPrivacy() {
        int i = this.sensor;
        if (i == Integer.MAX_VALUE) {
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).setSensorBlocked(3, 1, false);
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).setSensorBlocked(3, 2, false);
        } else {
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).setSensorBlocked(3, i, false);
        }
        this.unsuppressImmediately = true;
        setResult(-1);
    }

    public final boolean isCameraBlocked(String str) {
        return getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).mSensorPrivacyManager.isCameraPrivacyEnabled(str) : ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).isSensorBlocked(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.content.DialogInterface r5, int r6) {
        /*
            r4 = this;
            r5 = -2
            r0 = 0
            r1 = 382(0x17e, float:5.35E-43)
            r2 = 0
            if (r6 == r5) goto L41
            r5 = -1
            if (r6 == r5) goto Lb
            goto L4d
        Lb:
            com.android.systemui.statusbar.policy.IndividualSensorPrivacyController r5 = r4.sensorPrivacyController
            com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl r5 = (com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl) r5
            android.hardware.SensorPrivacyManager r5 = r5.mSensorPrivacyManager
            boolean r5 = r5.requiresAuthentication()
            r6 = 1
            if (r5 == 0) goto L34
            com.android.systemui.statusbar.policy.KeyguardStateController r5 = r4.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r5 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r5
            boolean r3 = r5.mSecure
            if (r3 == 0) goto L34
            boolean r5 = r5.mShowing
            if (r5 == 0) goto L34
            com.android.systemui.statusbar.phone.KeyguardDismissUtil r5 = r4.keyguardDismissUtil
            com.android.systemui.sensorprivacy.SensorUseStartedActivity$onClick$1 r0 = new com.android.systemui.sensorprivacy.SensorUseStartedActivity$onClick$1
            r0.<init>()
            r0.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.executeWhenUnlocked(r0, r2, r6)
            goto L4d
        L34:
            r4.disableSensorPrivacy()
            java.lang.String r5 = r4.sensorUsePackageName
            if (r5 != 0) goto L3c
            goto L3d
        L3c:
            r0 = r5
        L3d:
            com.android.internal.util.FrameworkStatsLog.write(r1, r6, r0)
            goto L4d
        L41:
            r4.unsuppressImmediately = r2
            java.lang.String r5 = r4.sensorUsePackageName
            if (r5 != 0) goto L48
            goto L49
        L48:
            r0 = r5
        L49:
            r5 = 2
            com.android.internal.util.FrameworkStatsLog.write(r1, r5, r0)
        L4d:
            r4.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.sensorprivacy.SensorUseStartedActivity.onClick(android.content.DialogInterface, int):void");
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setShowWhenLocked(true);
        setFinishOnTouchOutside(false);
        setResult(0);
        String stringExtra = getIntent().getStringExtra("android.intent.extra.PACKAGE_NAME");
        if (stringExtra == null) {
            return;
        }
        this.sensorUsePackageName = stringExtra;
        if (getIntent().getBooleanExtra(SensorPrivacyManager.EXTRA_ALL_SENSORS, false)) {
            this.sensor = Integer.MAX_VALUE;
            SensorUseStartedActivity$onCreate$callback$1 sensorUseStartedActivity$onCreate$callback$1 = new SensorUseStartedActivity$onCreate$callback$1(0);
            sensorUseStartedActivity$onCreate$callback$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.sensorPrivacyListener = sensorUseStartedActivity$onCreate$callback$1;
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).addCallback(sensorUseStartedActivity$onCreate$callback$1);
            if (!((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).isSensorBlocked(1)) {
                String str = this.sensorUsePackageName;
                if (str == null) {
                    str = null;
                }
                if (!isCameraBlocked(str)) {
                    finish();
                    return;
                }
            }
        } else {
            int intExtra = getIntent().getIntExtra(SensorPrivacyManager.EXTRA_SENSOR, -1);
            if (intExtra == -1) {
                finish();
                return;
            }
            this.sensor = intExtra;
            SensorUseStartedActivity$onCreate$callback$1 sensorUseStartedActivity$onCreate$callback$12 = new SensorUseStartedActivity$onCreate$callback$1(1);
            sensorUseStartedActivity$onCreate$callback$12.this$0 = this;
            VarHandle.storeStoreFence();
            this.sensorPrivacyListener = sensorUseStartedActivity$onCreate$callback$12;
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).addCallback(sensorUseStartedActivity$onCreate$callback$12);
            if (this.sensor == 2) {
                String str2 = this.sensorUsePackageName;
                if (str2 == null) {
                    str2 = null;
                }
                if (!isCameraBlocked(str2)) {
                    finish();
                    return;
                }
            }
            if (this.sensor == 1 && !((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).isSensorBlocked(1)) {
                finish();
                return;
            }
        }
        int i = this.sensor;
        SensorUseDialog sensorUseDialog = new SensorUseDialog(this);
        sensorUseDialog.clickListener = this;
        sensorUseDialog.dismissListener = this;
        Window window = sensorUseDialog.getWindow();
        window.getClass();
        window.addFlags(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        Window window2 = sensorUseDialog.getWindow();
        window2.getClass();
        window2.addSystemFlags(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.sensor_use_started_title, (ViewGroup) null);
        viewInflate.requireViewById(R.id.sensor_use_started_title_message).setText(i != 1 ? i != 2 ? i != Integer.MAX_VALUE ? 0 : R.string.sensor_privacy_start_use_mic_camera_dialog_title : R.string.sensor_privacy_start_use_camera_dialog_title : R.string.sensor_privacy_start_use_mic_dialog_title);
        ((ImageView) viewInflate.requireViewById(R.id.sensor_use_microphone_icon)).setVisibility((i == 1 || i == Integer.MAX_VALUE) ? 0 : 8);
        ((ImageView) viewInflate.requireViewById(R.id.sensor_use_camera_icon)).setVisibility((i == 2 || i == Integer.MAX_VALUE) ? 0 : 8);
        sensorUseDialog.setCustomTitle(viewInflate);
        sensorUseDialog.setMessage(Html.fromHtml(getString(i != 1 ? i != 2 ? i != Integer.MAX_VALUE ? 0 : R.string.sensor_privacy_start_use_mic_camera_dialog_content : R.string.sensor_privacy_start_use_camera_dialog_content : R.string.sensor_privacy_start_use_mic_dialog_content), 0));
        sensorUseDialog.setButton(-1, getString(android.R.string.shutdown_confirm_question), this);
        sensorUseDialog.setButton(-2, getString(android.R.string.cancel), this);
        sensorUseDialog.setOnDismissListener(this);
        sensorUseDialog.setCancelable(false);
        VarHandle.storeStoreFence();
        this.mDialog = sensorUseDialog;
        sensorUseDialog.show();
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new SensorUseStartedActivity$sam$android_window_OnBackInvokedCallback$0((Function0) this.mBackCallback));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        SensorUseDialog sensorUseDialog = this.mDialog;
        if (sensorUseDialog != null) {
            sensorUseDialog.dismiss();
        }
        IndividualSensorPrivacyController.Callback callback = this.sensorPrivacyListener;
        if (callback != null) {
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).removeCallback(callback);
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(new SensorUseStartedActivity$sam$android_window_OnBackInvokedCallback$0((Function0) this.mBackCallback));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (isChangingConfigurations()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        setIntent(intent);
        recreate();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        setSuppressed(true);
        this.unsuppressImmediately = false;
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        int i = 0;
        if (this.unsuppressImmediately) {
            setSuppressed(false);
            return;
        }
        Handler handler = this.bgHandler;
        RunnableC07631 runnableC07631 = new RunnableC07631(i);
        runnableC07631.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(runnableC07631, 2000L);
    }

    public final void setSuppressed(boolean z) {
        int i = this.sensor;
        if (i != Integer.MAX_VALUE) {
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController;
            individualSensorPrivacyControllerImpl.mSensorPrivacyManager.suppressSensorPrivacyReminders(i, z, ((UserTrackerImpl) individualSensorPrivacyControllerImpl.mUserTracker).getUserId());
        } else {
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl2 = (IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController;
            individualSensorPrivacyControllerImpl2.mSensorPrivacyManager.suppressSensorPrivacyReminders(1, z, ((UserTrackerImpl) individualSensorPrivacyControllerImpl2.mUserTracker).getUserId());
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl3 = (IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController;
            individualSensorPrivacyControllerImpl3.mSensorPrivacyManager.suppressSensorPrivacyReminders(2, z, ((UserTrackerImpl) individualSensorPrivacyControllerImpl3.mUserTracker).getUserId());
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
    }
}
