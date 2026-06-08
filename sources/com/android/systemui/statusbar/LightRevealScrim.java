package com.android.systemui.statusbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.app.tracing.TrackGroupUtils;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.shade.DispatchTouchLogger;
import com.android.systemui.shade.DispatchTouchLogger$$ExternalSyntheticLambda0;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda1;
import com.android.systemui.util.ColorUtilKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LightRevealScrim extends View {
    public final Paint gradientPaint;
    public boolean isScrimOpaque;
    public CentralSurfacesImpl$$ExternalSyntheticLambda1 isScrimOpaqueChangedListener;
    public final String logString;
    public float revealAmount;
    public LightRevealEffect revealEffect;
    public final PointF revealGradientCenter;
    public final int revealGradientEndColor;
    public float revealGradientEndColorAlpha;
    public float revealGradientHeight;
    public float revealGradientWidth;
    public ScrimLogger scrimLogger;
    public final Matrix shaderGradientMatrix;
    public float startColorAlpha;
    public int viewHeight;
    public int viewWidth;

    public LightRevealScrim(Context context) {
        this(context, null, null, null, 14, null);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        DispatchTouchLogger dispatchTouchLogger = TouchLogger.touchLogger;
        if (dispatchTouchLogger != null) {
            LogBuffer logBuffer = dispatchTouchLogger.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            DispatchTouchLogger$$ExternalSyntheticLambda0 dispatchTouchLogger$$ExternalSyntheticLambda0 = new DispatchTouchLogger$$ExternalSyntheticLambda0();
            dispatchTouchLogger$$ExternalSyntheticLambda0.f$0 = dispatchTouchLogger;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade.touch", logLevel, dispatchTouchLogger$$ExternalSyntheticLambda0, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = "LightRevealScrim";
            logMessageImpl.int1 = motionEvent.getAction();
            logMessageImpl.long1 = motionEvent.getDownTime();
            logMessageImpl.bool1 = zDispatchTouchEvent;
            logBuffer.commit(logMessageObtain);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.revealGradientWidth <= 0.0f || this.revealGradientHeight <= 0.0f || this.revealAmount == 0.0f) {
            if (this.revealAmount < 1.0f) {
                canvas.drawColor(this.revealGradientEndColor);
                return;
            }
            return;
        }
        float f = this.startColorAlpha;
        if (f > 0.0f) {
            canvas.drawColor(ColorUtilKt.getColorWithAlpha(f, this.revealGradientEndColor));
        }
        Matrix matrix = this.shaderGradientMatrix;
        matrix.setScale(this.revealGradientWidth, this.revealGradientHeight, 0.0f, 0.0f);
        PointF pointF = this.revealGradientCenter;
        matrix.postTranslate(pointF.x, pointF.y);
        this.gradientPaint.getShader().setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.gradientPaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.viewWidth = getMeasuredWidth();
        this.viewHeight = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        ScrimLogger scrimLogger = this.scrimLogger;
        if (scrimLogger != null) {
            scrimLogger.d("LightRevealScrim", "alpha", f + " on " + this.logString);
        }
        updateScrimOpaque();
    }

    public final void setRevealAmount(float f) {
        ScrimLogger scrimLogger;
        if (this.revealAmount == f) {
            return;
        }
        this.revealAmount = f;
        if ((f <= 0.0f || f >= 1.0f) && (scrimLogger = this.scrimLogger) != null) {
            scrimLogger.d("LightRevealScrim", "revealAmount", f + " on " + this.logString);
        }
        this.revealEffect.setRevealAmountOnScrim(f, this);
        updateScrimOpaque();
        int i = (int) (this.revealAmount * 100);
        if (Trace.isEnabled()) {
            Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("scrim", "light_reveal_amount " + this.logString), i);
        }
        invalidate();
    }

    public final void setRevealEffect(LightRevealEffect lightRevealEffect) {
        if (Intrinsics.areEqual(this.revealEffect, lightRevealEffect)) {
            return;
        }
        this.revealEffect = lightRevealEffect;
        lightRevealEffect.setRevealAmountOnScrim(this.revealAmount, this);
        ScrimLogger scrimLogger = this.scrimLogger;
        if (scrimLogger != null) {
            scrimLogger.d("LightRevealScrim", "revealEffect", lightRevealEffect + " on " + this.logString);
        }
        invalidate();
    }

    public final void setRevealGradientBounds(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        this.revealGradientWidth = f5;
        float f6 = f4 - f2;
        this.revealGradientHeight = f6;
        PointF pointF = this.revealGradientCenter;
        pointF.x = (f5 / 2.0f) + f;
        pointF.y = (f6 / 2.0f) + f2;
    }

    public final void setRevealGradientEndColorAlpha(float f) {
        if (this.revealGradientEndColorAlpha == f) {
            return;
        }
        this.revealGradientEndColorAlpha = f;
        this.gradientPaint.setColorFilter(new PorterDuffColorFilter(ColorUtilKt.getColorWithAlpha(this.revealGradientEndColorAlpha, this.revealGradientEndColor), PorterDuff.Mode.MULTIPLY));
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        ScrimLogger scrimLogger = this.scrimLogger;
        if (scrimLogger != null) {
            scrimLogger.d("LightRevealScrim", "visibility", i + " on " + this.logString);
        }
        updateScrimOpaque();
    }

    public final void updateScrimOpaque() {
        boolean z = this.revealAmount == 0.0f && getAlpha() == 1.0f && getVisibility() == 0;
        if (this.isScrimOpaque != z) {
            this.isScrimOpaque = z;
            CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = this.isScrimOpaqueChangedListener;
            if (centralSurfacesImpl$$ExternalSyntheticLambda1 != null) {
                centralSurfacesImpl$$ExternalSyntheticLambda1.accept(Boolean.valueOf(z));
            }
            ScrimLogger scrimLogger = this.scrimLogger;
            if (scrimLogger != null) {
                scrimLogger.d("LightRevealScrim", "isScrimOpaque", z + " on " + this.logString);
            }
        }
    }

    public LightRevealScrim(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, 12, null);
    }

    public LightRevealScrim(Context context, AttributeSet attributeSet, Integer num) {
        this(context, attributeSet, num, null, 8, null);
    }

    public /* synthetic */ LightRevealScrim(Context context, AttributeSet attributeSet, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
    }

    public LightRevealScrim(Context context, AttributeSet attributeSet, Integer num, Integer num2) {
        super(context, attributeSet);
        String simpleName = Reflection.getOrCreateKotlinClass(LightRevealScrim.class).getSimpleName();
        simpleName.getClass();
        this.logString = simpleName + "@" + hashCode();
        this.revealAmount = 1.0f;
        this.revealEffect = LiftReveal.INSTANCE;
        this.revealGradientCenter = new PointF();
        this.viewWidth = num != null ? num.intValue() : 0;
        this.viewHeight = num2 != null ? num2.intValue() : 0;
        this.revealGradientEndColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        Paint paint = new Paint();
        paint.setShader(new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.gradientPaint = paint;
        this.shaderGradientMatrix = new Matrix();
        this.revealEffect.setRevealAmountOnScrim(this.revealAmount, this);
        paint.setColorFilter(new PorterDuffColorFilter(ColorUtilKt.getColorWithAlpha(this.revealGradientEndColorAlpha, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT), PorterDuff.Mode.MULTIPLY));
        invalidate();
    }
}
