package com.android.systemui;

import android.graphics.Path;
import android.graphics.Rect;
import android.hardware.camera2.CameraManager;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.log.core.LogLevel;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraAvailabilityListener {
    public CameraProtectionInfo activeProtectionInfo;
    public CameraAvailabilityListener$availabilityCallback$1 availabilityCallback;
    public CameraManager cameraManager;
    public List cameraProtectionInfoList;
    public Set excludedPackageIds;
    public Executor executor;
    public List listeners;
    public OpenCameraInfo openCamera;
    public Set unavailablePhysicalCameras;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OpenCameraInfo {
        public String logicalCameraId;
        public String packageId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OpenCameraInfo)) {
                return false;
            }
            OpenCameraInfo openCameraInfo = (OpenCameraInfo) obj;
            return Intrinsics.areEqual(this.logicalCameraId, openCameraInfo.logicalCameraId) && Intrinsics.areEqual(this.packageId, openCameraInfo.packageId);
        }

        public final int hashCode() {
            return this.packageId.hashCode() + (this.logicalCameraId.hashCode() * 31);
        }

        public final String toString() {
            return MotionLayout$$ExternalSyntheticOutline0.m("OpenCameraInfo(logicalCameraId=", this.logicalCameraId, ", packageId=", this.packageId, ")");
        }
    }

    public static final void access$notifyCameraInactive(CameraAvailabilityListener cameraAvailabilityListener) {
        Iterator it = cameraAvailabilityListener.listeners.iterator();
        while (it.hasNext()) {
            ScreenDecorations screenDecorations = ((ScreenDecorations.AnonymousClass1) it.next()).this$0;
            screenDecorations.mLogger.logBuffer.log("ScreenDecorationsLog", LogLevel.DEBUG, "onHideCameraProtection", null);
            screenDecorations.hideCameraProtection();
        }
    }

    public final void notifyCameraActive(CameraProtectionInfo cameraProtectionInfo) {
        for (ScreenDecorations.AnonymousClass1 anonymousClass1 : this.listeners) {
            Path path = cameraProtectionInfo.cutoutProtectionPath;
            Rect rect = cameraProtectionInfo.bounds;
            ScreenDecorations screenDecorations = anonymousClass1.this$0;
            screenDecorations.mLogger.logBuffer.log("ScreenDecorationsLog", LogLevel.DEBUG, "onApplyCameraProtection", null);
            screenDecorations.showCameraProtection(path, rect);
        }
    }
}
