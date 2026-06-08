package com.android.systemui.qs.tiles;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.TetheringManager;
import android.os.Handler;
import android.os.Looper;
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
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UsbTetherTile extends QSTileImpl {
    public static final Intent TETHER_SETTINGS = new Intent().setComponent(new ComponentName("com.android.settings", "com.android.settings.TetherSettings"));
    public QSTileImpl.DrawableIconWithRes mIcon;
    public boolean mListening;
    public final AnonymousClass1 mReceiver;
    public final TetheringManager mTetheringManager;
    public boolean mUsbConnected;
    public boolean mUsbTetherEnabled;

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.qs.tiles.UsbTetherTile$1] */
    public UsbTetherTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIcon = null;
        this.mUsbConnected = false;
        this.mUsbTetherEnabled = false;
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.qs.tiles.UsbTetherTile.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                UsbTetherTile.this.mUsbConnected = intent.getBooleanExtra("connected", false);
                UsbTetherTile usbTetherTile = UsbTetherTile.this;
                if (usbTetherTile.mUsbConnected && usbTetherTile.mTetheringManager.isTetheringSupported()) {
                    UsbTetherTile.this.mUsbTetherEnabled = intent.getBooleanExtra("rndis", false) || intent.getBooleanExtra("ncm", false);
                } else {
                    UsbTetherTile.this.mUsbTetherEnabled = false;
                }
                UsbTetherTile.this.refreshState(null);
            }
        };
        this.mTetheringManager = (TetheringManager) this.mContext.getSystemService(TetheringManager.class);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent(TETHER_SETTINGS);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_usb_tether_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        if (this.mUsbConnected) {
            this.mTetheringManager.setUsbTethering(!this.mUsbTetherEnabled);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        AnonymousClass1 anonymousClass1 = this.mReceiver;
        if (!z) {
            this.mContext.unregisterReceiver(anonymousClass1);
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_STATE");
        this.mContext.registerReceiver(anonymousClass1, intentFilter);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        booleanState.value = this.mUsbTetherEnabled;
        booleanState.label = this.mContext.getString(R.string.quick_settings_usb_tether_label);
        if (this.mIcon == null) {
            this.mIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_usb_tether, this.mContext);
        }
        booleanState.icon = this.mIcon;
        booleanState.state = !this.mUsbConnected ? 0 : this.mUsbTetherEnabled ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }
}
