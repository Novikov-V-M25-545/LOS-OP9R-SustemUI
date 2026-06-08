package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordTile extends QSTileImpl implements ScreenRecordUxController.StateChangeCallback {
    public final ScreenRecordUxController mController;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final KeyguardDismissUtil mKeyguardDismissUtil;
    public final KeyguardStateController mKeyguardStateController;
    public final MediaProjectionMetricsLogger mMediaProjectionMetricsLogger;
    public long mMillisUntilFinished;
    public final PanelInteractor mPanelInteractor;
    public final UserContextProvider mUserContextProvider;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback implements ScreenRecordUxController.StateChangeCallback {
        public /* synthetic */ ScreenRecordTile this$0;

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onCountdown(long j) {
            ScreenRecordTile screenRecordTile = this.this$0;
            screenRecordTile.mMillisUntilFinished = j;
            screenRecordTile.refreshState(null);
        }

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onCountdownEnd() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onRecordingEnd() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
        public final void onRecordingStart() {
            this.this$0.refreshState(null);
        }
    }

    public ScreenRecordTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ScreenRecordUxController screenRecordUxController, KeyguardDismissUtil keyguardDismissUtil, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureUiInteractor screenCaptureUiInteractor, UserContextProvider userContextProvider) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        Callback callback = new Callback();
        callback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMillisUntilFinished = 0L;
        this.mController = screenRecordUxController;
        screenRecordUxController.getClass();
        screenRecordUxController.observe(this.mLifecycle, callback);
        this.mKeyguardDismissUtil = keyguardDismissUtil;
        this.mKeyguardStateController = keyguardStateController;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mPanelInteractor = panelInteractor;
        this.mMediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.mUserContextProvider = userContextProvider;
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
        return this.mContext.getString(R.string.quick_settings_screen_record_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        ScreenRecordTile$$ExternalSyntheticLambda0 screenRecordTile$$ExternalSyntheticLambda0 = new ScreenRecordTile$$ExternalSyntheticLambda0();
        screenRecordTile$$ExternalSyntheticLambda0.f$0 = this;
        screenRecordTile$$ExternalSyntheticLambda0.f$1 = expandable;
        VarHandle.storeStoreFence();
        ScreenRecordUxController screenRecordUxController = this.mController;
        if (screenRecordUxController.isStarting()) {
            Log.d("ScreenRecordTile", "Cancelling countdown");
            screenRecordUxController.cancelCountdown$1();
        } else if (screenRecordUxController.isRecording()) {
            screenRecordUxController.stopRecording(5);
        } else {
            this.mUiHandler.post(screenRecordTile$$ExternalSyntheticLambda0);
        }
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        ScreenRecordUxController screenRecordUxController = this.mController;
        boolean zIsStarting = screenRecordUxController.isStarting();
        boolean zIsRecording = screenRecordUxController.isRecording();
        booleanState.value = zIsRecording || zIsStarting;
        booleanState.state = (zIsRecording || zIsStarting) ? 2 : 1;
        booleanState.label = this.mContext.getString(R.string.quick_settings_screen_record_label);
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.qs_screen_record_icon_on : R.drawable.qs_screen_record_icon_off, this.mContext);
        booleanState.forceExpandIcon = booleanState.state == 1;
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        if (zIsRecording) {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_screen_record_stop);
            booleanState.expandedAccessibilityClassName = Switch.class.getName();
        } else if (zIsStarting) {
            booleanState.secondaryLabel = String.format("%d...", Integer.valueOf((int) Math.floorDiv(this.mMillisUntilFinished + ((long) 500), 1000)));
        } else {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_screen_record_start);
        }
        booleanState.contentDescription = TextUtils.isEmpty(booleanState.secondaryLabel) ? booleanState.label : TextUtils.concat(booleanState.label, ", ", booleanState.secondaryLabel);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.label = this.mContext.getString(R.string.quick_settings_screen_record_label);
        booleanState.handlesLongClick = false;
        return booleanState;
    }
}
