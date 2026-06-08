package com.android.systemui.qs.tiles;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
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
public final class CaffeineTile extends QSTileImpl {
    public static final int[] DURATIONS = {300, 600, 1800, -1};
    public static final int INFINITE_DURATION_INDEX;
    public CountDownTimer mCountdownTimer;
    public int mDuration;
    public QSTileImpl.DrawableIconWithRes mIcon;
    public long mLastClickTime;
    public final Receiver mReceiver;
    public int mSecondsRemaining;
    public final PowerManager.WakeLock mWakeLock;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Receiver extends BroadcastReceiver {
        public Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                CaffeineTile.this.stopCountDown();
                if (CaffeineTile.this.mWakeLock.isHeld()) {
                    CaffeineTile.this.mWakeLock.release();
                }
                CaffeineTile.this.refreshState(null);
            }
        }
    }

    static {
        INFINITE_DURATION_INDEX = r0.length - 1;
    }

    public CaffeineTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIcon = null;
        this.mCountdownTimer = null;
        this.mLastClickTime = -1L;
        Receiver receiver = new Receiver();
        this.mReceiver = receiver;
        this.mWakeLock = ((PowerManager) this.mContext.getSystemService(PowerManager.class)).newWakeLock(26, "CaffeineTile");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.mContext.registerReceiver(receiver, intentFilter, null, this.mHandler);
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
        return this.mContext.getString(R.string.quick_settings_caffeine_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean zIsHeld = this.mWakeLock.isHeld();
        int[] iArr = DURATIONS;
        if (zIsHeld && this.mLastClickTime != -1 && SystemClock.elapsedRealtime() - this.mLastClickTime < 5000) {
            int i = this.mDuration + 1;
            this.mDuration = i;
            if (i >= 4) {
                this.mDuration = -1;
                stopCountDown();
                if (this.mWakeLock.isHeld()) {
                    this.mWakeLock.release();
                }
            } else {
                startCountDown(iArr[i]);
                if (!this.mWakeLock.isHeld()) {
                    this.mWakeLock.acquire();
                }
            }
        } else if (this.mWakeLock.isHeld()) {
            this.mWakeLock.release();
            stopCountDown();
        } else {
            this.mWakeLock.acquire();
            this.mDuration = 0;
            startCountDown(iArr[0]);
        }
        this.mLastClickTime = SystemClock.elapsedRealtime();
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        stopCountDown();
        Receiver receiver = this.mReceiver;
        CaffeineTile.this.mContext.unregisterReceiver(receiver);
        if (this.mWakeLock.isHeld()) {
            this.mWakeLock.release();
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
        boolean zIsHeld = this.mWakeLock.isHeld();
        int i = INFINITE_DURATION_INDEX;
        if (!zIsHeld) {
            this.mWakeLock.acquire();
        } else if (this.mDuration == i) {
            return;
        }
        this.mDuration = i;
        startCountDown(DURATIONS[i]);
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        booleanState.value = this.mWakeLock.isHeld();
        if (this.mIcon == null) {
            this.mIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_caffeine, this.mContext);
        }
        booleanState.icon = this.mIcon;
        booleanState.label = this.mContext.getString(R.string.quick_settings_caffeine_label);
        booleanState.hasLongClickEffect = false;
        if (!booleanState.value) {
            booleanState.secondaryLabel = null;
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_caffeine_off);
            booleanState.state = 1;
        } else {
            int i = this.mSecondsRemaining;
            booleanState.secondaryLabel = i == -1 ? "∞" : String.format("%02d:%02d", Integer.valueOf((i / 60) % 60), Integer.valueOf(this.mSecondsRemaining % 60));
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_caffeine_on);
            booleanState.state = 2;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    public final void startCountDown(long j) {
        stopCountDown();
        this.mSecondsRemaining = (int) j;
        if (j == -1) {
            return;
        }
        this.mCountdownTimer = new CountDownTimer(j * 1000) { // from class: com.android.systemui.qs.tiles.CaffeineTile.1
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                if (CaffeineTile.this.mWakeLock.isHeld()) {
                    CaffeineTile.this.mWakeLock.release();
                }
                CaffeineTile.this.refreshState(null);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
                CaffeineTile caffeineTile = CaffeineTile.this;
                caffeineTile.mSecondsRemaining = (int) (j2 / 1000);
                caffeineTile.refreshState(null);
            }
        }.start();
    }

    public final void stopCountDown() {
        CountDownTimer countDownTimer = this.mCountdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mCountdownTimer = null;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
    }
}
