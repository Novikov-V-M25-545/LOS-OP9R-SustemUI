package com.android.wm.shell.pip2.phone;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.HardwareBuffer;
import android.view.SurfaceControl;
import com.android.wm.shell.shared.pip.PipContentOverlay;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipAppIconOverlay extends PipContentOverlay {
    public static final String TAG = PipContentOverlay.PipAppIconOverlay.class.getSimpleName();
    public Bitmap mBitmap;
    public int mOverlayHalfSize;
    public float[] mTmpFloat9;
    public Matrix mTmpTransform;

    @Override // com.android.wm.shell.shared.pip.PipContentOverlay
    public final void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        HardwareBuffer hardwareBuffer = this.mBitmap.getHardwareBuffer();
        transaction.show(this.mLeash);
        transaction.setLayer(this.mLeash, Integer.MAX_VALUE);
        transaction.setBuffer(this.mLeash, hardwareBuffer);
        transaction.setAlpha(this.mLeash, 0.0f);
        transaction.reparent(this.mLeash, surfaceControl);
        transaction.apply();
        this.mBitmap.recycle();
        this.mBitmap = null;
        hardwareBuffer.close();
    }
}
