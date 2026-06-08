package com.android.systemui.accessibility;

import android.view.Choreographer;
import android.view.WindowManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda7 implements Choreographer.FrameCallback {
    public /* synthetic */ WindowMagnificationSettings f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        WindowManager.LayoutParams layoutParams = windowMagnificationSettings.mParams;
        layoutParams.x += i;
        layoutParams.y += i2;
        windowMagnificationSettings.updateButtonViewLayoutIfNeeded();
    }
}
