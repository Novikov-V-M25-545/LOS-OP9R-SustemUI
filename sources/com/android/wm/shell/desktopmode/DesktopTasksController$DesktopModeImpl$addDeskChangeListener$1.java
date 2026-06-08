package com.android.wm.shell.desktopmode;

import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;
import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepository$removeExclusionRegion$1;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1 implements Runnable {
    public /* synthetic */ Executor $callbackExecutor;
    public /* synthetic */ Object $listener;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController this$0;

    public /* synthetic */ DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DesktopTasksController desktopTasksController = this.this$0;
                desktopTasksController.userRepositories.getCurrent().deskChangeListeners.put((WMShell.AnonymousClass17) this.$listener, this.$callbackExecutor);
                break;
            case 1:
                DesktopTasksController desktopTasksController2 = this.this$0;
                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = (EdgeBackGestureHandler$$ExternalSyntheticLambda2) this.$listener;
                Executor executor = this.$callbackExecutor;
                DesktopRepository current = desktopTasksController2.userRepositories.getCurrent();
                current.desktopGestureExclusionListener = edgeBackGestureHandler$$ExternalSyntheticLambda2;
                current.desktopGestureExclusionExecutor = executor;
                DesktopRepository$removeExclusionRegion$1 desktopRepository$removeExclusionRegion$1 = new DesktopRepository$removeExclusionRegion$1(1);
                desktopRepository$removeExclusionRegion$1.this$0 = current;
                VarHandle.storeStoreFence();
                executor.execute(desktopRepository$removeExclusionRegion$1);
                break;
            default:
                DesktopTasksController desktopTasksController3 = this.this$0;
                desktopTasksController3.userRepositories.getCurrent().addVisibleTasksListener((WMShell.AnonymousClass16) this.$listener, this.$callbackExecutor);
                break;
        }
    }
}
