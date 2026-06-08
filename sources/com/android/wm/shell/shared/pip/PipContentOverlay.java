package com.android.wm.shell.shared.pip;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.view.SurfaceControl;
import android.window.TaskSnapshot;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PipContentOverlay {
    public SurfaceControl mLeash;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipAppIconOverlay extends PipContentOverlay {
        public Bitmap mBitmap;
        public int mOverlayHalfSize;
        public Rect mRelativeAppBounds;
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

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public final void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
            this.mTmpTransform.reset();
            int iCenterX = this.mRelativeAppBounds.centerX();
            int iCenterY = this.mRelativeAppBounds.centerY();
            Matrix matrix = this.mTmpTransform;
            int i = this.mOverlayHalfSize;
            matrix.setTranslate(iCenterX - i, iCenterY - i);
            float fMin = Math.min(this.mRelativeAppBounds.width() / rect.width(), this.mRelativeAppBounds.height() / rect.height());
            this.mTmpTransform.postScale(fMin, fMin, iCenterX, iCenterY);
            transaction.setMatrix(this.mLeash, this.mTmpTransform, this.mTmpFloat9).setAlpha(this.mLeash, f < 0.5f ? 0.0f : 2.0f * (f - 0.5f));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipColorOverlay extends PipContentOverlay {
        public Context mContext;

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public final void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            transaction.show(this.mLeash);
            transaction.setLayer(this.mLeash, Integer.MAX_VALUE);
            SurfaceControl surfaceControl2 = this.mLeash;
            TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{R.attr.colorBackground});
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                float[] fArr = {Color.red(color) / 255.0f, Color.green(color) / 255.0f, Color.blue(color) / 255.0f};
                typedArrayObtainStyledAttributes.recycle();
                transaction.setColor(surfaceControl2, fArr);
                transaction.setAlpha(this.mLeash, 0.0f);
                transaction.reparent(this.mLeash, surfaceControl);
                transaction.apply();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public final void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
            transaction.setAlpha(this.mLeash, f < 0.5f ? 0.0f : 2.0f * (f - 0.5f));
        }
    }

    public abstract void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl);

    public final void detach(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.remove(this.mLeash);
        transaction.apply();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipSnapshotOverlay extends PipContentOverlay {
        public TaskSnapshot mSnapshot;
        public Rect mSourceRectHint;

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public final void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            this.mSnapshot.setBufferToSurface(transaction, this.mLeash);
            transaction.show(this.mLeash);
            transaction.setLayer(this.mLeash, Integer.MAX_VALUE);
            SurfaceControl surfaceControl2 = this.mLeash;
            Rect rect = this.mSourceRectHint;
            transaction.setPosition(surfaceControl2, -rect.left, -rect.top);
            transaction.setScale(this.mLeash, this.mSnapshot.getTaskSize().x / this.mSnapshot.getHardwareBufferWidth(), this.mSnapshot.getTaskSize().y / this.mSnapshot.getHardwareBufferHeight());
            transaction.reparent(this.mLeash, surfaceControl);
            transaction.apply();
        }

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public final void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
        }
    }

    public void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
    }
}
