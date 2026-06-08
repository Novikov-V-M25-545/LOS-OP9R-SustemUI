package com.android.systemui.biometrics;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay$configureDisplay$1;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class UdfpsSurfaceView extends SurfaceView implements SurfaceHolder.Callback {
    public boolean mAwaitingSurfaceToStartIllumination;
    public UdfpsTouchOverlay$configureDisplay$1 mGhbmIlluminationListener;
    public boolean mHasValidSurface;
    public final SurfaceHolder mHolder;
    public UdfpsController$$ExternalSyntheticLambda2 mOnDisplayConfigured;
    public final Paint mSensorPaint;
    public final Drawable mUdfpsIconPressed;

    public UdfpsSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setZOrderOnTop(true);
        SurfaceHolder holder = getHolder();
        this.mHolder = holder;
        holder.addCallback(this);
        holder.setFormat(1);
        Paint paint = new Paint(0);
        this.mSensorPaint = paint;
        paint.setAntiAlias(true);
        paint.setColor(context.getColor(R.color.config_udfpsColor));
        paint.setStyle(Paint.Style.FILL);
        this.mUdfpsIconPressed = context.getDrawable(R.drawable.udfps_icon_pressed);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.mHasValidSurface = true;
        if (this.mAwaitingSurfaceToStartIllumination) {
            UdfpsController$$ExternalSyntheticLambda2 udfpsController$$ExternalSyntheticLambda2 = this.mOnDisplayConfigured;
            UdfpsTouchOverlay$configureDisplay$1 udfpsTouchOverlay$configureDisplay$1 = this.mGhbmIlluminationListener;
            if (udfpsTouchOverlay$configureDisplay$1 == null) {
                Log.e("UdfpsSurfaceView", "doIlluminate | mGhbmIlluminationListener is null");
            } else {
                this.mHolder.getSurface();
                UdfpsTouchOverlay udfpsTouchOverlay = udfpsTouchOverlay$configureDisplay$1.$tmp0;
                int i = UdfpsTouchOverlay.$r8$clinit;
                udfpsTouchOverlay.doIlluminate(udfpsController$$ExternalSyntheticLambda2);
            }
            this.mOnDisplayConfigured = null;
            this.mAwaitingSurfaceToStartIllumination = false;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mHasValidSurface = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }
}
