package com.android.systemui;

import com.android.systemui.ScreenDecorations;
import com.android.systemui.decor.ScreenDecorCommand;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenDecorations f$0;
    public /* synthetic */ ScreenDecorCommand f$1;

    public /* synthetic */ ScreenDecorations$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScreenDecorations screenDecorations = this.f$0;
                ScreenDecorCommand screenDecorCommand = this.f$1;
                ScreenDecorHwcLayer screenDecorHwcLayer = screenDecorations.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer != null) {
                    int iIntValue = screenDecorCommand.getColor().intValue();
                    if (screenDecorHwcLayer.debug && screenDecorHwcLayer.color != iIntValue) {
                        screenDecorHwcLayer.color = iIntValue;
                        screenDecorHwcLayer.paint.setColor(iIntValue);
                        screenDecorHwcLayer.updateColors();
                        screenDecorHwcLayer.invalidate();
                    }
                }
                ScreenDecorations.AnonymousClass4 anonymousClass4 = screenDecorations.mColorInversionSetting;
                screenDecorations.updateColorInversion(anonymousClass4 != null ? anonymousClass4.getValue() : 0);
                break;
            default:
                ScreenDecorations screenDecorations2 = this.f$0;
                ScreenDecorCommand screenDecorCommand2 = this.f$1;
                int iIntValue2 = ((Integer) screenDecorCommand2.faceAuthScreen$delegate.getValue(screenDecorCommand2, ScreenDecorCommand.$$delegatedProperties[4])).intValue();
                ScreenDecorations.DisplayCutoutView displayCutoutView = (ScreenDecorations.DisplayCutoutView) screenDecorations2.getOverlayView(screenDecorations2.mFaceScanningViewId);
                if (displayCutoutView != null) {
                    displayCutoutView.mDebug = true;
                    CameraAvailabilityListener cameraAvailabilityListener = screenDecorations2.mCameraListener;
                    CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) CollectionsKt.getOrNull(iIntValue2, cameraAvailabilityListener.cameraProtectionInfoList);
                    if (cameraProtectionInfo != null) {
                        cameraAvailabilityListener.notifyCameraActive(cameraProtectionInfo);
                    }
                }
                break;
        }
    }
}
