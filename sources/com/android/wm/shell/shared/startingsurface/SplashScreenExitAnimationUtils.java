package com.android.wm.shell.shared.startingsurface;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.MathUtils;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.android.wm.shell.shared.TransactionPool;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SplashScreenExitAnimationUtils {
    public static final Interpolator ICON_INTERPOLATOR = new PathInterpolator(0.15f, 0.0f, 1.0f, 1.0f);
    public static final Interpolator MASK_RADIUS_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.4f, 1.0f);
    public static final Interpolator SHIFT_UP_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RadialVanishAnimation extends View {
        public Point mCircleCenter;
        public int mFinishRadius;
        public Matrix mVanishMatrix;
        public Paint mVanishPaint;
        public ViewGroup mView;

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawRect(0.0f, 0.0f, this.mView.getWidth(), this.mView.getHeight(), this.mVanishPaint);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShiftUpAnimation {
        public SyncRtSurfaceTransactionApplier mApplier;
        public Rect mFirstWindowFrame;
        public SurfaceControl mFirstWindowSurface;
        public float mFromYDelta;
        public int mMainWindowShiftLength;
        public View mOccludeHoleView;
        public ViewGroup mSplashScreenView;
        public Matrix mTmpTransform;
        public float mToYDelta;
        public TransactionPool mTransactionPool;
    }

    public static float getProgress(float f, int i, long j, long j2) {
        return MathUtils.constrain(((f * i) - j) / j2, 0.0f, 1.0f);
    }
}
