package com.android.wm.shell.shared.magnetictarget;

import android.graphics.PointF;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MagnetizedObject$MagneticTarget$updateLocationOnScreen$1 implements Runnable {
    public /* synthetic */ MagnetizedObject.MagneticTarget this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MagnetizedObject.MagneticTarget magneticTarget = this.this$0;
        magneticTarget.targetView.getLocationOnScreen(magneticTarget.tempLoc);
        PointF pointF = this.this$0.centerOnScreen;
        float width = ((r0.targetView.getWidth() / 2.0f) + r0.tempLoc[0]) - this.this$0.targetView.getTranslationX();
        MagnetizedObject.MagneticTarget magneticTarget2 = this.this$0;
        pointF.set(width, ((magneticTarget2.targetView.getHeight() / 2.0f) + magneticTarget2.tempLoc[1]) - this.this$0.targetView.getTranslationY());
    }
}
