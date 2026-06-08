package com.android.systemui.screenrecord;

import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.wm.shell.R;
import java.io.IOException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordingService$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RecordingService f$0;
    public /* synthetic */ UserHandle f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RecordingService recordingService = this.f$0;
        UserHandle userHandle = this.f$1;
        int i = RecordingService.$r8$clinit;
        try {
            Log.d(recordingService.getTag(), "saving recording");
            ScreenMediaRecorder.SavedRecording savedRecordingSave = recordingService.getRecorder() != null ? recordingService.getRecorder().save() : null;
            recordingService.postGroupSummaryNotification(userHandle, recordingService.strings().getSaveTitle(), "screen_record_saved", 4274);
            recordingService.onRecordingSaved(savedRecordingSave, userHandle);
        } catch (IOException | IllegalStateException e) {
            Log.e(recordingService.getTag(), "Error saving screen recording: " + e.getMessage());
            e.printStackTrace();
            recordingService.showErrorToast(R.string.screenrecord_save_error);
            recordingService.mNotificationManager.cancelAsUser(null, recordingService.mNotificationId, userHandle);
        }
    }
}
