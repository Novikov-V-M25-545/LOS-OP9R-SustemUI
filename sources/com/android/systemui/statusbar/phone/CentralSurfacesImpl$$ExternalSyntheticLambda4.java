package com.android.systemui.statusbar.phone;

import android.os.RemoteException;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl f$0;

    public /* synthetic */ CentralSurfacesImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        switch (i) {
            case 0:
                centralSurfacesImpl.checkBarModes$1();
                break;
            case 1:
                centralSurfacesImpl.onLaunchTransitionFadingEnded();
                break;
            case 2:
                centralSurfacesImpl.getClass();
                try {
                    centralSurfacesImpl.mDreamManager.awaken();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 3:
                NotificationShadeWindowController notificationShadeWindowController = centralSurfacesImpl.mNotificationShadeWindowController;
                LightRevealScrim lightRevealScrim = centralSurfacesImpl.mLightRevealScrim;
                boolean z = lightRevealScrim.isScrimOpaque;
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                if (notificationShadeWindowState.lightRevealScrimOpaque != z) {
                    notificationShadeWindowState.lightRevealScrimOpaque = z;
                    notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                }
                ScreenOffAnimationController screenOffAnimationController = centralSurfacesImpl.mScreenOffAnimationController;
                boolean z2 = lightRevealScrim.isScrimOpaque;
                Iterator it = screenOffAnimationController.animations.iterator();
                while (it.hasNext()) {
                    ((ScreenOffAnimation) it.next()).onScrimOpaqueChanged(z2);
                }
                break;
            default:
                float wallpaperDimAmount = (!centralSurfacesImpl.mWallpaperSupported || centralSurfacesImpl.mWallpaperManager.lockScreenWallpaperExists()) ? centralSurfacesImpl.mWallpaperManager.getWallpaperDimAmount() : 0.0f;
                DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
                CentralSurfacesImpl$$ExternalSyntheticLambda18 centralSurfacesImpl$$ExternalSyntheticLambda18 = new CentralSurfacesImpl$$ExternalSyntheticLambda18();
                centralSurfacesImpl$$ExternalSyntheticLambda18.f$0 = centralSurfacesImpl;
                centralSurfacesImpl$$ExternalSyntheticLambda18.f$1 = wallpaperDimAmount;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$$ExternalSyntheticLambda18);
                break;
        }
    }
}
