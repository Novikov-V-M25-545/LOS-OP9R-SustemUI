package com.android.systemui.qs.tiles;

import android.R;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.SensorPrivacyManager;
import android.os.Handler;
import android.os.Looper;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.view.RotationPolicy;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.statusbar.policy.RotationLockControllerImpl;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RotationLockTile extends QSTileImpl implements BatteryController.BatteryStateChangeCallback {
    public final boolean mAdvancedRotationSettingsEnabled;
    public final boolean mAllowRotationResolver;
    public final BatteryController mBatteryController;
    public final AnonymousClass2 mCallback;
    public final RotationLockController mController;
    public final SensorPrivacyManager mPrivacyManager;
    public final RotationLockTile$$ExternalSyntheticLambda0 mSensorPrivacyChangedListener;
    public final AnonymousClass1 mSetting;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.RotationLockTile$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements RotationLockController.RotationLockControllerCallback {
        public /* synthetic */ RotationLockTile this$0;

        @Override // com.android.systemui.statusbar.policy.RotationLockController.RotationLockControllerCallback
        public final void onRotationLockStateChanged(boolean z) {
            this.this$0.refreshState(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.systemui.qs.tiles.RotationLockTile$1] */
    public RotationLockTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, RotationLockController rotationLockController, SensorPrivacyManager sensorPrivacyManager, BatteryController batteryController, SecureSettings secureSettings) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_search_api_holo_dark, this.mContext);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass2;
        RotationLockTile$$ExternalSyntheticLambda0 rotationLockTile$$ExternalSyntheticLambda0 = new RotationLockTile$$ExternalSyntheticLambda0();
        rotationLockTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSensorPrivacyChangedListener = rotationLockTile$$ExternalSyntheticLambda0;
        this.mController = rotationLockController;
        rotationLockController.getClass();
        rotationLockController.observe(this.mLifecycle, anonymousClass2);
        this.mPrivacyManager = sensorPrivacyManager;
        this.mBatteryController = batteryController;
        this.mSetting = new UserSettingObserver(secureSettings, this.mHandler, qSHostAdapter.getUserContext().getUserId()) { // from class: com.android.systemui.qs.tiles.RotationLockTile.1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i) {
                RotationLockTile.this.handleRefreshState(null);
            }
        };
        batteryController.observe(this.mLifecycle, this);
        this.mAllowRotationResolver = this.mContext.getResources().getBoolean(R.bool.config_allowTheaterModeWakeFromCameraLens);
        this.mAdvancedRotationSettingsEnabled = this.mContext.getResources().getBoolean(1057161227);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return this.mAdvancedRotationSettingsEnabled ? new Intent("org.lineageos.lineageparts.DISPLAY_ROTATION") : new Intent("android.settings.AUTO_ROTATE_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 123;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return ((QSTile.BooleanState) this.mState).label;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        ((RotationLockControllerImpl) this.mController).mRotationPolicy.setRotationLock("RotationLockTile#handleClick", z);
        refreshState(Boolean.valueOf(!z));
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        setListening(false);
        this.mPrivacyManager.removeSensorPrivacyListener(2, this.mSensorPrivacyChangedListener);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        this.mPrivacyManager.addSensorPrivacyListener(2, this.mSensorPrivacyChangedListener);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        setListening(z);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        PackageManager packageManager;
        String rotationResolverPackageName;
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        RotationLockControllerImpl rotationLockControllerImpl = (RotationLockControllerImpl) this.mController;
        boolean zIsRotationLocked = RotationPolicy.isRotationLocked(rotationLockControllerImpl.mRotationPolicy.context);
        boolean z = ((BatteryControllerImpl) this.mBatteryController).mPowerSave;
        boolean zIsSensorPrivacyEnabled = this.mPrivacyManager.isSensorPrivacyEnabled(2);
        boolean z2 = false;
        if (this.mAllowRotationResolver && !z && !zIsSensorPrivacyEnabled && (rotationResolverPackageName = (packageManager = this.mContext.getPackageManager()).getRotationResolverPackageName()) != null && packageManager.checkPermission("android.permission.CAMERA", rotationResolverPackageName) == 0 && rotationLockControllerImpl.mCameraRotationSettingProvider.secureSettings.getInt(0, "camera_autorotate") == 1) {
            z2 = true;
        }
        booleanState.value = !zIsRotationLocked;
        booleanState.label = this.mContext.getString(com.android.wm.shell.R.string.quick_settings_rotation_unlocked_label);
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(com.android.wm.shell.R.drawable.qs_auto_rotate_icon_off, this.mContext);
        booleanState.contentDescription = this.mContext.getString(com.android.wm.shell.R.string.accessibility_quick_settings_rotation);
        if (zIsRotationLocked) {
            booleanState.secondaryLabel = "";
        } else {
            booleanState.secondaryLabel = z2 ? this.mContext.getResources().getString(com.android.wm.shell.R.string.rotation_lock_camera_rotation_on) : "";
            booleanState.icon = QSTileImpl.maybeLoadResourceIcon(com.android.wm.shell.R.drawable.qs_auto_rotate_icon_on, this.mContext);
        }
        booleanState.stateDescription = booleanState.secondaryLabel;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.state = booleanState.value ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        setUserId(i);
        handleRefreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onPowerSaveChanged(boolean z) {
        refreshState(null);
    }
}
