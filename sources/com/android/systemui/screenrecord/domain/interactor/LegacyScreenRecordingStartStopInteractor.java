package com.android.systemui.screenrecord.domain.interactor;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.RecordingService;
import com.android.systemui.screenrecord.domain.ScreenRecordingParameters;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyScreenRecordingStartStopInteractor implements ScreenRecordingStartStopInteractor {
    public final Bundle options = BroadcastOptions.makeBasic().setInteractive(true).toBundle();
    public final UserContextProvider userContextProvider;

    public LegacyScreenRecordingStartStopInteractor(UserContextProvider userContextProvider) {
        this.userContextProvider = userContextProvider;
    }

    @Override // com.android.systemui.screenrecord.domain.interactor.ScreenRecordingStartStopInteractor
    public final void startRecording(ScreenRecordingParameters screenRecordingParameters) throws PendingIntent.CanceledException {
        UserContextProvider userContextProvider = this.userContextProvider;
        Context userContext = ((UserTrackerImpl) userContextProvider).getUserContext();
        Context userContext2 = ((UserTrackerImpl) userContextProvider).getUserContext();
        int iOrdinal = screenRecordingParameters.audioSource.ordinal();
        boolean z = screenRecordingParameters.shouldShowTaps;
        int i = screenRecordingParameters.displayId;
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = screenRecordingParameters.captureTarget;
        boolean z2 = screenRecordingParameters.lowQuality;
        boolean z3 = screenRecordingParameters.longerDuration;
        boolean z4 = screenRecordingParameters.hevc;
        int i2 = RecordingService.$r8$clinit;
        PendingIntent.getForegroundService(userContext, 2, new Intent(userContext2, (Class<?>) RecordingService.class).setAction("com.android.systemui.screenrecord.START").putExtra("extra_resultCode", -1).putExtra("extra_useAudio", iOrdinal).putExtra("extra_showTaps", z).putExtra("extra_captureTarget", mediaProjectionCaptureTarget).putExtra("extra_lowQuality", z2).putExtra("extra_longerDuration", z3).putExtra("extra_HEVC", z4).putExtra("extra_displayId", i), 201326592).send(this.options);
    }

    @Override // com.android.systemui.screenrecord.domain.interactor.ScreenRecordingStartStopInteractor
    public final void stopRecording(int i) throws PendingIntent.CanceledException {
        UserContextProvider userContextProvider = this.userContextProvider;
        Context userContext = ((UserTrackerImpl) userContextProvider).getUserContext();
        Context userContext2 = ((UserTrackerImpl) userContextProvider).getUserContext();
        int i2 = RecordingService.$r8$clinit;
        PendingIntent.getService(userContext, 2, new Intent(userContext2, (Class<?>) RecordingService.class).setAction("com.android.systemui.screenrecord.STOP").putExtra("android.intent.extra.user_handle", userContext2.getUserId()), 201326592).send(this.options);
    }
}
