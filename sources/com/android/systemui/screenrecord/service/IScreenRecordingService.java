package com.android.systemui.screenrecord.service;

import android.os.IInterface;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface IScreenRecordingService extends IInterface {
    void setCallback(IScreenRecordingServiceCallback iScreenRecordingServiceCallback);

    void startRecording(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4);

    void stopRecording(int i);
}
