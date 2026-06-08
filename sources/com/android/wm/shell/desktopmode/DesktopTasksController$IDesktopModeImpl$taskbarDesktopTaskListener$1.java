package com.android.wm.shell.desktopmode;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 {
    public /* synthetic */ DesktopTasksController.IDesktopModeImpl this$0;

    public void onEnterDesktopModeTransitionStarted(int i) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onEnterDesktopModeTransitionStarted transitionTime=%s", new Object[]{Integer.valueOf(i)});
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
                parcelObtain.writeInt(i);
                iDesktopTaskListener$Stub$Proxy.mRemote.transact(5, parcelObtain, null, 1);
                parcelObtain.recycle();
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        } catch (RemoteException e) {
            Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
        }
    }

    public void onExitDesktopModeTransitionStarted(boolean z) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onExitDesktopModeTransitionStarted transitionTime=%s shouldEndUpAtHome=%b", new Object[]{336, Boolean.valueOf(z)});
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.remoteListener;
        if (singleInstanceRemoteListener == null) {
            singleInstanceRemoteListener = null;
        }
        DesktopTasksController$IDesktopModeImpl$desktopModeEntryExitTransitionListener$1$onExitDesktopModeTransitionStarted$1 desktopTasksController$IDesktopModeImpl$desktopModeEntryExitTransitionListener$1$onExitDesktopModeTransitionStarted$1 = new DesktopTasksController$IDesktopModeImpl$desktopModeEntryExitTransitionListener$1$onExitDesktopModeTransitionStarted$1();
        desktopTasksController$IDesktopModeImpl$desktopModeEntryExitTransitionListener$1$onExitDesktopModeTransitionStarted$1.$shouldEndUpAtHome = z;
        VarHandle.storeStoreFence();
        singleInstanceRemoteListener.call(desktopTasksController$IDesktopModeImpl$desktopModeEntryExitTransitionListener$1$onExitDesktopModeTransitionStarted$1);
    }

    public void onTaskbarCornerRoundingUpdate(boolean z) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: onTaskbarCornerRoundingUpdate doesAnyTaskRequireTaskbarRounding=%s", new Object[]{Boolean.valueOf(z)});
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
                iDesktopTaskListener$Stub$Proxy.mRemote.transact(4, parcelObtain, null, 1);
                parcelObtain.recycle();
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        } catch (RemoteException e) {
            Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
        }
    }
}
