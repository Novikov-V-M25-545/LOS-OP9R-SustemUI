package com.android.wm.shell.startingsurface;

import android.os.Parcel;
import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ Integer f$0;
    public /* synthetic */ Integer f$1;
    public /* synthetic */ Integer f$2;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        Integer num = this.f$0;
        Integer num2 = this.f$1;
        Integer num3 = this.f$2;
        IStartingWindowListener$Stub$Proxy iStartingWindowListener$Stub$Proxy = (IStartingWindowListener$Stub$Proxy) obj;
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        int iIntValue3 = num3.intValue();
        Parcel parcelObtain = Parcel.obtain(iStartingWindowListener$Stub$Proxy.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.startingsurface.IStartingWindowListener");
            parcelObtain.writeInt(iIntValue);
            parcelObtain.writeInt(iIntValue2);
            parcelObtain.writeInt(iIntValue3);
            iStartingWindowListener$Stub$Proxy.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
