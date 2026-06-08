package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.util.EventLog;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$$ExternalSyntheticLambda18;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.startingsurface.StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl f$0;

    public /* synthetic */ CentralSurfacesImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        switch (i) {
            case 0:
                centralSurfacesImpl.mBrightnessMirrorVisible = ((Boolean) obj).booleanValue();
                centralSurfacesImpl.updateScrimController();
                break;
            case 1:
                CentralSurfacesImpl$$ExternalSyntheticLambda17 centralSurfacesImpl$$ExternalSyntheticLambda17 = new CentralSurfacesImpl$$ExternalSyntheticLambda17();
                centralSurfacesImpl$$ExternalSyntheticLambda17.f$0 = centralSurfacesImpl;
                VarHandle.storeStoreFence();
                BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) ((Bubbles) obj);
                ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
                BubbleController$$ExternalSyntheticLambda18 bubbleController$$ExternalSyntheticLambda18 = new BubbleController$$ExternalSyntheticLambda18(2);
                bubbleController$$ExternalSyntheticLambda18.f$0 = bubblesImpl;
                bubbleController$$ExternalSyntheticLambda18.f$1 = centralSurfacesImpl$$ExternalSyntheticLambda17;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda18);
                break;
            case 2:
                StartingWindowController.StartingSurfaceImpl startingSurfaceImpl = (StartingWindowController.StartingSurfaceImpl) obj;
                centralSurfacesImpl.getClass();
                CentralSurfacesImpl$$ExternalSyntheticLambda17 centralSurfacesImpl$$ExternalSyntheticLambda172 = new CentralSurfacesImpl$$ExternalSyntheticLambda17();
                centralSurfacesImpl$$ExternalSyntheticLambda172.f$0 = centralSurfacesImpl;
                VarHandle.storeStoreFence();
                ShellExecutor shellExecutor2 = startingSurfaceImpl.this$0.mSplashScreenExecutor;
                StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 = new StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0(0);
                startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$0 = startingSurfaceImpl;
                startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$1 = centralSurfacesImpl$$ExternalSyntheticLambda172;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor2).execute(startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0);
                break;
            case 3:
                if (!((Boolean) obj).booleanValue()) {
                    centralSurfacesImpl.getClass();
                } else {
                    centralSurfacesImpl.mNoAnimationOnNextBarModeChange = true;
                }
                break;
            case 4:
                centralSurfacesImpl.checkBarModes$1();
                ((AutoHideControllerImpl) centralSurfacesImpl.mAutoHideController).touchAutoHide();
                centralSurfacesImpl.updateBubblesVisibility();
                break;
            case 5:
                Integer num = (Integer) obj;
                NotificationShadeWindowController notificationShadeWindowController = centralSurfacesImpl.mNotificationShadeWindowController;
                int iIntValue = num.intValue();
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                if (iIntValue != notificationShadeWindowState.scrimsVisibility) {
                    boolean zIsExpanded = notificationShadeWindowControllerImpl.isExpanded(notificationShadeWindowState);
                    notificationShadeWindowState.scrimsVisibility = iIntValue;
                    if (zIsExpanded != notificationShadeWindowControllerImpl.isExpanded(notificationShadeWindowState)) {
                        notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                    }
                    notificationShadeWindowControllerImpl.mScrimsVisibilityListener.accept(num);
                    break;
                }
                break;
            case 6:
                centralSurfacesImpl.getClass();
                CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4 = new CentralSurfacesImpl$$ExternalSyntheticLambda4(3);
                centralSurfacesImpl$$ExternalSyntheticLambda4.f$0 = centralSurfacesImpl;
                VarHandle.storeStoreFence();
                if (!((Boolean) obj).booleanValue()) {
                    centralSurfacesImpl$$ExternalSyntheticLambda4.run();
                } else {
                    centralSurfacesImpl.mLightRevealScrim.post(centralSurfacesImpl$$ExternalSyntheticLambda4);
                }
                break;
            case 7:
                NotificationEntry notificationEntry = (NotificationEntry) obj;
                StatusBarNotification statusBarNotification = notificationEntry.mSbn;
                Notification notification = statusBarNotification.getNotification();
                if (notification.fullScreenIntent != null) {
                    try {
                        EventLog.writeEvent(36003, statusBarNotification.getKey());
                        centralSurfacesImpl.mPowerInteractor.wakeUpForFullScreenIntent();
                        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                        notification.fullScreenIntent.send(activityOptionsMakeBasic.toBundle());
                        notificationEntry.interruption = true;
                        notificationEntry.lastFullScreenIntentLaunchTime = SystemClock.elapsedRealtime();
                    } catch (PendingIntent.CanceledException unused) {
                        return;
                    }
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                centralSurfacesImpl.getClass();
                if (bool.booleanValue() != centralSurfacesImpl.mIsIdleOnCommunal) {
                    centralSurfacesImpl.mIsIdleOnCommunal = bool.booleanValue();
                    centralSurfacesImpl.updateScrimController();
                    break;
                }
                break;
        }
    }
}
