package com.android.systemui.mediaprojection.appselector.view;

import android.R;
import android.app.ActivityOptions;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.View;
import android.window.RemoteTransition;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.mediaprojection.appselector.view.RecentTasksAdapter;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.split.SplitBounds;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksAdapter$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ RecentTasksAdapter f$0;
    public /* synthetic */ RecentTask f$1;
    public /* synthetic */ RecentTaskViewHolder f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ActivityOptions activityOptionsMakeScaleUpAnimation;
        RecentTasksAdapter recentTasksAdapter = this.f$0;
        RecentTask recentTask = this.f$1;
        RecentTaskViewHolder recentTaskViewHolder = this.f$2;
        RecentTasksAdapter.RecentTaskClickListener recentTaskClickListener = recentTasksAdapter.listener;
        View view = recentTaskViewHolder.itemView;
        MediaProjectionRecentsViewController mediaProjectionRecentsViewController = (MediaProjectionRecentsViewController) recentTaskClickListener;
        mediaProjectionRecentsViewController.getClass();
        ActivityOptions.LaunchCookie launchCookie = new ActivityOptions.LaunchCookie();
        boolean z = recentTask.isForegroundTask;
        SplitBounds splitBounds = recentTask.splitBounds;
        if (z) {
            activityOptionsMakeScaleUpAnimation = ActivityOptions.makeCustomTaskAnimation(view.getContext(), 0, R.anim.resolver_close_anim, null, null, null);
            activityOptionsMakeScaleUpAnimation.getClass();
        } else if (!mediaProjectionRecentsViewController.splitScreen.isPresent() || splitBounds == null) {
            activityOptionsMakeScaleUpAnimation = ActivityOptions.makeScaleUpAnimation(view, 0, 0, view.getWidth(), view.getHeight());
            activityOptionsMakeScaleUpAnimation.getClass();
        } else {
            activityOptionsMakeScaleUpAnimation = ActivityOptions.makeBasic();
            activityOptionsMakeScaleUpAnimation.getClass();
        }
        activityOptionsMakeScaleUpAnimation.setPendingIntentBackgroundActivityStartMode(1);
        activityOptionsMakeScaleUpAnimation.setLaunchDisplayId(recentTask.displayId);
        activityOptionsMakeScaleUpAnimation.setLaunchCookie(launchCookie);
        int i = recentTask.taskId;
        MediaProjectionRecentsViewController$$ExternalSyntheticLambda0 mediaProjectionRecentsViewController$$ExternalSyntheticLambda0 = new MediaProjectionRecentsViewController$$ExternalSyntheticLambda0();
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$0 = mediaProjectionRecentsViewController;
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$1 = launchCookie;
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        if (!mediaProjectionRecentsViewController.splitScreen.isPresent() || splitBounds == null || recentTask.isForegroundTask) {
            mediaProjectionRecentsViewController.activityTaskManager.startActivityFromRecents(i, activityOptionsMakeScaleUpAnimation.toBundle());
            mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.invoke();
        } else {
            splitBounds.getClass();
            int i2 = splitBounds.leftTopTaskId;
            int i3 = i == i2 ? 1 : 0;
            if (i3 != 0) {
                i2 = splitBounds.rightBottomTaskId;
            }
            int[] locationOnScreen = view.getLocationOnScreen();
            Display display = view.getContext().getDisplay();
            DisplayInfo displayInfo = new DisplayInfo();
            display.getDisplayInfo(displayInfo);
            Rect rect = new Rect(0, 0, displayInfo.getNaturalWidth(), displayInfo.getNaturalHeight());
            RemoteRecentSplitTaskTransitionRunner remoteRecentSplitTaskTransitionRunner = new RemoteRecentSplitTaskTransitionRunner();
            remoteRecentSplitTaskTransitionRunner.firstTaskId = i;
            remoteRecentSplitTaskTransitionRunner.secondTaskId = i2;
            remoteRecentSplitTaskTransitionRunner.viewPosition = locationOnScreen;
            remoteRecentSplitTaskTransitionRunner.screenBounds = rect;
            remoteRecentSplitTaskTransitionRunner.handleResult = mediaProjectionRecentsViewController$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            RemoteTransition remoteTransition = new RemoteTransition(remoteRecentSplitTaskTransitionRunner, view.getContext().getIApplicationThread(), "startSplitScreenTask");
            SplitScreen splitScreen = (SplitScreen) mediaProjectionRecentsViewController.splitScreen.get();
            Bundle bundle = activityOptionsMakeScaleUpAnimation.toBundle();
            int i4 = splitBounds.snapPosition;
            SplitScreenController.SplitScreenImpl splitScreenImpl = (SplitScreenController.SplitScreenImpl) splitScreen;
            ShellExecutor shellExecutor = splitScreenImpl.this$0.mMainExecutor;
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6();
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$0 = splitScreenImpl;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$1 = i;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$2 = bundle;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$3 = i2;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$5 = i3 ^ 1;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$6 = i4;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$7 = remoteTransition;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6);
        }
        return Unit.INSTANCE;
    }
}
