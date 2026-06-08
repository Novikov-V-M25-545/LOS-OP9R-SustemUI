package com.android.wm.shell.recents;

import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RecentTasksController$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                RecentTasksController recentTasksController = (RecentTasksController) obj2;
                DesktopUserRepositories desktopUserRepositories = (DesktopUserRepositories) obj;
                desktopUserRepositories.getCurrent().activeTasksListeners.add(recentTasksController);
                if (recentTasksController.mDesktopState.enableMultipleDesktops()) {
                    DesktopRepository current = desktopUserRepositories.getCurrent();
                    current.deskChangeListeners.put(recentTasksController, recentTasksController.mMainExecutor);
                }
                break;
            case 1:
                ((RecentTasksController) obj).registerRecentTasksListener(((RecentTasksController.IRecentTasksImpl) obj2).mRecentTasksListener);
                break;
            default:
                ((RecentTasksController.IRecentTasksImpl) obj2).mListener.unregister();
                break;
        }
    }
}
