package com.android.systemui;

import android.os.Trace;
import android.view.View;
import com.android.systemui.decor.OverlayWindow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenDecorations f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScreenDecorations screenDecorations = this.f$0;
                View view = (View) this.f$1;
                if (screenDecorations.mOverlays != null && screenDecorations.shouldOptimizeVisibility()) {
                    Trace.beginSection("ScreenDecorations#updateOverlayWindowVisibilityIfViewExists");
                    for (OverlayWindow overlayWindow : screenDecorations.mOverlays) {
                        if (overlayWindow != null && overlayWindow.getView(view.getId()) != null) {
                            overlayWindow.rootView.setVisibility(screenDecorations.getWindowVisibility(overlayWindow, true));
                            Trace.endSection();
                        }
                        break;
                    }
                    Trace.endSection();
                    break;
                }
                break;
            default:
                ScreenDecorations screenDecorations2 = this.f$0;
                FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) this.f$1;
                screenDecorations2.getClass();
                Trace.beginSection("ScreenDecorations#hideOverlayRunnable");
                screenDecorations2.updateOverlayWindowVisibilityIfViewExists(faceScanningOverlay.findViewById(screenDecorations2.mFaceScanningViewId));
                Trace.endSection();
                break;
        }
    }
}
