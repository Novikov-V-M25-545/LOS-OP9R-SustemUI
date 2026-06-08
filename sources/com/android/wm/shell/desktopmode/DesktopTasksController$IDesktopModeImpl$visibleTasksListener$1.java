package com.android.wm.shell.desktopmode;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$visibleTasksListener$1 implements DesktopRepository.VisibleTasksListener {
    public /* synthetic */ DesktopTasksController.IDesktopModeImpl this$0;

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.VisibleTasksListener
    public final void onTasksVisibilityChanged(int i, int i2) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onVisibilityChanged display=%d visible=%d", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.remoteListener;
        if (singleInstanceRemoteListener == null) {
            singleInstanceRemoteListener = null;
        }
        DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1 desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1 = new DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1(2);
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1.$displayId = i;
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1.$deskId = i2;
        VarHandle.storeStoreFence();
        singleInstanceRemoteListener.call(desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1);
    }
}
