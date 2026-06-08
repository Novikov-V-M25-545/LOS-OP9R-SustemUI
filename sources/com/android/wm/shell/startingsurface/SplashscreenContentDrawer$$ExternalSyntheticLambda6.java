package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.os.Trace;
import android.util.Slog;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenContentDrawer$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ SplashscreenContentDrawer f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ StartingWindowInfo f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ SplashscreenWindowCreator$$ExternalSyntheticLambda4 f$4;
    public /* synthetic */ SplashscreenWindowCreator$$ExternalSyntheticLambda4 f$5;

    @Override // java.lang.Runnable
    public final void run() {
        SplashScreenView splashScreenViewMakeSplashScreenContentView;
        SplashscreenContentDrawer splashscreenContentDrawer = this.f$0;
        Context context = this.f$1;
        StartingWindowInfo startingWindowInfo = this.f$2;
        int i = this.f$3;
        SplashscreenWindowCreator$$ExternalSyntheticLambda4 splashscreenWindowCreator$$ExternalSyntheticLambda4 = this.f$4;
        SplashscreenWindowCreator$$ExternalSyntheticLambda4 splashscreenWindowCreator$$ExternalSyntheticLambda42 = this.f$5;
        try {
            Trace.traceBegin(32L, "makeSplashScreenContentView");
            splashScreenViewMakeSplashScreenContentView = splashscreenContentDrawer.makeSplashScreenContentView(context, startingWindowInfo, i, splashscreenWindowCreator$$ExternalSyntheticLambda4);
            Trace.traceEnd(32L);
        } catch (RuntimeException e) {
            Slog.w("ShellStartingWindow", "failed creating starting window content at taskId: " + startingWindowInfo.taskInfo.taskId, e);
            splashScreenViewMakeSplashScreenContentView = null;
        }
        splashscreenWindowCreator$$ExternalSyntheticLambda42.accept(splashScreenViewMakeSplashScreenContentView);
    }
}
