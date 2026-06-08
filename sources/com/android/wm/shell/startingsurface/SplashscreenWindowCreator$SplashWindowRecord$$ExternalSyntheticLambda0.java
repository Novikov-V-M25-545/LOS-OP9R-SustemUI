package com.android.wm.shell.startingsurface;

import android.window.StartingWindowRemovalInfo;
import com.android.wm.shell.startingsurface.SplashscreenWindowCreator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SplashscreenWindowCreator.SplashWindowRecord f$0;
    public /* synthetic */ StartingWindowRemovalInfo f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SplashscreenWindowCreator.SplashWindowRecord splashWindowRecord = this.f$0;
        SplashscreenWindowCreator.m2645$$Nest$mremoveWindowInner(splashWindowRecord.this$0, splashWindowRecord.mRootView, this.f$1, true);
    }
}
