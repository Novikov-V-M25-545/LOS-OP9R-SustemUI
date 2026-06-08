package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.safetycenter.SafetyCenterManager;
import android.text.TextUtils;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SensorPrivacyToggleTile extends QSTileImpl implements IndividualSensorPrivacyController.Callback {
    public boolean mIsSafetyCenterEnabled;
    public final KeyguardStateController mKeyguard;
    public final SafetyCenterManager mSafetyCenterManager;
    public final IndividualSensorPrivacyController mSensorPrivacyController;

    public SensorPrivacyToggleTile(Handler handler, Looper looper, SafetyCenterManager safetyCenterManager, MetricsLogger metricsLogger, ActivityStarter activityStarter, FalsingManager falsingManager, StatusBarStateController statusBarStateController, QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, QSLogger qSLogger, IndividualSensorPrivacyController individualSensorPrivacyController, KeyguardStateController keyguardStateController) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mSensorPrivacyController = individualSensorPrivacyController;
        this.mKeyguard = keyguardStateController;
        this.mSafetyCenterManager = safetyCenterManager;
        individualSensorPrivacyController.observe(this.mLifecycle, this);
    }

    public abstract int getIconRes(boolean z);

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return this.mIsSafetyCenterEnabled ? new Intent("android.settings.PRIVACY_CONTROLS") : new Intent("android.settings.PRIVACY_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    public abstract String getRestriction();

    public abstract int getSensorId();

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        int sensorId = getSensorId();
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController;
        boolean zIsSensorBlocked = individualSensorPrivacyControllerImpl.isSensorBlocked(sensorId);
        if (individualSensorPrivacyControllerImpl.mSensorPrivacyManager.requiresAuthentication()) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                SensorPrivacyToggleTile$$ExternalSyntheticLambda0 sensorPrivacyToggleTile$$ExternalSyntheticLambda0 = new SensorPrivacyToggleTile$$ExternalSyntheticLambda0();
                sensorPrivacyToggleTile$$ExternalSyntheticLambda0.f$0 = this;
                sensorPrivacyToggleTile$$ExternalSyntheticLambda0.f$1 = zIsSensorBlocked;
                VarHandle.storeStoreFence();
                this.mActivityStarter.postQSRunnableDismissingKeyguard(sensorPrivacyToggleTile$$ExternalSyntheticLambda0);
                return;
            }
        }
        individualSensorPrivacyControllerImpl.setSensorBlocked(1, getSensorId(), !zIsSensorBlocked);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        this.mIsSafetyCenterEnabled = this.mSafetyCenterManager.isSafetyCenterEnabled();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        boolean zIsSensorBlocked = obj == null ? ((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).isSensorBlocked(getSensorId()) : ((Boolean) obj).booleanValue();
        checkIfRestrictionEnforcedByAdminOnly(booleanState, getRestriction());
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(getIconRes(zIsSensorBlocked), this.mContext);
        booleanState.state = zIsSensorBlocked ? 1 : 2;
        booleanState.value = !zIsSensorBlocked;
        booleanState.label = getTileLabel();
        if (zIsSensorBlocked) {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_camera_mic_blocked);
        } else {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_camera_mic_available);
        }
        booleanState.contentDescription = TextUtils.concat(booleanState.label, ", ", booleanState.secondaryLabel);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        if (i == getSensorId()) {
            refreshState(Boolean.valueOf(z));
        }
    }
}
