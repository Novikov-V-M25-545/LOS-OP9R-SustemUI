package com.android.systemui.deviceentry.data.repository;

import android.hardware.face.FaceManager;
import android.os.SystemClock;
import com.android.systemui.deviceentry.shared.model.FaceDetectionStatus;
import com.android.systemui.log.core.LogLevel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFaceAuthRepositoryImpl$detectionCallback$1 implements FaceManager.FaceDetectionCallback {
    public /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

    public final void onFaceDetected(int i, int i2, boolean z) {
        StateFlowImpl stateFlowImpl = this.this$0._isDetectRunning;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        this.this$0.faceAuthLogger.logBuffer.log("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, "Face detected", null);
        StateFlowImpl stateFlowImpl2 = this.this$0._detectionStatus;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        FaceDetectionStatus faceDetectionStatus = new FaceDetectionStatus();
        faceDetectionStatus.sensorId = i;
        faceDetectionStatus.userId = i2;
        faceDetectionStatus.isStrongBiometric = z;
        faceDetectionStatus.createdAt = jElapsedRealtime;
        VarHandle.storeStoreFence();
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, faceDetectionStatus);
    }
}
