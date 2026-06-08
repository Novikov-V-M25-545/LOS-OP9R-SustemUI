package com.android.wm.shell.desktopmode;

import android.os.Parcel;
import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$deskChangeListener$1$onDeskAdded$1 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ int $deskId;
    public /* synthetic */ int $displayId;
    public final /* synthetic */ int $r8$classId;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        Parcel parcelObtain;
        switch (this.$r8$classId) {
            case 0:
                IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy = (IDesktopTaskListener$Stub$Proxy) obj;
                int i = this.$displayId;
                int i2 = this.$deskId;
                parcelObtain = Parcel.obtain(iDesktopTaskListener$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.desktopmode.IDesktopTaskListener");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    iDesktopTaskListener$Stub$Proxy.mRemote.transact(8, parcelObtain, null, 1);
                    return;
                } finally {
                }
            case 1:
                IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy2 = (IDesktopTaskListener$Stub$Proxy) obj;
                int i3 = this.$displayId;
                int i4 = this.$deskId;
                parcelObtain = Parcel.obtain(iDesktopTaskListener$Stub$Proxy2.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.desktopmode.IDesktopTaskListener");
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    iDesktopTaskListener$Stub$Proxy2.mRemote.transact(9, parcelObtain, null, 1);
                    return;
                } finally {
                }
            default:
                IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy3 = (IDesktopTaskListener$Stub$Proxy) obj;
                int i5 = this.$displayId;
                int i6 = this.$deskId;
                parcelObtain = Parcel.obtain(iDesktopTaskListener$Stub$Proxy3.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.desktopmode.IDesktopTaskListener");
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeInt(i6);
                    iDesktopTaskListener$Stub$Proxy3.mRemote.transact(2, parcelObtain, null, 1);
                    return;
                } finally {
                }
        }
    }
}
