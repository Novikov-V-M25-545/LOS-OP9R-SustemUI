package com.android.wm.shell.compatui;

import android.app.TaskInfo;
import android.util.Pair;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.impl.CompatUIEvents;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CompatUIController f$0;

    public /* synthetic */ CompatUIController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        CompatUIController compatUIController = this.f$0;
        switch (i) {
            case 0:
                compatUIController.mHasShownUserAspectRatioSettingsButton = ((Boolean) obj).booleanValue();
                break;
            case 1:
                Pair pair = (Pair) obj;
                compatUIController.mTaskIdToRestartDialogWindowManagerMap.remove(((TaskInfo) pair.first).taskId);
                compatUIController.mCallback.accept(new CompatUIEvents.SizeCompatRestartButtonClicked(((TaskInfo) pair.first).taskId));
                break;
            case 2:
                Pair pair2 = (Pair) obj;
                compatUIController.mSetOfTaskIdsShowingRestartDialog.remove(Integer.valueOf(((TaskInfo) pair2.first).taskId));
                compatUIController.onCompatInfoChanged(new CompatUIInfo((TaskInfo) pair2.first, (ShellTaskOrganizer.TaskListener) pair2.second));
                break;
            case 3:
                Pair pair3 = (Pair) obj;
                compatUIController.getClass();
                compatUIController.createOrUpdateReachabilityEduLayout((TaskInfo) pair3.first, (ShellTaskOrganizer.TaskListener) pair3.second);
                break;
            case 4:
                CompatUIWindowManagerAbstract compatUIWindowManagerAbstract = (CompatUIWindowManagerAbstract) obj;
                compatUIController.getClass();
                compatUIWindowManagerAbstract.updateVisibility(compatUIController.showOnDisplay(compatUIWindowManagerAbstract.mDisplayId));
                break;
            default:
                compatUIController.onRestartButtonClicked((Pair) obj);
                break;
        }
    }
}
