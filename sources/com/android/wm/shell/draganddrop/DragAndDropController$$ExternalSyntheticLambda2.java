package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.content.res.Configuration;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.draganddrop.DragAndDropController;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DragAndDropController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DragAndDropController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        switch (this.$r8$classId) {
            case 0:
                DragAndDropController.PerDisplay perDisplay = (DragAndDropController.PerDisplay) this.f$1;
                if (perDisplay.activeDragCount == 0) {
                    DragAndDropController.setDropTargetWindowVisibility(perDisplay, 4);
                }
                break;
            case 1:
                DragAndDropController.PerDisplay perDisplay2 = (DragAndDropController.PerDisplay) this.f$1;
                if (perDisplay2.activeDragCount == 0) {
                    DragAndDropController.setDropTargetWindowVisibility(perDisplay2, 4);
                }
                break;
            default:
                DragAndDropController dragAndDropController = this.f$0;
                Configuration configuration = (Configuration) this.f$1;
                int i = 0;
                for (int i2 = 0; i2 < dragAndDropController.mDisplayDropTargets.size(); i2++) {
                    DragLayout dragLayout = (DragLayout) ((DragAndDropController.PerDisplay) dragAndDropController.mDisplayDropTargets.get(i2)).dragLayout;
                    DragSession dragSession = dragLayout.mSession;
                    boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit((dragSession == null || (runningTaskInfo = dragSession.runningTaskInfo) == null) ? 0 : runningTaskInfo.displayId, configuration, dragLayout.mAllowLeftRightSplitInPortrait);
                    if (zIsLeftRightSplit != dragLayout.mIsLeftRightSplit) {
                        dragLayout.mIsLeftRightSplit = zIsLeftRightSplit;
                        dragLayout.setOrientation(!zIsLeftRightSplit ? 1 : 0);
                        dragLayout.updateContainerMargins(dragLayout.mIsLeftRightSplit);
                    }
                    int iDiff = configuration.diff(dragLayout.mLastConfiguration);
                    if ((Integer.MIN_VALUE & iDiff) != 0 || (iDiff & 512) != 0) {
                        dragLayout.mDropZoneView1.onThemeChange();
                        dragLayout.mDropZoneView2.onThemeChange();
                    }
                    dragLayout.mLastConfiguration.setTo(configuration);
                    dragLayout.requestLayout();
                }
                ArrayList arrayList = dragAndDropController.mListeners;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((DragAndDropController.DragAndDropListener) obj).onConfigurationChanged();
                }
                break;
        }
    }
}
