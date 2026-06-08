package com.android.wm.shell.startingsurface;

import android.app.ActivityTaskManager;
import android.os.RemoteCallback;
import android.window.SplashScreenView;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.SplashscreenWindowCreator;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingWindowController f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ StartingWindowController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StartingWindowController startingWindowController = this.f$0;
                int i = this.f$1;
                SplashscreenWindowCreator splashscreenWindowCreator = startingWindowController.mStartingSurfaceDrawer.mSplashscreenWindowCreator;
                StartingSurfaceDrawer.StartingWindowRecord record = splashscreenWindowCreator.mStartingWindowRecordManager.getRecord(i);
                SplashScreenView.SplashScreenViewParcelable splashScreenViewParcelable = null;
                SplashscreenWindowCreator.SplashWindowRecord splashWindowRecord = record instanceof SplashscreenWindowCreator.SplashWindowRecord ? (SplashscreenWindowCreator.SplashWindowRecord) record : null;
                SplashScreenView splashScreenView = splashWindowRecord != null ? splashWindowRecord.mSplashView : null;
                if (splashScreenView != null && splashScreenView.isCopyable()) {
                    splashScreenViewParcelable = new SplashScreenView.SplashScreenViewParcelable(splashScreenView);
                    SplashscreenWindowCreator$$ExternalSyntheticLambda1 splashscreenWindowCreator$$ExternalSyntheticLambda1 = new SplashscreenWindowCreator$$ExternalSyntheticLambda1();
                    splashscreenWindowCreator$$ExternalSyntheticLambda1.f$0 = splashscreenWindowCreator;
                    splashscreenWindowCreator$$ExternalSyntheticLambda1.f$1 = i;
                    VarHandle.storeStoreFence();
                    splashScreenViewParcelable.setClientCallback(new RemoteCallback(splashscreenWindowCreator$$ExternalSyntheticLambda1));
                    splashScreenView.onCopied();
                    splashscreenWindowCreator.mAnimatedSplashScreenSurfaceHosts.append(i, splashScreenView.getSurfaceHost());
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 5357618960991468999L, 13, Long.valueOf(i), Boolean.valueOf(splashScreenViewParcelable != null));
                }
                ActivityTaskManager.getInstance().onSplashScreenViewCopyFinished(i, splashScreenViewParcelable);
                break;
            case 1:
                StartingWindowController startingWindowController2 = this.f$0;
                int i2 = this.f$1;
                StartingSurfaceDrawer startingSurfaceDrawer = startingWindowController2.mStartingSurfaceDrawer;
                StartingSurfaceDrawer.onImeDrawnOnTask(startingSurfaceDrawer.mWindowRecords, i2);
                StartingSurfaceDrawer.onImeDrawnOnTask(startingSurfaceDrawer.mWindowlessRecords, i2);
                break;
            default:
                this.f$0.mStartingSurfaceDrawer.mSplashscreenWindowCreator.onAppSplashScreenViewRemoved(this.f$1, true);
                break;
        }
    }
}
