package com.android.systemui.screenrecord;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.CallbackController;
import dagger.Lazy;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordingController implements CallbackController {
    public BroadcastDispatcher mBroadcastDispatcher;
    public AnonymousClass3 mCountDownTimer;
    public Lazy mDevicePolicyResolver;
    public boolean mIsRecording;
    public boolean mIsStarting;
    public CopyOnWriteArrayList mListeners;
    public Executor mMainExecutor;
    public MediaProjectionMetricsLogger mMediaProjectionMetricsLogger;
    public RecordingControllerLogger mRecordingControllerLogger;
    public ScreenCaptureDisabledDialogDelegate mScreenCaptureDisabledDialogDelegate;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass30 mScreenRecordPermissionDialogDelegateFactory;
    public ScreenRecordLegacyUxControllerImpl mScreenRecordUxController;
    protected BroadcastReceiver mStateChangeReceiver;
    public Runnable mStop;
    public int mStopReason;
    UserTracker.Callback mUserChangedCallback;
    public UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.RecordingController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ RecordingController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.stopRecording(6);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.mListeners.add((ScreenRecordUxController.StateChangeCallback) obj);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mListeners.remove((ScreenRecordUxController.StateChangeCallback) obj);
    }

    public final void stopRecording(int i) {
        RecordingControllerLogger recordingControllerLogger = this.mRecordingControllerLogger;
        this.mStopReason = i;
        try {
            if (this.mStop != null) {
                LogBuffer logBuffer = recordingControllerLogger.logger;
                logBuffer.commit(logBuffer.obtain("RecordingController", LogLevel.DEBUG, new RecordingControllerLogger$$ExternalSyntheticLambda0(3), null));
                this.mStop.run();
            } else {
                LogBuffer logBuffer2 = recordingControllerLogger.logger;
                logBuffer2.commit(logBuffer2.obtain("RecordingController", LogLevel.ERROR, new RecordingControllerLogger$$ExternalSyntheticLambda0(1), null));
            }
            updateState(false);
        } catch (Throwable th) {
            if (th instanceof PendingIntent.CanceledException) {
                LogBuffer logBuffer3 = recordingControllerLogger.logger;
                logBuffer3.commit(logBuffer3.obtain("RecordingController", LogLevel.DEBUG, new RecordingControllerLogger$$ExternalSyntheticLambda0(2), th));
            }
        }
    }

    public final synchronized void updateState(boolean z) {
        try {
            LogBuffer logBuffer = this.mRecordingControllerLogger.logger;
            LogMessage logMessageObtain = logBuffer.obtain("RecordingController", LogLevel.DEBUG, new RecordingControllerLogger$$ExternalSyntheticLambda0(0), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            if (!z && this.mIsRecording) {
                ((UserTrackerImpl) this.mUserTracker).removeCallback(this.mUserChangedCallback);
                this.mBroadcastDispatcher.unregisterReceiver(this.mStateChangeReceiver);
            }
            this.mIsRecording = z;
            for (ScreenRecordUxController.StateChangeCallback stateChangeCallback : this.mListeners) {
                if (z) {
                    stateChangeCallback.onRecordingStart();
                } else {
                    stateChangeCallback.onRecordingEnd();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
