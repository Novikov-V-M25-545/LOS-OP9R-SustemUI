package com.android.wm.shell.desktopmode;

import android.os.Parcel;
import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$desktopModeEntryExitTransitionListener$1$onExitDesktopModeTransitionStarted$1 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ boolean $shouldEndUpAtHome;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy = (IDesktopTaskListener$Stub$Proxy) obj;
        boolean z = this.$shouldEndUpAtHome;
        Parcel parcelObtain = Parcel.obtain(iDesktopTaskListener$Stub$Proxy.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.desktopmode.IDesktopTaskListener");
            parcelObtain.writeInt(336);
            parcelObtain.writeBoolean(z);
            iDesktopTaskListener$Stub$Proxy.mRemote.transact(6, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
