package com.android.systemui;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.IndentingPrintWriter;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.android.app.animation.Interpolators;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.ScreenDecorationsLogger;
import com.android.systemui.log.ScreenDecorationsLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceScanningOverlay extends ScreenDecorations.DisplayCutoutView {
    public static final Companion Companion = null;
    public AuthController authController;
    public int cameraProtectionColor;
    public ScreenDecorations$$ExternalSyntheticLambda5 hideOverlayRunnable;
    public KeyguardInteractor keyguardInteractor;
    public KeyguardUpdateMonitor keyguardUpdateMonitor;
    public int lockscreenAnimationColor;
    public ScreenDecorationsLogger logger;
    public int onScrimColor;
    public AnimatorSet rimAnimator;
    public Paint rimPaint;
    public float rimProgress;
    public RectF rimRect;
    public ShadeInteractor shadeInteractor;
    public boolean showScanningAnim;
    public StatusBarStateController statusBarStateController;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$scalePath(Path path, float f) {
            Companion companion = FaceScanningOverlay.Companion;
            Matrix matrix = new Matrix();
            RectF rectF = new RectF();
            path.computeBounds(rectF, true);
            matrix.setScale(f, f, rectF.centerX(), rectF.centerY());
            path.transform(matrix);
        }
    }

    public final ValueAnimator createRimDisappearAnimator(float f, long j, TimeInterpolator timeInterpolator) {
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.rimProgress, f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$1 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i);
        faceScanningOverlay$createRimAppearAnimator$1$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$1);
        valueAnimatorOfFloat.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i));
        return valueAnimatorOfFloat;
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void drawCutoutProtection(Canvas canvas) {
        List list;
        if (this.protectionRect.isEmpty()) {
            return;
        }
        if (this.rimProgress > 0.0f) {
            Path path = new Path(this.protectionPath);
            Companion.access$scalePath(path, this.rimProgress);
            this.rimPaint.setStyle(Paint.Style.FILL);
            int alpha = this.rimPaint.getAlpha();
            this.rimPaint.setColor(ColorUtils.blendARGB(((((Boolean) ((ShadeInteractorImpl) this.shadeInteractor).isAnyFullyExpanded.$$delegate_0.getValue()).booleanValue() || ((Boolean) this.keyguardInteractor.primaryBouncerShowing.$$delegate_0.getValue()).booleanValue()) || (((!((Boolean) this.keyguardInteractor.alternateBouncerShowing.$$delegate_0.getValue()).booleanValue() && !this.authController.isShowing()) || (list = this.authController.mSidefpsProps) == null || list.isEmpty()) ? false : true)) ? this.onScrimColor : this.lockscreenAnimationColor, this.statusBarStateController.getDozeAmount(), -1));
            this.rimPaint.setAlpha(alpha);
            canvas.drawPath(path, this.rimPaint);
        }
        if (this.cameraProtectionProgress > 0.0f) {
            Path path2 = new Path(this.protectionPath);
            Companion.access$scalePath(path2, this.cameraProtectionProgress);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.cameraProtectionColor);
            canvas.drawPath(path2, this.paint);
        }
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.println("FaceScanningOverlay:");
        super.dump(indentingPrintWriterAsIndenting);
        indentingPrintWriterAsIndenting.println("rimProgress=" + this.rimProgress);
        indentingPrintWriterAsIndenting.println("rimRect=" + this.rimRect);
        indentingPrintWriterAsIndenting.println("this=" + this);
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void enableShowProtection(boolean z) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        int i = 1;
        int i2 = 0;
        boolean z2 = this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() || this.authController.isShowing() || this.mDebug;
        boolean isFaceAuthenticated = this.keyguardUpdateMonitor.getIsFaceAuthenticated();
        boolean z3 = z2 && z;
        if (z3 == this.showScanningAnim) {
            return;
        }
        ScreenDecorationsLogger screenDecorationsLogger = this.logger;
        boolean zIsFaceAuthOrDetectionRunning = this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning();
        boolean zIsShowing = this.authController.isShowing();
        boolean z4 = this.showScanningAnim;
        LogBuffer logBuffer = screenDecorationsLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("ScreenDecorationsLog", LogLevel.DEBUG, new ScreenDecorationsLogger$$ExternalSyntheticLambda0(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = String.valueOf(z3);
        logMessageImpl.bool1 = zIsFaceAuthOrDetectionRunning;
        logMessageImpl.bool2 = zIsShowing;
        logMessageImpl.str2 = String.valueOf(isFaceAuthenticated);
        logMessageImpl.bool3 = z;
        logMessageImpl.bool4 = z4;
        logBuffer.commit(logMessageObtain);
        this.showScanningAnim = z3;
        updateProtectionBoundingPath();
        if (this.showScanningAnim) {
            setVisibility(0);
            requestLayout();
        }
        AnimatorSet animatorSet3 = this.rimAnimator;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.cameraProtectionProgress, this.showScanningAnim ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setStartDelay(this.showScanningAnim ? 0L : isFaceAuthenticated ? 400L : 200L);
        valueAnimatorOfFloat.setDuration(this.showScanningAnim ? 250L : isFaceAuthenticated ? 500L : 300L);
        valueAnimatorOfFloat.setInterpolator(this.showScanningAnim ? Interpolators.STANDARD_ACCELERATE : isFaceAuthenticated ? Interpolators.STANDARD : Interpolators.STANDARD_DECELERATE);
        FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$1 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i);
        faceScanningOverlay$createRimAppearAnimator$1$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$1);
        valueAnimatorOfFloat.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i));
        if (this.showScanningAnim) {
            AnimatorSet animatorSet4 = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.125f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(Interpolators.STANDARD_DECELERATE);
            FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$12 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i2);
            faceScanningOverlay$createRimAppearAnimator$1$12.$tmp0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$12);
            animatorSet4.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet2 = animatorSet4;
        } else {
            if (isFaceAuthenticated) {
                AnimatorSet animatorSet5 = new AnimatorSet();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
                valueAnimatorOfInt.setDuration(400L);
                valueAnimatorOfInt.setInterpolator(Interpolators.LINEAR);
                int i3 = 3;
                FaceScanningOverlay$createRimAppearAnimator$1$1 faceScanningOverlay$createRimAppearAnimator$1$13 = new FaceScanningOverlay$createRimAppearAnimator$1$1(i3);
                faceScanningOverlay$createRimAppearAnimator$1$13.$tmp0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfInt.addUpdateListener(faceScanningOverlay$createRimAppearAnimator$1$13);
                valueAnimatorOfInt.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i3));
                animatorSet5.playTogether(createRimDisappearAnimator(1.25f, 400L, Interpolators.STANDARD_DECELERATE), valueAnimatorOfInt);
                AnimatorSet animatorSet6 = new AnimatorSet();
                animatorSet6.playTogether(animatorSet5, valueAnimatorOfFloat);
                animatorSet = animatorSet6;
            } else {
                AnimatorSet animatorSet7 = new AnimatorSet();
                animatorSet7.playTogether(createRimDisappearAnimator(1.0f, 200L, Interpolators.STANDARD), valueAnimatorOfFloat);
                animatorSet = animatorSet7;
            }
            animatorSet.addListener(new FaceScanningOverlay$faceScanningRimAnimator$1$1(this, i2));
            animatorSet2 = animatorSet;
        }
        this.rimAnimator = animatorSet2;
        animatorSet2.start();
    }

    @Override // com.android.systemui.ScreenDecorations.DisplayCutoutView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.mBounds.isEmpty()) {
            super.onMeasure(i, i2);
            return;
        }
        if (!this.showScanningAnim) {
            setMeasuredDimension(View.resolveSizeAndState(this.mBoundingRect.width(), i, 0), View.resolveSizeAndState(this.mBoundingRect.height(), i2, 0));
            return;
        }
        this.mTotalBounds.set(this.mBoundingRect);
        Rect rect = this.mTotalBounds;
        RectF rectF = this.rimRect;
        rect.union((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        int iResolveSizeAndState = View.resolveSizeAndState(this.mTotalBounds.width(), i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(this.mTotalBounds.height(), i2, 0);
        this.logger.boundingRect(this.rimRect, "onMeasure: Face scanning animation");
        ScreenDecorationsLogger screenDecorationsLogger = this.logger;
        Rect rect2 = this.mBoundingRect;
        screenDecorationsLogger.getClass();
        screenDecorationsLogger.boundingRect(new RectF(rect2), "onMeasure: Display cutout view bounding rect");
        ScreenDecorationsLogger screenDecorationsLogger2 = this.logger;
        Rect rect3 = this.mTotalBounds;
        screenDecorationsLogger2.getClass();
        screenDecorationsLogger2.boundingRect(new RectF(rect3), "onMeasure: TotalBounds");
        LogBuffer logBuffer = this.logger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("ScreenDecorationsLog", LogLevel.DEBUG, new ScreenDecorationsLogger$$ExternalSyntheticLambda0(7), null);
        long j = i;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.long1 = j;
        logMessageImpl.long2 = i2;
        logMessageImpl.int1 = iResolveSizeAndState;
        logMessageImpl.int2 = iResolveSizeAndState2;
        logBuffer.commit(logMessageObtain);
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.android.systemui.ScreenDecorations.DisplayCutoutView
    public final void setColor$1(int i) {
        this.cameraProtectionColor = i;
        invalidate();
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void updateProtectionBoundingPath() {
        super.updateProtectionBoundingPath();
        this.rimRect.set(this.protectionRect);
        this.rimRect.scale(this.rimProgress);
    }
}
