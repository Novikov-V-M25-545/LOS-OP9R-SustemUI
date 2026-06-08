package com.android.systemui.biometrics.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.RemoteException;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.Request;
import com.android.systemui.biometrics.UdfpsDisplayMode;
import com.android.systemui.biometrics.UdfpsLogger;
import com.android.systemui.biometrics.UdfpsSurfaceView;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsTouchOverlay extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public UdfpsSurfaceView ghbmView;
    public boolean isDisplayConfigured;
    public Rect sensorRect;
    public UdfpsDisplayMode udfpsDisplayMode;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay$doIlluminate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Runnable $onDisplayConfigured;
        public /* synthetic */ UdfpsTouchOverlay this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = this.$onDisplayConfigured;
            if (runnable != null) {
                runnable.run();
            }
            UdfpsSurfaceView udfpsSurfaceView = this.this$0.ghbmView;
            if (udfpsSurfaceView != null) {
                RectF rectF = new RectF(this.this$0.sensorRect);
                if (!udfpsSurfaceView.mHasValidSurface) {
                    Log.e("UdfpsSurfaceView", "drawIlluminationDot | the surface is destroyed or was never created.");
                    return;
                }
                Canvas canvasLockCanvas = null;
                try {
                    canvasLockCanvas = udfpsSurfaceView.mHolder.lockCanvas();
                    udfpsSurfaceView.mUdfpsIconPressed.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
                    udfpsSurfaceView.mUdfpsIconPressed.draw(canvasLockCanvas);
                    canvasLockCanvas.drawOval(rectF, udfpsSurfaceView.mSensorPaint);
                    udfpsSurfaceView.mHolder.unlockCanvasAndPost(canvasLockCanvas);
                } catch (Throwable th) {
                    if (canvasLockCanvas != null) {
                        udfpsSurfaceView.mHolder.unlockCanvasAndPost(canvasLockCanvas);
                    }
                    throw th;
                }
            }
        }
    }

    public UdfpsTouchOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.sensorRect = new Rect();
    }

    public final void doIlluminate(Runnable runnable) {
        UdfpsDisplayMode udfpsDisplayMode = this.udfpsDisplayMode;
        if (udfpsDisplayMode != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$onDisplayConfigured = runnable;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            AuthController authController = udfpsDisplayMode.authController;
            udfpsDisplayMode.execution.mainLooper.isCurrentThread();
            UdfpsLogger udfpsLogger = udfpsDisplayMode.logger;
            udfpsLogger.getClass();
            LogBuffer logBuffer = udfpsLogger.logBuffer;
            LogLevel logLevel = LogLevel.VERBOSE;
            logBuffer.log("UdfpsDisplayMode", logLevel, "enable", null);
            if (udfpsDisplayMode.currentRequest != null) {
                logBuffer.log("UdfpsDisplayMode", LogLevel.ERROR, "enable | already requested", null);
                return;
            }
            if (authController.mUdfpsRefreshRateRequestCallback == null) {
                logBuffer.log("UdfpsDisplayMode", LogLevel.ERROR, "enable | mDisplayManagerCallback is null", null);
                return;
            }
            Trace.beginSection("UdfpsDisplayMode.enable");
            int displayId = udfpsDisplayMode.context.getDisplayId();
            Request request = new Request();
            request.displayId = displayId;
            VarHandle.storeStoreFence();
            udfpsDisplayMode.currentRequest = request;
            try {
                IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback = authController.mUdfpsRefreshRateRequestCallback;
                iUdfpsRefreshRateRequestCallback.getClass();
                iUdfpsRefreshRateRequestCallback.onRequestEnabled(displayId);
                logBuffer.log("UdfpsDisplayMode", logLevel, "enable | requested optimal refresh rate for UDFPS", null);
            } catch (RemoteException e) {
                LogLevel logLevel2 = LogLevel.ERROR;
                KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 = new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6();
                keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6.f$0 = "enable";
                VarHandle.storeStoreFence();
                logBuffer.commit(logBuffer.obtain("UdfpsDisplayMode", logLevel2, keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6, e));
            }
            anonymousClass1.run();
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        this.ghbmView = (UdfpsSurfaceView) findViewById(R.id.hbm_view);
    }
}
