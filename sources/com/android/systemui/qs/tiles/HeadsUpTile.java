package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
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
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingObserver;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpTile extends QSTileImpl {
    public static final Intent NOTIFICATION_SETTINGS = new Intent("android.settings.NOTIFICATION_SETTINGS");
    public QSTileImpl.DrawableIconWithRes mIcon;
    public final AnonymousClass1 mSetting;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.qs.tiles.HeadsUpTile$1] */
    public HeadsUpTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, GlobalSettings globalSettings, UserTracker userTracker) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIcon = null;
        this.mSetting = new SettingObserver(globalSettings, this.mHandler, ((UserTrackerImpl) userTracker).getUserId()) { // from class: com.android.systemui.qs.tiles.HeadsUpTile.1
            @Override // com.android.systemui.util.settings.SettingObserver
            public final void handleValueChanged(int i, boolean z) {
                HeadsUpTile.this.handleRefreshState(Integer.valueOf(i));
            }
        };
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return NOTIFICATION_SETTINGS;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_heads_up_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        Settings.Global.putInt(this.mContext.getContentResolver(), "heads_up_notifications_enabled", !((QSTile.BooleanState) this.mState).value ? 1 : 0);
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        int iIntValue;
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
        } else {
            AnonymousClass1 anonymousClass1 = this.mSetting;
            iIntValue = anonymousClass1.mListening ? anonymousClass1.mObservedValue : anonymousClass1.mSettingsProxy.getInt(anonymousClass1.mDefaultValue, anonymousClass1.mSettingName);
        }
        boolean z = iIntValue != 0;
        booleanState.value = z;
        booleanState.label = this.mContext.getString(R.string.quick_settings_heads_up_label);
        if (this.mIcon == null) {
            this.mIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_heads_up, this.mContext);
        }
        booleanState.icon = this.mIcon;
        if (z) {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_heads_up_on);
            booleanState.state = 2;
        } else {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_heads_up_off);
            booleanState.state = 1;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
    }
}
