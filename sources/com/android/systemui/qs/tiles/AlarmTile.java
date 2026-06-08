package com.android.systemui.qs.tiles;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.ActivityTransitionAnimator;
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
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AlarmTile extends QSTileImpl {
    public final AlarmTile$callback$1 callback;
    public final Intent defaultIntent;
    public QSTileImpl.DrawableIconWithRes icon;
    public AlarmManager.AlarmClockInfo lastAlarmInfo;
    public final UserTracker userTracker;

    public AlarmTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, UserTracker userTracker, NextAlarmControllerImpl nextAlarmControllerImpl) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.userTracker = userTracker;
        this.defaultIntent = new Intent("android.intent.action.SHOW_ALARMS");
        AlarmTile$callback$1 alarmTile$callback$1 = new AlarmTile$callback$1();
        alarmTile$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = alarmTile$callback$1;
        nextAlarmControllerImpl.getClass();
        nextAlarmControllerImpl.observe(this.mLifecycle, alarmTile$callback$1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.status_bar_alarm);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        ActivityTransitionAnimator.Controller controllerActivityTransitionController = expandable != null ? expandable.activityTransitionController(32, null, null, true) : null;
        AlarmManager.AlarmClockInfo alarmClockInfo = this.lastAlarmInfo;
        PendingIntent showIntent = alarmClockInfo != null ? alarmClockInfo.getShowIntent() : null;
        ActivityStarter activityStarter = this.mActivityStarter;
        if (showIntent != null) {
            activityStarter.postStartActivityDismissingKeyguard(showIntent, controllerActivityTransitionController);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(this.defaultIntent, 0, controllerActivityTransitionController);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        if (this.icon == null) {
            this.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_alarm, this.mContext);
        }
        state.icon = this.icon;
        state.label = getTileLabel();
        AlarmManager.AlarmClockInfo alarmClockInfo = this.lastAlarmInfo;
        if (alarmClockInfo != null) {
            state.secondaryLabel = DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), DateFormat.is24HourFormat(this.mContext, ((UserTrackerImpl) this.userTracker).getUserId()) ? "EHm" : "Ehma"), alarmClockInfo.getTriggerTime()).toString();
            state.state = 2;
        } else {
            state.secondaryLabel = this.mContext.getString(R.string.qs_alarm_tile_no_alarm);
            state.state = 1;
        }
        state.contentDescription = TextUtils.concat(state.label, ", ", state.secondaryLabel);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.handlesLongClick = false;
        state.expandedAccessibilityClassName = Button.class.getName();
        return state;
    }

    public static /* synthetic */ void getDefaultIntent$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
