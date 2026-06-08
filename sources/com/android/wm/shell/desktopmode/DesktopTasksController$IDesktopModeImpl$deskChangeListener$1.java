package com.android.wm.shell.desktopmode;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$deskChangeListener$1 implements DesktopRepository.DeskChangeListener {
    public /* synthetic */ DesktopTasksController.IDesktopModeImpl this$0;

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onActiveDeskChanged(int i, int i2, int i3) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onActiveDeskChanged display=%d new=%d old=%d", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.remoteListener;
        if (singleInstanceRemoteListener == null) {
            singleInstanceRemoteListener = null;
        }
        DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onActiveDeskChanged$1 desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onActiveDeskChanged$1 = new DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onActiveDeskChanged$1();
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onActiveDeskChanged$1.$displayId = i;
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onActiveDeskChanged$1.$newActiveDeskId = i2;
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onActiveDeskChanged$1.$oldActiveDeskId = i3;
        VarHandle.storeStoreFence();
        singleInstanceRemoteListener.call(desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onActiveDeskChanged$1);
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onCanCreateDesksChanged(boolean z) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onCanCreateDesksChanged canCreateDesks=%b", new Object[]{Boolean.valueOf(z)});
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.remoteListener;
        if (singleInstanceRemoteListener == null) {
            singleInstanceRemoteListener = null;
        }
        IInterface iInterface = singleInstanceRemoteListener.mListener;
        if (iInterface == null) {
            Slog.e("SingleInstanceRemoteListener", "Failed remote call on null listener");
            return;
        }
        try {
            IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy = (IDesktopTaskListener$Stub$Proxy) iInterface;
            Parcel parcelObtain = Parcel.obtain(iDesktopTaskListener$Stub$Proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.wm.shell.desktopmode.IDesktopTaskListener");
                parcelObtain.writeBoolean(z);
                iDesktopTaskListener$Stub$Proxy.mRemote.transact(7, parcelObtain, null, 1);
                parcelObtain.recycle();
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        } catch (RemoteException e) {
            Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onDeskAdded(int i, int i2) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onDeskAdded display=%d deskId=%d", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.remoteListener;
        if (singleInstanceRemoteListener == null) {
            singleInstanceRemoteListener = null;
        }
        DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1 desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1 = new DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1(0);
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1.$displayId = i;
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1.$deskId = i2;
        VarHandle.storeStoreFence();
        singleInstanceRemoteListener.call(desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1);
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onDeskRemoved(int i, int i2) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onDeskRemoved display=%d deskId=%d", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.remoteListener;
        if (singleInstanceRemoteListener == null) {
            singleInstanceRemoteListener = null;
        }
        DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1 desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1 = new DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1(1);
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1.$displayId = i;
        desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1.$deskId = i2;
        VarHandle.storeStoreFence();
        singleInstanceRemoteListener.call(desktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1);
    }
}
