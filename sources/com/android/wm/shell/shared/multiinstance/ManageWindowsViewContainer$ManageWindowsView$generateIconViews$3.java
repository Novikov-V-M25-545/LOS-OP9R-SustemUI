package com.android.wm.shell.shared.multiinstance;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.view.Surface;
import android.view.SurfaceView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ManageWindowsViewContainer$ManageWindowsView$generateIconViews$3 implements Runnable {
    public /* synthetic */ SurfaceView $appSnapshotButton;
    public /* synthetic */ Bitmap $scaledSnapshotBitmap;

    @Override // java.lang.Runnable
    public final void run() {
        Surface surface = this.$appSnapshotButton.getHolder().getSurface();
        Bitmap bitmap = this.$scaledSnapshotBitmap;
        HardwareBuffer hardwareBuffer = bitmap != null ? bitmap.getHardwareBuffer() : null;
        Bitmap bitmap2 = this.$scaledSnapshotBitmap;
        surface.attachAndQueueBufferWithColorSpace(hardwareBuffer, bitmap2 != null ? bitmap2.getColorSpace() : null);
    }
}
