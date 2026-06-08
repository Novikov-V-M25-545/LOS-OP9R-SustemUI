package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.util.Log;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.split.SplitBounds;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinator f$0;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i;
        int i2;
        int i3 = this.$r8$classId;
        StageCoordinator stageCoordinator = this.f$0;
        switch (i3) {
            case 0:
                RecentTasksController recentTasksController = (RecentTasksController) obj;
                StageTaskListener stageTaskListener = stageCoordinator.mMainStage;
                StageCoordinator$$ExternalSyntheticLambda13 stageCoordinator$$ExternalSyntheticLambda13 = new StageCoordinator$$ExternalSyntheticLambda13(0);
                stageCoordinator$$ExternalSyntheticLambda13.f$0 = recentTasksController;
                VarHandle.storeStoreFence();
                stageTaskListener.doForAllChildTasks(stageCoordinator$$ExternalSyntheticLambda13);
                StageTaskListener stageTaskListener2 = stageCoordinator.mSideStage;
                StageCoordinator$$ExternalSyntheticLambda13 stageCoordinator$$ExternalSyntheticLambda132 = new StageCoordinator$$ExternalSyntheticLambda13(1);
                stageCoordinator$$ExternalSyntheticLambda132.f$0 = recentTasksController;
                VarHandle.storeStoreFence();
                stageTaskListener2.doForAllChildTasks(stageCoordinator$$ExternalSyntheticLambda132);
                return;
            case 1:
                stageCoordinator.onFoldedStateChanged(((Boolean) obj).booleanValue());
                return;
            default:
                RecentTasksController recentTasksController2 = (RecentTasksController) obj;
                SplitState splitState = stageCoordinator.mSplitState;
                Rect rect = new Rect();
                rect.set(stageCoordinator.mSplitLayout.getTopLeftBounds());
                Rect rect2 = new Rect();
                rect2.set(stageCoordinator.mSplitLayout.getBottomRightBounds());
                new ArrayList();
                new ArrayList();
                StageTaskListener stageTaskListener3 = stageCoordinator.mMainStage;
                ActivityManager.RunningTaskInfo runningTaskInfo = stageTaskListener3.mRootTaskInfo;
                StageTaskListener stageTaskListener4 = stageCoordinator.mSideStage;
                ActivityManager.RunningTaskInfo runningTaskInfo2 = stageTaskListener4.mRootTaskInfo;
                List allVisibleChildTaskIds = stageTaskListener3.getAllVisibleChildTaskIds();
                List allVisibleChildTaskIds2 = stageTaskListener4.getAllVisibleChildTaskIds();
                int topVisibleChildTaskId = stageTaskListener3.getTopVisibleChildTaskId();
                int topVisibleChildTaskId2 = stageTaskListener4.getTopVisibleChildTaskId();
                if (topVisibleChildTaskId == -1 || topVisibleChildTaskId2 == -1 || runningTaskInfo == null || runningTaskInfo2 == null || allVisibleChildTaskIds.isEmpty() || allVisibleChildTaskIds2.isEmpty()) {
                    return;
                }
                if (stageCoordinator.mSideStagePosition == 0) {
                    allVisibleChildTaskIds2 = allVisibleChildTaskIds;
                    allVisibleChildTaskIds = allVisibleChildTaskIds2;
                    i2 = topVisibleChildTaskId;
                    i = topVisibleChildTaskId2;
                } else {
                    i = topVisibleChildTaskId;
                    i2 = topVisibleChildTaskId2;
                }
                int iCalculateCurrentSnapPosition = stageCoordinator.mSplitLayout.calculateCurrentSnapPosition();
                rect.left = Math.max(rect.left, 0);
                rect.top = Math.max(rect.top, 0);
                rect2.right = Math.min(rect2.right, stageCoordinator.mSplitLayout.mRootBounds.width());
                rect2.bottom = Math.min(rect2.bottom, stageCoordinator.mSplitLayout.mRootBounds.height());
                if (splitState.mState != iCalculateCurrentSnapPosition) {
                    Log.wtf("StageCoordinator", "SplitState is " + splitState.mState + ", expected " + iCalculateCurrentSnapPosition);
                    iCalculateCurrentSnapPosition = splitState.mState;
                }
                SplitBounds splitBounds = new SplitBounds();
                if (i == -1 || i2 == -1 || i == i2 || allVisibleChildTaskIds.isEmpty() || allVisibleChildTaskIds2.isEmpty()) {
                    StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "The Split task ids are invalid: leftTopTaskId: ", " rightBottomTaskId: ", " leftTopTaskId size: ");
                    sbM.append(allVisibleChildTaskIds.size());
                    sbM.append(" rightBottomTaskId size: ");
                    sbM.append(allVisibleChildTaskIds2.size());
                    throw new IllegalArgumentException(sbM.toString());
                }
                splitBounds.leftTopBounds = rect;
                splitBounds.rightBottomBounds = rect2;
                splitBounds.leftTopTaskIds = List.copyOf(allVisibleChildTaskIds);
                splitBounds.rightBottomTaskIds = List.copyOf(allVisibleChildTaskIds2);
                splitBounds.leftTopTaskId = i;
                splitBounds.rightBottomTaskId = i2;
                splitBounds.snapPosition = iCalculateCurrentSnapPosition;
                if (rect2.top > rect.top) {
                    splitBounds.visualDividerBounds = new Rect(rect.left, rect.bottom, rect.right, rect2.top);
                    splitBounds.appsStackedVertically = true;
                    splitBounds.initiatedFromSeascape = false;
                } else {
                    splitBounds.visualDividerBounds = new Rect(rect.right, rect.top, rect2.left, rect.bottom);
                    splitBounds.appsStackedVertically = false;
                    splitBounds.initiatedFromSeascape = rect2.width() > rect.width();
                }
                float f = rect2.right - rect.left;
                float f2 = rect2.bottom - rect.top;
                splitBounds.leftTaskPercent = rect.width() / f;
                splitBounds.topTaskPercent = rect.height() / f2;
                splitBounds.dividerWidthPercent = splitBounds.visualDividerBounds.width() / f;
                splitBounds.dividerHeightPercent = splitBounds.visualDividerBounds.height() / f2;
                if (topVisibleChildTaskId == topVisibleChildTaskId2) {
                    recentTasksController2.getClass();
                    return;
                }
                if (recentTasksController2.mSplitTasks.get(topVisibleChildTaskId, -1) == topVisibleChildTaskId2 && ((SplitBounds) recentTasksController2.mTaskSplitBoundsMap.get(Integer.valueOf(topVisibleChildTaskId))).equals(splitBounds)) {
                    return;
                }
                recentTasksController2.removeSplitPair(topVisibleChildTaskId);
                recentTasksController2.removeSplitPair(topVisibleChildTaskId2);
                recentTasksController2.mTaskSplitBoundsMap.remove(Integer.valueOf(topVisibleChildTaskId));
                recentTasksController2.mTaskSplitBoundsMap.remove(Integer.valueOf(topVisibleChildTaskId2));
                recentTasksController2.mSplitTasks.put(topVisibleChildTaskId, topVisibleChildTaskId2);
                recentTasksController2.mSplitTasks.put(topVisibleChildTaskId2, topVisibleChildTaskId);
                recentTasksController2.mTaskSplitBoundsMap.put(Integer.valueOf(topVisibleChildTaskId), splitBounds);
                recentTasksController2.mTaskSplitBoundsMap.put(Integer.valueOf(topVisibleChildTaskId2), splitBounds);
                recentTasksController2.notifyRecentTasksChanged();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2920484107003245482L, 5, Long.valueOf(topVisibleChildTaskId), Long.valueOf(topVisibleChildTaskId2), String.valueOf(splitBounds));
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7573645082552580193L, 0, String.valueOf(allVisibleChildTaskIds), String.valueOf(allVisibleChildTaskIds2));
                    return;
                }
                return;
        }
    }
}
