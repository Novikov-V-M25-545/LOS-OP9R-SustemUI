package com.android.wm.shell.startingsurface;

import android.os.Trace;
import android.util.Slog;
import android.widget.FrameLayout;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import com.android.wm.shell.startingsurface.SplashscreenWindowCreator;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenWindowCreator$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ SplashscreenWindowCreator f$0;
    public /* synthetic */ SplashscreenWindowCreator.SplashScreenViewSupplier f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ StartingWindowInfo f$3;
    public /* synthetic */ FrameLayout f$4;

    @Override // java.lang.Runnable
    public final void run() {
        SplashscreenWindowCreator splashscreenWindowCreator = this.f$0;
        SplashscreenWindowCreator.SplashScreenViewSupplier splashScreenViewSupplier = this.f$1;
        int i = this.f$2;
        StartingWindowInfo startingWindowInfo = this.f$3;
        FrameLayout frameLayout = this.f$4;
        splashscreenWindowCreator.getClass();
        Trace.traceBegin(32L, "addSplashScreenView");
        SplashScreenView splashScreenView = splashScreenViewSupplier.get();
        StartingSurfaceDrawer.StartingWindowRecord record = splashscreenWindowCreator.mStartingWindowRecordManager.getRecord(i);
        SplashscreenWindowCreator.SplashWindowRecord splashWindowRecord = record instanceof SplashscreenWindowCreator.SplashWindowRecord ? (SplashscreenWindowCreator.SplashWindowRecord) record : null;
        if (splashWindowRecord != null && startingWindowInfo.appToken == splashWindowRecord.mAppToken) {
            if (splashScreenView != null) {
                try {
                    frameLayout.addView(splashScreenView);
                } catch (RuntimeException e) {
                    Slog.w("ShellStartingWindow", "failed set content view to starting window at taskId: " + i, e);
                    splashScreenView = null;
                }
            }
            if (!splashWindowRecord.mSetSplashScreen) {
                splashWindowRecord.mSplashView = splashScreenView;
                splashWindowRecord.mBGColor = splashScreenView != null ? splashScreenView.getInitBackgroundColor() : 0;
                splashWindowRecord.mSetSplashScreen = true;
            }
        }
        Trace.traceEnd(32L);
    }
}
