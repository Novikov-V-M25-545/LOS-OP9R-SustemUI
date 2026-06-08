package com.android.wm.shell.splitscreen;

import android.os.Parcel;
import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        boolean z = this.f$2;
        ISplitScreenListener$Stub$Proxy iSplitScreenListener$Stub$Proxy = (ISplitScreenListener$Stub$Proxy) obj;
        Parcel parcelObtain = Parcel.obtain(iSplitScreenListener$Stub$Proxy.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.splitscreen.ISplitScreenListener");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeBoolean(z);
            iSplitScreenListener$Stub$Proxy.mRemote.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
