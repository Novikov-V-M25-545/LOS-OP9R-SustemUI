package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.TaskInfo;
import android.content.pm.ShortcutInfo;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import android.window.RemoteTransition;
import android.window.WindowContainerTransaction;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7 implements Consumer {
    public /* synthetic */ ShortcutInfo f$0;
    public /* synthetic */ Bundle f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Bundle f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ RemoteTransition f$6;
    public /* synthetic */ InstanceId f$7;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ShortcutInfo shortcutInfo = this.f$0;
        Bundle bundle = this.f$1;
        int i = this.f$2;
        Bundle bundle2 = this.f$3;
        int i2 = this.f$4;
        int i3 = this.f$5;
        RemoteTransition remoteTransition = this.f$6;
        InstanceId instanceId = this.f$7;
        SplitScreenController splitScreenController = (SplitScreenController) obj;
        ShellTaskOrganizer shellTaskOrganizer = splitScreenController.mTaskOrganizer;
        if (bundle == null) {
            bundle = new Bundle();
        }
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
        String str = shortcutInfo.getPackage();
        ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(i);
        String packageName = ComponentUtils.getPackageName(runningTaskInfo != null ? ((TaskInfo) runningTaskInfo).baseIntent : null);
        int userId = shortcutInfo.getUserId();
        ActivityManager.RunningTaskInfo runningTaskInfo2 = shellTaskOrganizer.getRunningTaskInfo(i);
        if (MultiInstanceHelper.samePackage(str, userId, runningTaskInfo2 != null ? runningTaskInfo2.userId : -1, packageName)) {
            if (splitScreenController.mMultiInstanceHelpher.supportsMultiInstanceSplit(userId, shortcutInfo.getActivity())) {
                activityOptionsFromBundle.setApplyMultipleTaskFlagForShortcut(true);
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0, null);
                }
            } else {
                if (splitScreenController.mRecentTasksOptional.isPresent()) {
                    ((RecentTasksController) splitScreenController.mRecentTasksOptional.get()).removeSplitPair(i);
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0, null);
                }
                Log.w("SplitScreenController", SplitScreenUtils.splitFailureMessage("startShortcutAndTask", "app package " + str + " does not support multi-instance"));
                Toast.makeText(splitScreenController.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
                i = -1;
            }
        }
        StageCoordinator stageCoordinator = splitScreenController.mStageCoordinator;
        Bundle bundle3 = activityOptionsFromBundle.toBundle();
        stageCoordinator.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3306666680418709578L, 84, String.valueOf(shortcutInfo), Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i3));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (i == -1) {
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            stageCoordinator.addActivityOptions(bundle3, null);
            windowContainerTransaction.startShortcut(stageCoordinator.mContext.getPackageName(), shortcutInfo, bundle3);
            stageCoordinator.mSplitTransitions.startFullscreenTransition(windowContainerTransaction, remoteTransition);
            return;
        }
        stageCoordinator.setSideStagePosition(i2, windowContainerTransaction);
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        stageCoordinator.addActivityOptions(bundle3, stageCoordinator.mSideStage);
        windowContainerTransaction.startShortcut(stageCoordinator.mContext.getPackageName(), shortcutInfo, bundle3);
        Bundle[] bundleArr = {bundle2};
        stageCoordinator.prepareTasksForSplitScreen(new int[]{i}, windowContainerTransaction, bundleArr);
        stageCoordinator.startWithTask(windowContainerTransaction, i, bundleArr[0], i3, remoteTransition, instanceId);
    }
}
