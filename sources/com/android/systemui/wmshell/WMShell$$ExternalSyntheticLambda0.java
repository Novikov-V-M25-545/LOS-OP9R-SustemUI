package com.android.systemui.wmshell;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.splitscreen.SplitScreen;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShell$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WMShell f$0;

    public /* synthetic */ WMShell$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        WMShell wMShell = this.f$0;
        switch (i) {
            case 0:
                Executor executor = wMShell.mSysUiMainExecutor;
                WMShell$$ExternalSyntheticLambda4 wMShell$$ExternalSyntheticLambda4 = new WMShell$$ExternalSyntheticLambda4();
                wMShell$$ExternalSyntheticLambda4.f$0 = wMShell;
                wMShell$$ExternalSyntheticLambda4.f$1 = (Boolean) obj;
                VarHandle.storeStoreFence();
                executor.execute(wMShell$$ExternalSyntheticLambda4);
                break;
            case 1:
                wMShell.initRecentTasks((RecentTasks) obj);
                break;
            case 2:
                wMShell.initPip((Pip) obj);
                break;
            case 3:
                wMShell.initSplitScreen((SplitScreen) obj);
                break;
            case 4:
                wMShell.initOneHanded((OneHanded) obj);
                break;
            default:
                DesktopTasksController.DesktopModeImpl desktopModeImpl = (DesktopTasksController.DesktopModeImpl) obj;
                WMShell.AnonymousClass16 anonymousClass16 = new WMShell.AnonymousClass16();
                VarHandle.storeStoreFence();
                Executor executor2 = wMShell.mSysUiMainExecutor;
                DesktopTasksController desktopTasksController = desktopModeImpl.this$0;
                ShellExecutor shellExecutor = desktopTasksController.mainExecutor;
                DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1 desktopTasksController$DesktopModeImpl$addDeskChangeListener$1 = new DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1(2);
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$1.this$0 = desktopTasksController;
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$1.$listener = anonymousClass16;
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$1.$callbackExecutor = executor2;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(desktopTasksController$DesktopModeImpl$addDeskChangeListener$1);
                WMShell.AnonymousClass17 anonymousClass17 = new WMShell.AnonymousClass17();
                anonymousClass17.this$0 = wMShell;
                VarHandle.storeStoreFence();
                Executor executor3 = wMShell.mSysUiMainExecutor;
                DesktopTasksController desktopTasksController2 = desktopModeImpl.this$0;
                ShellExecutor shellExecutor2 = desktopTasksController2.mainExecutor;
                DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1 desktopTasksController$DesktopModeImpl$addDeskChangeListener$12 = new DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1(0);
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$12.this$0 = desktopTasksController2;
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$12.$listener = anonymousClass17;
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$12.$callbackExecutor = executor3;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor2).execute(desktopTasksController$DesktopModeImpl$addDeskChangeListener$12);
                CommandQueue commandQueue = wMShell.mCommandQueue;
                WMShell.AnonymousClass18 anonymousClass18 = new WMShell.AnonymousClass18();
                anonymousClass18.val$desktopMode = desktopModeImpl;
                VarHandle.storeStoreFence();
                commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass18);
                break;
        }
    }
}
