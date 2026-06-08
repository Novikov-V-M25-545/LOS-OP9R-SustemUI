package com.android.systemui.qs.tiles;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.sysprop.TelephonyProperties;
import android.widget.Switch;
import androidx.lifecycle.LifecycleKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.satellite.SatelliteDialogUtils;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingObserver;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AirplaneModeTile extends QSTileImpl {
    public final BroadcastDispatcher mBroadcastDispatcher;
    Job mClickJob;
    public final Lazy mLazyConnectivityManager;
    public boolean mListening;
    public final AnonymousClass2 mReceiver;
    public final AnonymousClass1 mSetting;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.qs.tiles.AirplaneModeTile$2] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.qs.tiles.AirplaneModeTile$1] */
    public AirplaneModeTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BroadcastDispatcher broadcastDispatcher, Lazy lazy, GlobalSettings globalSettings) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.qs.tiles.AirplaneModeTile.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if ("android.intent.action.AIRPLANE_MODE".equals(intent.getAction())) {
                    AirplaneModeTile.this.refreshState(null);
                }
            }
        };
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mLazyConnectivityManager = lazy;
        this.mSetting = new SettingObserver(globalSettings, this.mHandler) { // from class: com.android.systemui.qs.tiles.AirplaneModeTile.1
            @Override // com.android.systemui.util.settings.SettingObserver
            public final void handleValueChanged(int i, boolean z) {
                AirplaneModeTile.this.handleRefreshState(Integer.valueOf(i));
            }
        };
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 112;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.airplane_mode);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        MetricsLogger.action(this.mContext, 112, !z);
        if (!z && ((Boolean) TelephonyProperties.in_ecm_mode().orElse(Boolean.FALSE)).booleanValue()) {
            this.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.telephony.action.SHOW_NOTICE_ECM_BLOCK_OTHERS"), 0);
            return;
        }
        Job job = this.mClickJob;
        if (job == null || job.isCompleted()) {
            Context context = this.mContext;
            AirplaneModeTile$$ExternalSyntheticLambda0 airplaneModeTile$$ExternalSyntheticLambda0 = new AirplaneModeTile$$ExternalSyntheticLambda0();
            airplaneModeTile$$ExternalSyntheticLambda0.f$0 = this;
            airplaneModeTile$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            this.mClickJob = SatelliteDialogUtils.mayStartSatelliteWarningDialog(context, LifecycleKt.getCoroutineScope(getLifecycle()), 2, airplaneModeTile$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        AnonymousClass2 anonymousClass2 = this.mReceiver;
        BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
        if (z) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            broadcastDispatcher.registerReceiver(anonymousClass2, intentFilter);
        } else {
            broadcastDispatcher.unregisterReceiver(anonymousClass2);
        }
        setListening(z);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        int iIntValue;
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        checkIfRestrictionEnforcedByAdminOnly(booleanState, "no_airplane_mode");
        if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
        } else {
            AnonymousClass1 anonymousClass1 = this.mSetting;
            iIntValue = anonymousClass1.mListening ? anonymousClass1.mObservedValue : anonymousClass1.mSettingsProxy.getInt(anonymousClass1.mDefaultValue, anonymousClass1.mSettingName);
        }
        boolean z = iIntValue != 0;
        booleanState.value = z;
        booleanState.label = this.mContext.getString(R.string.airplane_mode);
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.qs_airplane_icon_on : R.drawable.qs_airplane_icon_off, this.mContext);
        booleanState.state = z ? 2 : 1;
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }
}
