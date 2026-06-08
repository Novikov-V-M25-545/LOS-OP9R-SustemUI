package com.android.wm.shell.desktopmode;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$onInit$2 implements Supplier {
    public /* synthetic */ DesktopTasksController this$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        DesktopTasksController desktopTasksController = this.this$0;
        DesktopTasksController.IDesktopModeImpl iDesktopModeImpl = new DesktopTasksController.IDesktopModeImpl();
        iDesktopModeImpl.attachInterface(iDesktopModeImpl, "com.android.wm.shell.desktopmode.IDesktopMode");
        iDesktopModeImpl.controller = desktopTasksController;
        DesktopTasksController$IDesktopModeImpl$deskChangeListener$1 desktopTasksController$IDesktopModeImpl$deskChangeListener$1 = new DesktopTasksController$IDesktopModeImpl$deskChangeListener$1();
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1.this$0 = iDesktopModeImpl;
        VarHandle.storeStoreFence();
        iDesktopModeImpl.deskChangeListener = desktopTasksController$IDesktopModeImpl$deskChangeListener$1;
        DesktopTasksController$IDesktopModeImpl$visibleTasksListener$1 desktopTasksController$IDesktopModeImpl$visibleTasksListener$1 = new DesktopTasksController$IDesktopModeImpl$visibleTasksListener$1();
        desktopTasksController$IDesktopModeImpl$visibleTasksListener$1.this$0 = iDesktopModeImpl;
        VarHandle.storeStoreFence();
        iDesktopModeImpl.visibleTasksListener = desktopTasksController$IDesktopModeImpl$visibleTasksListener$1;
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 = new DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1();
        desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1.this$0 = iDesktopModeImpl;
        VarHandle.storeStoreFence();
        iDesktopModeImpl.taskbarDesktopTaskListener = desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1;
        DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12 = new DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1();
        desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12.this$0 = iDesktopModeImpl;
        VarHandle.storeStoreFence();
        iDesktopModeImpl.desktopModeEntryExitTransitionListener = desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$12;
        DesktopTasksController.IDesktopModeImpl.AnonymousClass1 anonymousClass1 = new DesktopTasksController.IDesktopModeImpl.AnonymousClass1(0);
        anonymousClass1.this$0 = iDesktopModeImpl;
        VarHandle.storeStoreFence();
        DesktopTasksController.IDesktopModeImpl.AnonymousClass1 anonymousClass12 = new DesktopTasksController.IDesktopModeImpl.AnonymousClass1(1);
        anonymousClass12.this$0 = iDesktopModeImpl;
        VarHandle.storeStoreFence();
        iDesktopModeImpl.remoteListener = new SingleInstanceRemoteListener(desktopTasksController, anonymousClass1, anonymousClass12);
        VarHandle.storeStoreFence();
        return iDesktopModeImpl;
    }
}
