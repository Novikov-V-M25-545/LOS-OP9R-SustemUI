package com.android.wm.shell.common;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.ScreenCaptureInternal;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ScreenshotUtils {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BufferConsumer implements Consumer {
        public int mLayer;
        public SurfaceControl mParentSurfaceControl;
        public SurfaceControl mScreenshot;
        public SurfaceControl.Transaction mTransaction;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer = (ScreenCaptureInternal.ScreenshotHardwareBuffer) obj;
            if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer() == null) {
                return;
            }
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("ScreenshotUtils screenshot").setFormat(-3).setSecure(screenshotHardwareBuffer.containsSecureLayers()).setCallsite("ScreenshotUtils.takeScreenshot").setBLASTLayer().build();
            this.mScreenshot = surfaceControlBuild;
            this.mTransaction.setBuffer(surfaceControlBuild, screenshotHardwareBuffer.getHardwareBuffer());
            this.mTransaction.setColorSpace(this.mScreenshot, screenshotHardwareBuffer.getColorSpace());
            this.mTransaction.reparent(this.mScreenshot, this.mParentSurfaceControl);
            this.mTransaction.setLayer(this.mScreenshot, this.mLayer);
            if (screenshotHardwareBuffer.containsHdrLayers()) {
                this.mTransaction.setDimmingEnabled(this.mScreenshot, false);
            }
            this.mTransaction.show(this.mScreenshot);
            this.mTransaction.apply();
        }
    }

    public static SurfaceControl takeScreenshot(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Rect rect, int i) {
        BufferConsumer bufferConsumer = new BufferConsumer();
        bufferConsumer.mScreenshot = null;
        bufferConsumer.mTransaction = transaction;
        bufferConsumer.mParentSurfaceControl = surfaceControl2;
        bufferConsumer.mLayer = i;
        bufferConsumer.accept(ScreenCaptureInternal.captureLayers(new ScreenCaptureInternal.LayerCaptureArgs.Builder(surfaceControl).setSourceCrop(rect).setSecureContentPolicy(1).setProtectedContentPolicy(1).setPreserveDisplayColors(true).build()));
        return bufferConsumer.mScreenshot;
    }
}
