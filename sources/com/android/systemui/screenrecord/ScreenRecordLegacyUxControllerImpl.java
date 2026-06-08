package com.android.systemui.screenrecord;

import android.app.Dialog;
import android.app.PendingIntent;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Process;
import android.os.UserHandle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.mediaprojection.SessionCreationSource;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordLegacyUxControllerImpl implements ScreenRecordUxController {
    public RecordingController recordingController;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.recordingController.mListeners.add((ScreenRecordUxController.StateChangeCallback) obj);
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final void cancelCountdown$1() {
        RecordingController recordingController = this.recordingController;
        RecordingControllerLogger recordingControllerLogger = recordingController.mRecordingControllerLogger;
        if (recordingController.mCountDownTimer != null) {
            LogBuffer logBuffer = recordingControllerLogger.logger;
            logBuffer.commit(logBuffer.obtain("RecordingController", LogLevel.DEBUG, new RecordingControllerLogger$$ExternalSyntheticLambda0(5), null));
            recordingController.mCountDownTimer.cancel();
        } else {
            LogBuffer logBuffer2 = recordingControllerLogger.logger;
            logBuffer2.commit(logBuffer2.obtain("RecordingController", LogLevel.ERROR, new RecordingControllerLogger$$ExternalSyntheticLambda0(4), null));
        }
        recordingController.mIsStarting = false;
        Iterator it = recordingController.mListeners.iterator();
        while (it.hasNext()) {
            ((ScreenRecordUxController.StateChangeCallback) it.next()).onCountdownEnd();
        }
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final Dialog createScreenRecordDialog(Runnable runnable) {
        RecordingController recordingController = this.recordingController;
        if (!((ScreenCaptureDevicePolicyResolver) recordingController.mDevicePolicyResolver.get()).isScreenCaptureCompletelyDisabled(UserHandle.of(UserHandle.myUserId()))) {
            recordingController.mMediaProjectionMetricsLogger.notifyProjectionInitiated(Process.myUid(), SessionCreationSource.SYSTEM_UI_SCREEN_RECORDER);
            return recordingController.mScreenRecordPermissionDialogDelegateFactory.create(recordingController.mScreenRecordUxController, UserHandle.of(UserHandle.myUserId()), Process.myUid(), runnable).createDialog();
        }
        ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate = recordingController.mScreenCaptureDisabledDialogDelegate;
        screenCaptureDisabledDialogDelegate.getClass();
        SystemUIDialog systemUIDialog = new SystemUIDialog(screenCaptureDisabledDialogDelegate.context);
        screenCaptureDisabledDialogDelegate.initDialog(systemUIDialog);
        return systemUIDialog;
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final int getStopReason() {
        return this.recordingController.mStopReason;
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final boolean isRecording() {
        boolean z;
        RecordingController recordingController = this.recordingController;
        synchronized (recordingController) {
            z = recordingController.mIsRecording;
        }
        return z;
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final boolean isStarting() {
        return this.recordingController.mIsStarting;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.recordingController.mListeners.remove((ScreenRecordUxController.StateChangeCallback) obj);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.os.CountDownTimer, com.android.systemui.screenrecord.RecordingController$3] */
    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final void startCountdown(final long j, final long j2, final Runnable runnable, Runnable runnable2) {
        final RecordingController recordingController = this.recordingController;
        recordingController.mIsStarting = true;
        recordingController.mStop = runnable2;
        ?? r1 = new CountDownTimer(j, j2) { // from class: com.android.systemui.screenrecord.RecordingController.3
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                RecordingController recordingController2 = RecordingController.this;
                recordingController2.mIsStarting = false;
                recordingController2.mIsRecording = true;
                Iterator it = recordingController2.mListeners.iterator();
                while (it.hasNext()) {
                    ((ScreenRecordUxController.StateChangeCallback) it.next()).onCountdownEnd();
                }
                try {
                    runnable.run();
                    RecordingController recordingController3 = RecordingController.this;
                    ((UserTrackerImpl) recordingController3.mUserTracker).addCallback(recordingController3.mUserChangedCallback, recordingController3.mMainExecutor);
                    IntentFilter intentFilter = new IntentFilter("com.android.systemui.screenrecord.UPDATE_STATE");
                    RecordingController recordingController4 = RecordingController.this;
                    recordingController4.mBroadcastDispatcher.registerReceiver(recordingController4.mStateChangeReceiver, intentFilter, null, UserHandle.ALL);
                    LogBuffer logBuffer = RecordingController.this.mRecordingControllerLogger.logger;
                    logBuffer.commit(logBuffer.obtain("RecordingController", LogLevel.DEBUG, new RecordingControllerLogger$$ExternalSyntheticLambda0(7), null));
                } catch (Throwable th) {
                    if (th instanceof PendingIntent.CanceledException) {
                        LogBuffer logBuffer2 = RecordingController.this.mRecordingControllerLogger.logger;
                        logBuffer2.commit(logBuffer2.obtain("RecordingController", LogLevel.ERROR, new RecordingControllerLogger$$ExternalSyntheticLambda0(8), th));
                    }
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
                Iterator it = RecordingController.this.mListeners.iterator();
                while (it.hasNext()) {
                    ((ScreenRecordUxController.StateChangeCallback) it.next()).onCountdown(j3);
                }
            }
        };
        recordingController.mCountDownTimer = r1;
        r1.start();
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final void stopRecording(int i) {
        this.recordingController.stopRecording(i);
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public final void updateState(boolean z) {
        this.recordingController.updateState(z);
    }
}
