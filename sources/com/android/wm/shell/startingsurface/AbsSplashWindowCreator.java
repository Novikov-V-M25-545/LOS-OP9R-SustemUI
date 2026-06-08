package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.hardware.display.DisplayManager;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda17;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda31;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsSplashWindowCreator {
    public final Context mContext;
    public final DisplayManager mDisplayManager;
    public final ShellExecutor mSplashScreenExecutor;
    public final SplashscreenContentDrawer mSplashscreenContentDrawer;
    public final StartingSurfaceDrawer.StartingWindowRecordManager mStartingWindowRecordManager;
    public CentralSurfacesImpl$$ExternalSyntheticLambda17 mSysuiProxy;

    public AbsSplashWindowCreator(SplashscreenContentDrawer splashscreenContentDrawer, Context context, ShellExecutor shellExecutor, DisplayManager displayManager, StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager) {
        this.mSplashscreenContentDrawer = splashscreenContentDrawer;
        this.mContext = context;
        this.mSplashScreenExecutor = shellExecutor;
        this.mDisplayManager = displayManager;
        this.mStartingWindowRecordManager = startingWindowRecordManager;
    }

    public final void requestTopUi(boolean z) {
        CentralSurfacesImpl$$ExternalSyntheticLambda17 centralSurfacesImpl$$ExternalSyntheticLambda17 = this.mSysuiProxy;
        if (centralSurfacesImpl$$ExternalSyntheticLambda17 != null) {
            CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfacesImpl$$ExternalSyntheticLambda17.f$0;
            DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
            CentralSurfacesImpl$$ExternalSyntheticLambda31 centralSurfacesImpl$$ExternalSyntheticLambda31 = new CentralSurfacesImpl$$ExternalSyntheticLambda31();
            centralSurfacesImpl$$ExternalSyntheticLambda31.f$0 = centralSurfacesImpl;
            centralSurfacesImpl$$ExternalSyntheticLambda31.f$1 = z;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$$ExternalSyntheticLambda31);
        }
    }
}
