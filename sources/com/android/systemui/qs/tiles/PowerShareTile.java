package com.android.systemui.qs.tiles;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.Looper;
import android.os.ServiceManager;
import android.util.Log;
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
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.wm.shell.R;
import vendor.lineage.powershare.IPowerShare;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PowerShareTile extends QSTileImpl implements BatteryController.BatteryStateChangeCallback {
    public final BatteryController mBatteryController;
    public QSTileImpl.DrawableIconWithRes mIcon;
    public final Notification mNotification;
    public final NotificationManager mNotificationManager;
    public final IPowerShare mPowerShare;

    public PowerShareTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BatteryController batteryController) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        IPowerShare iPowerShareAsInterface = null;
        this.mIcon = null;
        synchronized (this) {
            try {
                iPowerShareAsInterface = IPowerShare.Stub.asInterface(ServiceManager.getService(IPowerShare.DESCRIPTOR + "/default"));
            } catch (Exception e) {
                Log.e(this.TAG, "Failed to get PowerShare service", e);
            }
        }
        this.mPowerShare = iPowerShareAsInterface;
        if (iPowerShareAsInterface == null) {
            return;
        }
        this.mBatteryController = batteryController;
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(NotificationManager.class);
        this.mNotificationManager = notificationManager;
        notificationManager.createNotificationChannel(new NotificationChannel("powershare", this.mContext.getString(R.string.quick_settings_powershare_label), 3));
        Notification.Builder builder = new Notification.Builder(this.mContext, "powershare");
        builder.setContentTitle(this.mContext.getString(R.string.quick_settings_powershare_enabled_label));
        builder.setSmallIcon(R.drawable.ic_qs_powershare);
        builder.setOnlyAlertOnce(true);
        Notification notificationBuild = builder.build();
        this.mNotification = notificationBuild;
        notificationBuild.flags |= 34;
        notificationBuild.visibility = 1;
        ((BatteryControllerImpl) batteryController).addCallback(this);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return -2147483600;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        int minBattery;
        if (((BatteryControllerImpl) this.mBatteryController).mPowerSave) {
            return this.mContext.getString(R.string.quick_settings_powershare_off_powersave_label);
        }
        int intProperty = ((BatteryManager) this.mContext.getSystemService(BatteryManager.class)).getIntProperty(4);
        try {
            minBattery = ((IPowerShare.Stub.Proxy) this.mPowerShare).getMinBattery();
        } catch (Exception e) {
            e.printStackTrace();
            minBattery = 0;
        }
        return intProperty < minBattery ? this.mContext.getString(R.string.quick_settings_powershare_off_low_battery_label) : this.mContext.getString(R.string.quick_settings_powershare_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        try {
            ((IPowerShare.Stub.Proxy) this.mPowerShare).setEnabled(!((IPowerShare.Stub.Proxy) r2).isEnabled());
            refreshState();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        int minBattery;
        IPowerShare iPowerShare = this.mPowerShare;
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        if (isAvailable()) {
            if (this.mIcon == null) {
                this.mIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_powershare, this.mContext);
            }
            booleanState.icon = this.mIcon;
            booleanState.hasLongClickEffect = false;
            try {
                booleanState.value = ((IPowerShare.Stub.Proxy) iPowerShare).isEnabled();
            } catch (Exception e) {
                booleanState.value = false;
                e.printStackTrace();
            }
            booleanState.label = this.mContext.getString(R.string.quick_settings_powershare_label);
            if (!((BatteryControllerImpl) this.mBatteryController).mPowerSave) {
                int intProperty = ((BatteryManager) this.mContext.getSystemService(BatteryManager.class)).getIntProperty(4);
                try {
                    minBattery = ((IPowerShare.Stub.Proxy) iPowerShare).getMinBattery();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    minBattery = 0;
                }
                if (intProperty >= minBattery) {
                    if (booleanState.value) {
                        booleanState.state = 2;
                        return;
                    } else {
                        booleanState.state = 1;
                        return;
                    }
                }
            }
            booleanState.state = 0;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        try {
            ((IPowerShare.Stub.Proxy) this.mPowerShare).isEnabled();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.handlesLongClick = false;
        return booleanState;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0038 -> B:21:0x003b). Please report as a decompilation issue!!! */
    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void refreshState() {
        if (isAvailable()) {
            boolean z = ((BatteryControllerImpl) this.mBatteryController).mPowerSave;
            IPowerShare iPowerShare = this.mPowerShare;
            if (z) {
                try {
                    ((IPowerShare.Stub.Proxy) iPowerShare).setEnabled(false);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            try {
                if (((IPowerShare.Stub.Proxy) iPowerShare).isEnabled()) {
                    this.mNotificationManager.notify(273298, this.mNotification);
                } else {
                    this.mNotificationManager.cancel(273298);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
    }
}
