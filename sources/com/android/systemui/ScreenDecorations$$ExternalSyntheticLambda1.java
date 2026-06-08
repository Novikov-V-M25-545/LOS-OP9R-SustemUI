package com.android.systemui;

import android.os.Trace;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.ScreenDecorationsLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenDecorations f$0;

    public /* synthetic */ ScreenDecorations$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.$r8$classId;
        ScreenDecorations screenDecorations = this.f$0;
        switch (i) {
            case 0:
                screenDecorations.getClass();
                Trace.beginSection("ScreenDecorations#onConfigurationChanged");
                screenDecorations.mContext.getDisplay().getDisplayInfo(screenDecorations.mDisplayInfo);
                if (!ScreenDecorations.displaySizeChanged(screenDecorations.mDisplaySize, screenDecorations.mDisplayInfo)) {
                    int i2 = screenDecorations.mRotation;
                    screenDecorations.mPendingConfigChange = false;
                    screenDecorations.updateConfiguration();
                    int i3 = screenDecorations.mRotation;
                    if (i2 != i3) {
                        LogBuffer logBuffer = screenDecorations.mLogger.logBuffer;
                        LogMessage logMessageObtain = logBuffer.obtain("ScreenDecorationsLog", LogLevel.INFO, new ScreenDecorationsLogger$$ExternalSyntheticLambda0(4), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.int1 = i2;
                        logMessageImpl.int2 = i3;
                        logBuffer.commit(logMessageObtain);
                    }
                    screenDecorations.setupDecorations();
                    if (screenDecorations.mOverlays != null) {
                        screenDecorations.updateLayoutParams();
                    }
                    Trace.endSection();
                } else {
                    screenDecorations.mPendingManualConfigUpdate = true;
                }
                break;
            case 1:
                screenDecorations.removeAllOverlays();
                screenDecorations.removeHwcOverlay();
                screenDecorations.setupDecorations();
                break;
            case 2:
                int i4 = screenDecorations.mFaceScanningViewId;
                if (screenDecorations.getOverlayView(i4) != null) {
                    screenDecorations.updateOverlayProviderViews(new Integer[]{Integer.valueOf(i4)});
                } else {
                    screenDecorations.setupDecorations();
                }
                break;
            case 3:
                screenDecorations.removeAllOverlays();
                screenDecorations.removeHwcOverlay();
                screenDecorations.startOnScreenDecorationsThread();
                ScreenDecorations.AnonymousClass4 anonymousClass4 = screenDecorations.mColorInversionSetting;
                screenDecorations.updateColorInversion(anonymousClass4 != null ? anonymousClass4.getValue() : 0);
                break;
            default:
                screenDecorations.startOnScreenDecorationsThread();
                break;
        }
    }
}
