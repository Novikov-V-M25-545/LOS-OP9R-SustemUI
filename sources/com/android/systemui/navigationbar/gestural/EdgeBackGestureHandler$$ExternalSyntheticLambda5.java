package com.android.systemui.navigationbar.gestural;

import android.util.Log;
import android.view.Display;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.$r8$classId) {
            case 0:
                DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl = (DisplayBackGestureHandlerImpl) this.f$0.mDisplayBackGestureHandlers.remove(Integer.valueOf(this.f$1));
                if (displayBackGestureHandlerImpl != null) {
                    displayBackGestureHandlerImpl.dispose();
                }
                break;
            default:
                EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
                int i = this.f$1;
                if (i != 0) {
                    Display display = edgeBackGestureHandler.mDisplayManager.getDisplay(i);
                    if (display == null) {
                        str = "onDisplayAddSystemDecorations: can't find display with id=";
                    } else if (edgeBackGestureHandler.mDesktopState.isDesktopModeSupportedOnDisplay(display)) {
                        DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl2 = (DisplayBackGestureHandlerImpl) edgeBackGestureHandler.mDisplayBackGestureHandlers.remove(Integer.valueOf(i));
                        if (displayBackGestureHandlerImpl2 != null) {
                            displayBackGestureHandlerImpl2.dispose();
                        }
                        edgeBackGestureHandler.mDisplayBackGestureHandlers.put(Integer.valueOf(i), edgeBackGestureHandler.createDisplayBackGestureHandler(display));
                    } else {
                        str = "onDisplayAddSystemDecorations: desktop mode not supported on display with id=";
                    }
                    RecordingInputConnection$$ExternalSyntheticOutline0.m(i, str, "EdgeBackGestureHandler");
                } else {
                    edgeBackGestureHandler.getClass();
                    Log.w("EdgeBackGestureHandler", "onDisplayAddSystemDecorations called for main display");
                }
                break;
        }
    }
}
