package com.android.wm.shell.pip2;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipSurfaceTransactionHelper implements PipDisplayLayoutState.DisplayIdListener {
    public Context mContext;
    public int mCornerRadius;
    public float mMirrorOpacity;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public int mShadowRadius;
    public Rect mTmpDestinationRect;
    public float[] mTmpFloat9;
    public Matrix mTmpTransform;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SurfaceControlTransactionFactory {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VsyncSurfaceControlTransactionFactory implements SurfaceControlTransactionFactory {
        public final SurfaceControl.Transaction getTransaction() {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
            return transaction;
        }
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.mContext = context;
        reloadResources$2();
    }

    public final void reloadResources$2() {
        this.mCornerRadius = this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_corner_radius);
        this.mShadowRadius = this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_shadow_radius);
        this.mMirrorOpacity = this.mContext.getResources().getFloat(R.dimen.config_pipDraggingAcrossDisplaysOpacity);
    }

    public final void round(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, boolean z) {
        transaction.setCornerRadius(surfaceControl, z ? this.mCornerRadius : 0.0f);
    }

    public final void setPipTransformations(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, Rect rect2, float f) {
        float fWidth = rect2.width() / rect.width();
        this.mTmpTransform.setScale(fWidth, fWidth);
        this.mTmpTransform.postTranslate(rect2.left, rect2.top);
        this.mTmpTransform.postRotate(f, rect2.centerX(), rect2.centerY());
        transaction.setCornerRadius(surfaceControl, this.mCornerRadius * ((float) (Math.hypot(rect.width(), rect.height()) / Math.hypot(rect2.width(), rect2.height()))));
        transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9);
        transaction.setLayer(surfaceControl, 2147483645);
    }

    public final void shadow(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, boolean z) {
        transaction.setShadowRadius(surfaceControl, z ? this.mShadowRadius : 0.0f);
    }
}
