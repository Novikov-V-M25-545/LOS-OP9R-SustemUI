package com.android.systemui.accessibility;

import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ PrintWriter f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PrintWriter printWriter = this.f$0;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) obj;
        printWriter.println("WindowMagnificationController (displayId=" + windowMagnificationController.mDisplayId + "):");
        StringBuilder sbM = MagnificationImpl$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("      mOverlapWithGestureInsets:"), windowMagnificationController.mOverlapWithGestureInsets, printWriter, "      canOverlapWithBottomGestureInsets:"), windowMagnificationController.mIsMouseOrKeyboardConnected, printWriter, "      mScale:"), windowMagnificationController.mScale, printWriter, "      mWindowBounds:");
        sbM.append(windowMagnificationController.mWindowBounds);
        printWriter.println(sbM.toString());
        StringBuilder sb = new StringBuilder("      mMirrorViewBounds:");
        sb.append(windowMagnificationController.isActivated() ? windowMagnificationController.mMirrorViewBounds : "empty");
        printWriter.println(sb.toString());
        StringBuilder sb2 = new StringBuilder("      mMagnificationFrameBoundary:");
        sb2.append(windowMagnificationController.isActivated() ? windowMagnificationController.mMagnificationFrameBoundary : "empty");
        printWriter.println(sb2.toString());
        StringBuilder sb3 = new StringBuilder("      mMagnificationFrame:");
        sb3.append(windowMagnificationController.isActivated() ? windowMagnificationController.mMagnificationFrame : "empty");
        printWriter.println(sb3.toString());
        StringBuilder sb4 = new StringBuilder("      mSourceBounds:");
        sb4.append(windowMagnificationController.mSourceBounds.isEmpty() ? "empty" : windowMagnificationController.mSourceBounds);
        printWriter.println(sb4.toString());
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("      mSystemGestureTop:"), windowMagnificationController.mSystemGestureTop, printWriter, "      mMagnificationFrameOffsetX:"), windowMagnificationController.mMagnificationFrameOffsetX, printWriter, "      mMagnificationFrameOffsetY:");
        sbM2.append(windowMagnificationController.mMagnificationFrameOffsetY);
        printWriter.println(sbM2.toString());
    }
}
