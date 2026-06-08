package com.android.systemui.screenrecord;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.screenrecord.RecordingController;
import com.android.systemui.settings.UserTracker;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ScreenRecordModule_Companion_ProvideScreenRecordUxControllerFactory implements Provider {
    public static ScreenRecordLegacyUxControllerImpl provideScreenRecordUxController(Executor executor, BroadcastDispatcher broadcastDispatcher, Lazy lazy, UserTracker userTracker, RecordingControllerLogger recordingControllerLogger, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass30 anonymousClass30) {
        ScreenRecordLegacyUxControllerImpl screenRecordLegacyUxControllerImpl = new ScreenRecordLegacyUxControllerImpl();
        final RecordingController recordingController = new RecordingController();
        recordingController.mStopReason = 0;
        recordingController.mCountDownTimer = null;
        recordingController.mListeners = new CopyOnWriteArrayList();
        RecordingController.AnonymousClass1 anonymousClass1 = new RecordingController.AnonymousClass1();
        anonymousClass1.this$0 = recordingController;
        VarHandle.storeStoreFence();
        recordingController.mUserChangedCallback = anonymousClass1;
        recordingController.mStateChangeReceiver = new BroadcastReceiver() { // from class: com.android.systemui.screenrecord.RecordingController.2
            public AnonymousClass2() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if (intent == null || !"com.android.systemui.screenrecord.UPDATE_STATE".equals(intent.getAction())) {
                    return;
                }
                if (!intent.hasExtra("extra_state")) {
                    LogBuffer logBuffer = RecordingController.this.mRecordingControllerLogger.logger;
                    logBuffer.commit(logBuffer.obtain("RecordingController", LogLevel.ERROR, new RecordingControllerLogger$$ExternalSyntheticLambda0(6), null));
                    return;
                }
                boolean booleanExtra = intent.getBooleanExtra("extra_state", false);
                LogBuffer logBuffer2 = RecordingController.this.mRecordingControllerLogger.logger;
                LogMessage logMessageObtain = logBuffer2.obtain("RecordingController", LogLevel.DEBUG, new RecordingControllerLogger$$ExternalSyntheticLambda0(9), null);
                ((LogMessageImpl) logMessageObtain).bool1 = booleanExtra;
                logBuffer2.commit(logMessageObtain);
                RecordingController.this.updateState(booleanExtra);
            }
        };
        recordingController.mScreenRecordUxController = screenRecordLegacyUxControllerImpl;
        recordingController.mMainExecutor = executor;
        recordingController.mDevicePolicyResolver = lazy;
        recordingController.mBroadcastDispatcher = broadcastDispatcher;
        recordingController.mUserTracker = userTracker;
        recordingController.mRecordingControllerLogger = recordingControllerLogger;
        recordingController.mMediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        recordingController.mScreenCaptureDisabledDialogDelegate = screenCaptureDisabledDialogDelegate;
        recordingController.mScreenRecordPermissionDialogDelegateFactory = anonymousClass30;
        VarHandle.storeStoreFence();
        screenRecordLegacyUxControllerImpl.recordingController = recordingController;
        VarHandle.storeStoreFence();
        return screenRecordLegacyUxControllerImpl;
    }
}
